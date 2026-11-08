/**
 * @file graphics.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief 
 * @version 0.1
 * @date 2026-05-02
 * 
 * @copyright Copyright (c) 2024-2026, INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

#ifndef GRAPHICS_H_
#define GRAPHICS_H_

#ifdef __cplusplus
extern "C" {
#endif

// Module includes
#include "utils/types.h"
#include "log/log.h"

// Component includes

// C includes


/*----------------------------------------------------------------------------
    Macro Definition
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Variables Definition
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Structure Declaration
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Publicc function Definition
 ----------------------------------------------------------------------------*/

status_t graphics_init(void);

status_t graphics_deinit(void);

void graphics_start(void);

void graphics_update_log(uint8_t level, const char* tag, const char* fmt, ...);

void graphics_update_node(node_id_t node, char* telemetry);

void graphics_update_password(uint8_t char_id, char pwd_char);

void graphics_update_secret(char* secret);

#ifdef __cplusplus
}
#endif

#endif // GRAPHICS_H_