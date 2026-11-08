/**
 * @file graphics.cpp
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief 
 * @version 0.1
 * @date 2026-05-02
 * 
 * @copyright Copyright (c) 2024-2026, INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

// Driver includes
#include "graphics/graphics.h"
#include "utils/types.h"
#include "utils/err.h"

// Component includes
#define LGFX_WT32_SC01
#define LGFX_USE_V1
#include <LovyanGFX.hpp>
#include <LGFX_AUTODETECT.hpp>
#include <lvgl/lvgl.h>

// C includes
#include <stdlib.h>
#include <string.h>

#include "log/log.h"
#define LOG_LEVEL                           LOG_LEVEL_INFO
#define LOG_NAME                            "Graphics"
#define LOG_NAME_COMPACT                    "Grphs"

#define LOG_LVGL_COLOUR_ERR                 "#ff0000"
#define LOG_LVGL_COLOUR_WARN                "#ff8000"
#define LOG_LVGL_COLOUR_INFO                "#0000ff"
#define LOG_LVGL_COLOUR_DBG                 "#00CC00"
#define LOG_LVGL_COLOUR_PRINT               "#ffffff"
#define LOG_LVGL_COLOUR(level)              ({ char* __colour;                        \
                                                do {                                    \
        if (level == LOG_LEVEL_ERR)             {__colour = (char*) LOG_LVGL_COLOUR_ERR;}       \
        else if (level == LOG_LEVEL_WARN)       {__colour = (char*) LOG_LVGL_COLOUR_WARN;}      \
        else if (level == LOG_LEVEL_INFO)       {__colour = (char*) LOG_LVGL_COLOUR_INFO;}      \
        else if (level == LOG_LEVEL_DBG)        {__colour = (char*) LOG_LVGL_COLOUR_DBG;}       \
        else                                    {__colour = (char*) LOG_LVGL_COLOUR_PRINT;}     \
    } while(0);                                                                         \
    __colour ; })

/*----------------------------------------------------------------------------
    Macro Definition
 ----------------------------------------------------------------------------*/

#define SCREEN_HORIZONTAL_RES               480
#define SCREEN_VERTICAL_RES                 320

#define DISP_BUF_SIZE                       (SCREEN_HORIZONTAL_RES * SCREEN_VERTICAL_RES / 10 * (LV_COLOR_DEPTH / 8))

#define LV_TICK_PERIOD_MS                   10

#define LVGL_TEXT_COLOR_CODE_CHAR_LEN       9

#define MAX_LOG_LENGTH                      512

// #define CONSOLE_LOG_ROWS                    19
#define CONSOLE_LOG_ROWS                    12
#define CONSOLE_LOG_TAG_LEN                 10 + LVGL_TEXT_COLOR_CODE_CHAR_LEN + 1

#define MAIN_SCREEN_BG_COLOUR               0x00000f
#define CONSOLE_BG_COLOUR                   MAIN_SCREEN_BG_COLOUR
#define MAIN_SCREEN_TEXT_COLOUR             0xffffff
#define CONSOLE_TEXT_COLOUR                 MAIN_SCREEN_TEXT_COLOUR

/*----------------------------------------------------------------------------
    Variables Definition
 ----------------------------------------------------------------------------*/

/**
 * @brief Initiaised flag
 *
 * true: The screen has been initialised
 * false: The screen hasn't been initialised
 */
static bool s_initialised = false;

static LGFX lcd;

static uint32_t disp_buffer1[DISP_BUF_SIZE / 8];

static uint32_t disp_buffer2[DISP_BUF_SIZE / 8];

static lv_obj_t* main_screen;

static lv_obj_t* nodes[NB_NODES];

static lv_obj_t* pwd[PASSWORD_LEN];

static lv_obj_t* secret_msg;

static lv_obj_t* console_screen;

static uint8_t nb_log_lines;

static bool newline = true;

/*----------------------------------------------------------------------------
    Structure Declaration
 ----------------------------------------------------------------------------*/

typedef struct log_line {
    struct log_line* next;
    lv_obj_t* line;
} log_line_t;

static log_line_t* log_lines_top;

static log_line_t* log_lines_bottom;

 /*----------------------------------------------------------------------------
    Private functions Definition
 ----------------------------------------------------------------------------*/

void display_flush_cb(lv_display_t* disp, const lv_area_t* area, uint8_t* px_map)
{
    if(lcd.getStartCount() == 0)
        lcd.startWrite();

    lcd.pushImageDMA(area->x1,
                    area->y1,
                    area->x2 - area->x1 + 1,
                    area->y2 - area->y1 + 1,
                    (lgfx::rgb565_t*) px_map);
    lv_disp_flush_ready(disp);
}

