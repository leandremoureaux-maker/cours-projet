/**
 * @file log.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief
 * @version 0.1
 * @date 2024-07-05
 *
 * @copyright Copyright (c) 2024
 *
 */

// Logger includes
#include "log/log.h"

// External includes

 // C includes

void log_linkaddr(bool newline, log_level_t level, const linkaddr_t* addr)
{
    if(addr == NULL)
    {
        LOG_OUTPUT("(NULL)");
        graphics_update_log(level, NULL, "(NULL)");
        return;
    }

    for(uint8_t i = 0; i < LINKADDR_SIZE; i++)
    {
        LOG_OUTPUT("%s%02X", (i > 0 ? ":" : ""), addr->u8[i]);
        graphics_update_log(level, NULL, "%s%02X", (i > 0 ? ":" : ""), addr->u8[i]);
    }
}

void log_linkaddr_short(bool newline, log_level_t level, const linkaddr_t* addr)
{
    if(addr == NULL)
    {
        LOG_OUTPUT("(NULL)");
        graphics_update_log(level, NULL, "(NULL)");
        return;
    }

    LOG_OUTPUT("MAC-%04x", addr->u16[LINKADDR_SIZE / 2 - 1]);
    graphics_update_log(level, NULL, "MAC-%04x", addr->u16[LINKADDR_SIZE / 2 - 1]);
}

void log_bytes(bool newline, log_level_t level, const uint8_t* data, size_t len)
{
    if(data == NULL)
    {
        LOG_OUTPUT("EMPTY");
        graphics_update_log(level, NULL, "EMPTY");
        return;
    }

    for(size_t i = 0; i < len; i++)
    {
        LOG_OUTPUT("%02X", data[i]);
        graphics_update_log(level, NULL, "%02X", data[i]);
    }
}

void log_bits(bool newline, log_level_t level, const uint8_t* data, size_t len)
{
    if(data == NULL)
    {
        LOG_OUTPUT("EMPTY");
        graphics_update_log(level, NULL, "EMPTY");
        return;
    }

    for(size_t i = 0; i < len; i++)
    {
        if(i > 0)
        {
            LOG_OUTPUT(" ");
            graphics_update_log(level, NULL, " ");
        }

        for(uint8_t j = 8; j > 0; j--)
        {
            if(j == 4)
            {
                LOG_OUTPUT(" ");
                graphics_update_log(level, NULL, " ");
            }
            LOG_OUTPUT("%u", (data[i] >> (j - 1)) & 0x1);
            graphics_update_log(level, NULL, "%u", (data[i] >> (j - 1)) & 0x1);
        }
    }
}

void log_flag(bool newline, log_level_t level, const uint8_t* flags, size_t len, uint32_t flag, char* name)
{
    if(flags == NULL)
    {
        LOG_OUTPUT("EMPTY");
        graphics_update_log(level, NULL, "EMPTY");
        return;
    }

    if(flag == 0)
    {
        // no flags to print, print all of flags contents as dots
        for(size_t i = 0; i < len * 8; i++)
        {
            if(i > 0 && i % 4 == 0)
            {
                LOG_OUTPUT(" ");
                graphics_update_log(level, NULL, " ");
            }
            LOG_OUTPUT(".");
            graphics_update_log(level, NULL, ".");
        }
        LOG_OUTPUT(" = %s: No flags", name);
        graphics_update_log(level, NULL, " = %s: No flags", name);
        return;
    }

    uint8_t sub_flags = 0;
    uint8_t sub_bit = 0;
    bool raised = false;

    for(size_t i = 0; i < len; i++)
    {
        if(i > 0)
        {
            LOG_OUTPUT(" ");
            graphics_update_log(level, NULL, " ");
        }

        sub_flags = flag >> (8 * (len - 1 - i));
        if(sub_flags == 0)
        {
            for(size_t i = 0; i < 8; i++)
            {
                if(i == 4)
                {
                    LOG_OUTPUT(" ");
                    graphics_update_log(level, NULL, " ");
                }
                LOG_OUTPUT(".");
                graphics_update_log(level, NULL, ".");
            }
            continue;
        }

        for(uint8_t j = 8; j > 0; j--)
        {
            sub_bit = (sub_flags >> (j - 1)) & 0x1;
            if(j == 4)
            {
                LOG_OUTPUT(" ");
                graphics_update_log(level, NULL, " ");
            }

            if(sub_bit)
            {
                LOG_OUTPUT("%u", (flags[i] >> (j - 1)) & sub_bit);
                graphics_update_log(level, NULL, "%u", (flags[i] >> (j - 1)) & sub_bit);
            }
            else
            {
                LOG_OUTPUT(".");
                graphics_update_log(level, NULL, ".");
            }
        }
    }
    LOG_OUTPUT(" = %s: %sSet", name, (raised ? "": "Not "));
    graphics_update_log(level, NULL, " = %s: %sSet", name, (raised ? "": "Not "));
}

