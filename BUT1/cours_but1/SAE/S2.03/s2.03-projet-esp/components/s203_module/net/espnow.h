/**
 * @file espnow.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief ESPNOW interface for ESP32 MAC ad-hoc
 * @version 0.1
 * @date 2024-06-16
 * 
 * @copyright Copyright (c) 2024 INZU, IRISA, Université Bretagne Sud, France.
 */

#ifndef ESPNOW_H_
#define ESPNOW_H_

#include "sdkconfig.h"

/*
    ESPNOW can work in both station and softap mode.
    It is configured in menuconfig.
*/
#if CONFIG_ESPNOW_WIFI_MODE_STATION
    #define ESPNOW_WIFI_MODE                        WIFI_MODE_STA
    #define ESPNOW_WIFI_IF                          WIFI_IF_STA
#else
    #define ESPNOW_WIFI_MODE                        WIFI_MODE_AP
    #define ESPNOW_WIFI_IF                          WIFI_IF_AP
#endif

extern const struct mac_driver espnow_driver;

#endif