void touchpad_read(lv_indev_t* indev, lv_indev_data_t* data)
{
    uint16_t touch_x;
    uint16_t touch_y;

    data->state = LV_INDEV_STATE_REL;

    if(lcd.getTouch(&touch_x, &touch_y))
    {
        data->state = LV_INDEV_STATE_PR;
        data->point.x = touch_x;
        data->point.y = touch_y;
    }
}

static void lv_tick_task(void* arg)
{
    (void) arg;
    lv_tick_inc(LV_TICK_PERIOD_MS);
}

static void lvgl_task(void* arg)
{
    while(true)
    {
        lv_timer_handler();
        vTaskDelay(10 / portTICK_PERIOD_MS);
    }
    vTaskDelete(NULL);
}

static void display_swap(lv_event_t* event)
{
    if (main_screen == NULL)
        return;
    
    lv_obj_t* display = (lv_obj_t*) lv_event_get_user_data(event);
    if (display == lv_screen_active())
        lv_screen_load(display == main_screen ? console_screen : main_screen);
}

lv_obj_t* create_main_screen(void)
{
    lv_obj_t* main = lv_obj_create(NULL);
    lv_obj_set_style_bg_color(main, lv_color_hex(MAIN_SCREEN_BG_COLOUR), LV_PART_MAIN);
    lv_obj_set_style_text_color(main, lv_color_hex(MAIN_SCREEN_TEXT_COLOUR), LV_PART_MAIN);
    // lv_obj_set_size(main, lv_obj_get_width(main), lv_obj_get_height(main));
    lv_obj_center(main);
    lv_obj_set_style_flex_flow(main, LV_FLEX_FLOW_ROW_WRAP, LV_PART_MAIN);
    lv_obj_set_style_flex_main_place(main, LV_FLEX_ALIGN_SPACE_EVENLY, LV_PART_MAIN);
    lv_obj_set_style_layout(main, LV_LAYOUT_FLEX, LV_PART_MAIN);

    // Create main title
    lv_obj_t* title = lv_label_create(main);
    lv_label_set_text(title, "S203 - Hunter");
    lv_obj_set_size(title, lv_obj_get_width(main), LV_SIZE_CONTENT);
    lv_obj_set_style_pad_ver(title, 4, LV_PART_MAIN);
    lv_obj_center(title);
    lv_obj_set_style_text_align(title, LV_TEXT_ALIGN_CENTER, LV_PART_MAIN);
    lv_obj_set_style_text_decor(title, LV_TEXT_DECOR_UNDERLINE, LV_PART_MAIN);
    lv_obj_set_style_border_color(title, lv_color_hex(0xffffff), LV_PART_MAIN);
    lv_obj_set_style_border_width(title, 2, LV_PART_MAIN);
    lv_obj_set_style_border_opa(title, LV_OPA_50, LV_PART_MAIN);
    lv_obj_set_style_border_side(title, LV_BORDER_SIDE_BOTTOM, LV_PART_MAIN);

    // Create password labels
    lv_obj_t* pwd_title = lv_label_create(main);
    lv_label_set_text(pwd_title, "Password");
    lv_obj_set_size(pwd_title, lv_obj_get_width(main), LV_SIZE_CONTENT);
    lv_obj_center(pwd_title);
    lv_obj_set_style_text_align(pwd_title, LV_TEXT_ALIGN_CENTER, LV_PART_MAIN);
    lv_obj_set_style_text_decor(pwd_title, LV_TEXT_DECOR_UNDERLINE, LV_PART_MAIN);

    // Create password
    for (uint8_t i = 0; i < PASSWORD_LEN; i++)
    {
        pwd[i] = lv_label_create(main);
        lv_obj_set_size(pwd[i], LV_SIZE_CONTENT, LV_SIZE_CONTENT);
        lv_label_set_recolor(pwd[i], true);
        lv_label_set_text(pwd[i], "#ffffff _#");
        lv_obj_set_style_text_align(pwd[i], LV_TEXT_ALIGN_CENTER, LV_PART_MAIN);
    }

    // Create secret message title
    lv_obj_t* secret_title = lv_label_create(main);
    lv_label_set_text(secret_title, "Secret Message");
    lv_obj_set_size(secret_title, lv_obj_get_width(main), LV_SIZE_CONTENT);
    lv_obj_set_style_pad_top(secret_title, 5, LV_PART_MAIN);
    lv_obj_center(secret_title);
    lv_obj_set_style_text_align(secret_title, LV_TEXT_ALIGN_CENTER, LV_PART_MAIN);
    lv_obj_set_style_text_decor(secret_title, LV_TEXT_DECOR_UNDERLINE, LV_PART_MAIN);
    lv_obj_set_style_border_color(secret_title, lv_color_hex(0xffffff), LV_PART_MAIN);
    lv_obj_set_style_border_width(secret_title, 2, LV_PART_MAIN);
    lv_obj_set_style_border_opa(secret_title, LV_OPA_50, LV_PART_MAIN);
    lv_obj_set_style_border_side(secret_title, LV_BORDER_SIDE_TOP, LV_PART_MAIN);

    // Create secret message title
    secret_msg = lv_label_create(main);
    lv_label_set_text(secret_msg, "");
    // lv_label_set_recolor(secret_msg, true);
    lv_obj_set_style_bg_color(secret_msg, lv_color_hex(0xd9dddc), LV_PART_MAIN);
    lv_obj_set_style_bg_opa(secret_msg, LV_OPA_COVER, LV_PART_MAIN);
    lv_obj_set_style_text_color(secret_msg, lv_color_hex(0x000000), LV_PART_MAIN);
    lv_label_set_long_mode(secret_msg, LV_LABEL_LONG_MODE_WRAP);
    lv_obj_set_size(secret_msg, lv_obj_get_width(main), 55);
    lv_obj_set_style_pad_all(secret_msg, 5, LV_PART_MAIN);
    lv_obj_set_style_text_align(secret_msg, LV_TEXT_ALIGN_CENTER, LV_PART_MAIN);
    lv_obj_set_style_border_color(secret_msg, lv_color_hex(0xffffff), LV_PART_MAIN);
    lv_obj_set_style_border_width(secret_msg, 2, LV_PART_MAIN);
    lv_obj_set_style_border_opa(secret_msg, LV_OPA_50, LV_PART_MAIN);
    lv_obj_set_style_border_side(secret_msg, LV_BORDER_SIDE_FULL, LV_PART_MAIN);

    // Create node title
    lv_obj_t* nodes_title = lv_label_create(main);
    lv_label_set_text(nodes_title, "Nodes");
    lv_obj_set_size(nodes_title, lv_obj_get_width(main), LV_SIZE_CONTENT);
    lv_obj_set_style_pad_top(nodes_title, 5, LV_PART_MAIN);
    lv_obj_center(nodes_title);
    lv_obj_set_style_text_align(nodes_title, LV_TEXT_ALIGN_CENTER, LV_PART_MAIN);
    lv_obj_set_style_text_decor(nodes_title, LV_TEXT_DECOR_UNDERLINE, LV_PART_MAIN);
    lv_obj_set_style_border_color(nodes_title, lv_color_hex(0xffffff), LV_PART_MAIN);
    lv_obj_set_style_border_width(nodes_title, 2, LV_PART_MAIN);
    lv_obj_set_style_border_opa(nodes_title, LV_OPA_50, LV_PART_MAIN);
    lv_obj_set_style_border_side(nodes_title, LV_BORDER_SIDE_TOP, LV_PART_MAIN);

    // Create nodes
    for(node_id_t node = 0; node < NB_NODES; node++)
    {
        nodes[node] = lv_label_create(main);
        lv_obj_set_size(nodes[node], 200, LV_SIZE_CONTENT);
        lv_label_set_recolor(nodes[node], true);
        lv_label_set_text_fmt(nodes[node], "#ffffff N%0d#: ", node + 2);
        lv_obj_set_style_text_align(nodes[node], LV_TEXT_ALIGN_LEFT, 0);     
        lv_label_set_long_mode(nodes[node], LV_LABEL_LONG_MODE_SCROLL);    
    }

    // Set event to toggle displays
    lv_obj_add_event_cb(main, display_swap, (LV_EVENT_LONG_PRESSED), main);

    return main;
}