log_level_t log_get_level(const char* component)
{
    // TODO: store and compute core log levels
    return LOG_LEVEL_NONE;
}

char* log_to_str(log_level_t level)
{
    switch(level)
    {
        case LOG_LEVEL_NONE:
            return LOG_LEVEL_NONE_STR;
        case LOG_LEVEL_ERR:
            return LOG_LEVEL_ERR_STR;
        case LOG_LEVEL_WARN:
            return LOG_LEVEL_WARN_STR;
        case LOG_LEVEL_INFO:
            return LOG_LEVEL_INFO_STR;
        case LOG_LEVEL_DBG:
            return LOG_LEVEL_DBG_STR;
        default:
            return LOG_LEVEL_UNKNOWN_STR;
    }
}

char* log_to_key(log_level_t level)
{
    switch(level)
    {
        case LOG_LEVEL_NONE:
            return LOG_LEVEL_NONE_KEY;
        case LOG_LEVEL_ERR:
            return LOG_LEVEL_ERR_KEY;
        case LOG_LEVEL_WARN:
            return LOG_LEVEL_WARN_KEY;
        case LOG_LEVEL_INFO:
            return LOG_LEVEL_INFO_KEY;
        case LOG_LEVEL_DBG:
            return LOG_LEVEL_DBG_KEY;
        default:
            return LOG_LEVEL_UNKNOWN_STR;
    }
}

char log_to_char(log_level_t level)
{
    switch(level)
    {
        case LOG_LEVEL_NONE:
            return LOG_LEVEL_NONE_CHAR;
        case LOG_LEVEL_ERR:
            return LOG_LEVEL_ERR_CHAR;
        case LOG_LEVEL_WARN:
            return LOG_LEVEL_WARN_CHAR;
        case LOG_LEVEL_INFO:
            return LOG_LEVEL_INFO_CHAR;
        case LOG_LEVEL_DBG:
            return LOG_LEVEL_DBG_CHAR;
        default:
            return LOG_LEVEL_UNKNOWN_CHAR;
    }
}

char* log_to_colour_text(log_level_t level)
{
    switch(level)
    {
        case LOG_LEVEL_ERR:
            return LOG_COLOUR_TEXT_ERR;
        case LOG_LEVEL_WARN:
            return LOG_COLOUR_TEXT_WARN;
        case LOG_LEVEL_INFO:
            return LOG_COLOUR_TEXT_INFO;
        case LOG_LEVEL_DBG:
            return LOG_COLOUR_TEXT_DBG;
        case LOG_LEVEL_NONE:
        default:
            return "";
    }
}

char* log_to_colour_bg(log_level_t level)
{
    switch(level)
    {
        case LOG_LEVEL_ERR:
            return LOG_COLOUR_BG_ERR;
        case LOG_LEVEL_WARN:
            return LOG_COLOUR_BG_WARN;
        case LOG_LEVEL_INFO:
            return LOG_COLOUR_BG_INFO;
        case LOG_LEVEL_DBG:
            return LOG_COLOUR_BG_DBG;
        case LOG_LEVEL_NONE:
        default:
            return "";
    }
}