lv_obj_t* create_console(void)
{
    lv_obj_t* console = lv_obj_create(NULL);

    lv_obj_set_style_bg_color(console, lv_color_hex(CONSOLE_BG_COLOUR), LV_PART_MAIN);
    lv_obj_set_style_text_color(console, lv_color_hex(CONSOLE_TEXT_COLOUR), LV_PART_MAIN);
    lv_obj_set_size(console, lv_obj_get_width(console), lv_obj_get_height(console));
    lv_obj_center(console);
    lv_obj_set_flex_flow(console, LV_FLEX_FLOW_COLUMN);

    // Set event to toggle displays
    lv_obj_add_event_cb(console, display_swap, (LV_EVENT_LONG_PRESSED), console);

    nb_log_lines = 0;

    return console;
}

/*----------------------------------------------------------------------------
    Public functions Definition
 ----------------------------------------------------------------------------*/

status_t graphics_init(void)
{
    if (s_initialised)
        return RUNNING;

    LOG_INFO("Initialising ...\n");

    bool ret = true;
    lv_display_t* display;
    lv_indev_t* indev;

    const esp_timer_create_args_t lv_periodic_timer_args = {
        .callback = &lv_tick_task,
        .arg = NULL,
        .dispatch_method = ESP_TIMER_TASK,
        .name = "Periodic GUI",
        .skip_unhandled_events = true
    };

    // LovyanGFX init
    LOG_INFO("Initialising LovyanGFX Driver\n");
    GOTO_ON_FALSE(lcd.init(), end, "LCD init failure");
    lcd.initDMA();
    if (lcd.width() < lcd.height())
        lcd.setRotation(lcd.getRotation() ^ 1);
    // lcd.setBrightness(255);
    lcd.setColorDepth(LV_COLOR_DEPTH);

    // LVGL init
    LOG_INFO("Initialising LVGL Driver\n");
    lv_init();
    display = lv_display_create(SCREEN_HORIZONTAL_RES, SCREEN_VERTICAL_RES);
    lv_display_set_flush_cb(display, display_flush_cb);
    lv_display_set_buffers(display, disp_buffer1, disp_buffer2, sizeof(disp_buffer1), LV_DISPLAY_RENDER_MODE_PARTIAL);

    indev = lv_indev_create();
    lv_indev_set_type(indev, LV_INDEV_TYPE_POINTER);
    lv_indev_set_read_cb(indev,touchpad_read);

    LOG_INFO("Creating console screen\n");
    console_screen = create_console();
    main_screen = create_main_screen();

    lv_screen_load(console_screen);

    esp_timer_handle_t lv_periodic_timer;
    GOTO_ON_ESP_ERROR(esp_timer_create(&lv_periodic_timer_args, &lv_periodic_timer), end, "GUI timer init error");
    GOTO_ON_ESP_ERROR(esp_timer_start_periodic(lv_periodic_timer, LV_TICK_PERIOD_MS * 1000), end, "Cannot start GUI timer");

    xTaskCreate(lvgl_task, "LVGL Task", configMINIMAL_STACK_SIZE * 8, NULL, 5, NULL);

    s_initialised = true;
    
    end:
    return ret ? SUCCESS : FAILURE;
}

status_t graphics_deinit(void)
{
    if (!s_initialised)
        return RUNNING;

    s_initialised = false;
    return SUCCESS;
}

void graphics_start(void)
{
    if(s_initialised && lv_screen_active() != main_screen)
        lv_screen_load(main_screen);
}

void graphics_update_log(uint8_t level, const char* name, const char *fmt, ...)
{
    // Uninitialisation protection
    if (!s_initialised || console_screen == NULL)
        return;

    char log_txt[MAX_LOG_LENGTH + 1];
    char* log_txt_ptr = log_txt;
    
    char* log = (char*) malloc(sizeof(char) * 1024);
    if (log == NULL)
    {
        printf("ERROR CANNOT CREATE LOG OUTPUT, ABORTING\n");
        return;
    }
    va_list args;
    va_start (args, fmt);
    vsnprintf(log, 1024, fmt, args);
    va_end (args);

    char* log_ptr = log;

    uint16_t log_len = strlen(log);
    uint16_t log_label_len = 0;

    log_line_t* del;
    log_line_t* log_line = (log_line_t*) malloc(sizeof(log_line_t));
    if(log_line == NULL)
    {
        printf("ERROR CANNOT CREATE LOG LINE, ABORTING\n");
        return;
    }

    log_line->next = NULL;
    log_line->line = NULL;

    lv_lock();

    if (newline || nb_log_lines == 0 || name != NULL)
    {
        log_line->line = lv_label_create(console_screen);
        lv_label_set_text(log_line->line, "");
        lv_label_set_recolor(log_line->line, true);
        log_txt[0] = '\0';

        // if a tag, force a newline
        if (name != NULL)
        {
            snprintf(log_txt, CONSOLE_LOG_TAG_LEN, "[%s %c-%-5s#] ", LOG_LVGL_COLOUR(level), log_to_char((log_level_t) level), name);
            log_label_len = 10;
            log_txt_ptr += strlen(log_txt);
        }

        if (nb_log_lines == 0)
        {
            log_lines_top = log_line;
            log_lines_bottom = log_line;
        }
        else
        {
            log_lines_bottom->next = log_line;
            log_lines_bottom = log_lines_bottom->next;
        }
        nb_log_lines++;
    }
    else
    {
        log_line = log_lines_bottom;
        strcpy(log_txt, lv_label_get_text(log_line->line));
        log_label_len = strlen(log_txt);
        log_txt_ptr += log_label_len;
    }

    if(log[log_len - 1] == '\n')
    {
        log_len--;
        log[log_len] = '\0';
        newline = true;
    }
    else
        newline = false;

    if (log_label_len > MAX_LOG_LENGTH)
    {
        log_line = (log_line_t*) malloc(sizeof(log_line_t));
        if(log_line == NULL)
        {
            printf("ERROR CANNOT CREATE LOG LINE, ABORTING\n");
            lv_unlock();
            return;
        }

        log_line->line = lv_label_create(console_screen);
        lv_label_set_text(log_line->line, "");
        lv_label_set_recolor(log_line->line, true);
        log_txt[0] = '\0';
        log_txt_ptr = log_txt;
        log_label_len = 0;

        log_lines_bottom->next = log_line;
        log_lines_bottom = log_lines_bottom->next;
        nb_log_lines ++;
    }

    while (log_len + log_label_len > MAX_LOG_LENGTH)
    {
        snprintf(log_txt_ptr, MAX_LOG_LENGTH - log_label_len + 1, "%s", log_ptr);
        log_len -= (MAX_LOG_LENGTH - log_label_len);
        log_ptr += (MAX_LOG_LENGTH - log_label_len);
        log_label_len = 0;
        log_txt_ptr = log_txt;
        lv_label_set_text(log_line->line, log_txt);

        if (nb_log_lines > CONSOLE_LOG_ROWS )
        {
            lv_obj_delete_async(log_lines_top->line);
            del = log_lines_top;
            log_lines_top->line = NULL;
            log_lines_top = log_lines_top->next;
            free(del);
            nb_log_lines--;
        }

        log_line = (log_line_t*) malloc(sizeof(log_line_t));
        if(log_line == NULL)
        {
            printf("ERROR CANNOT CREATE LOG LINE, ABORTING\n");
            lv_unlock();
            return;
        }

        log_line->line = lv_label_create(console_screen);
        lv_label_set_text(log_line->line, "");
        lv_label_set_recolor(log_line->line, true);
        log_txt[0] = '\0';

        log_lines_bottom->next = log_line;
        log_lines_bottom = log_lines_bottom->next;
        nb_log_lines ++;
    }

    snprintf(log_txt_ptr, log_len + 1, "%s", log_ptr);
    lv_label_set_text(log_line->line, log_txt);

    free(log);

    if (nb_log_lines > CONSOLE_LOG_ROWS)
    {
        lv_obj_delete_async(log_lines_top->line);
        del = log_lines_top;
        log_lines_top->line = NULL;
        log_lines_top = log_lines_top->next;
        free(del);
        nb_log_lines--;
    }

    lv_unlock();
    vTaskDelay(1 / portTICK_PERIOD_MS);
}

void graphics_update_node(node_id_t node_id, char* telemetry)
{
    // Uninitialisation protection
    if (!s_initialised || main_screen == NULL)
        return;

    if (node_id > NB_NODES + 2)
    {
        return;
    }
    else if (node_id <= 1)
    {
        return;
    }

    lv_lock();
    lv_obj_t* node = nodes[node_id - 2];
    lv_label_set_text_fmt(node, "#00ff00 N%0d#: %s", node_id, telemetry);
    lv_unlock();
}

void graphics_update_password(uint8_t char_id, char pwd_char)
{
    // Uninitialisation protection
    if (!s_initialised || main_screen == NULL)
        return;

    if (char_id > PASSWORD_LEN)
    {
        return;
    }

    lv_lock();
    lv_obj_t* pwd_char_label = pwd[char_id];
    lv_label_set_text_fmt(pwd_char_label, "#00ff00 %c#", pwd_char);
    lv_unlock();
}

void graphics_update_secret(char* secret)
{
    // Uninitialisation protection
    if (!s_initialised || main_screen == NULL)
        return;

    lv_lock();
    lv_label_set_text(secret_msg, secret);
    lv_unlock();
}
