/**
 * @file linkaddr.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief
 * @version 0.1
 * @date 2024-07-01
 *
 * @copyright Copyright (c) 2024
 *
 */

// Module includes
#include "net/linkaddr.h"

// C includes
#include <stdlib.h>
#include <string.h>

const linkaddr_t linkaddr_broadcast = {{0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF}};

linkaddr_t* new_linkaddr(const uint8_t* data)
{
    linkaddr_t* addr = (linkaddr_t*) malloc(sizeof(linkaddr_t));
    if(addr == NULL)
        return NULL;

    memcpy(addr, data, LINKADDR_SIZE);
    return addr;
}

void new_linkaddr_copy(linkaddr_t* addr, const uint8_t* data)
{
    if(addr == NULL)
        return;

    memcpy(addr, data, LINKADDR_SIZE);
}

void linkaddr_copy(linkaddr_t* src, linkaddr_t* dst)
{
    if (src != NULL && dst != NULL && linkaddr_cmp(src, dst))
        return;

    memcpy(dst, src, LINKADDR_SIZE);
}

bool linkaddr_cmp(const linkaddr_t* one, const linkaddr_t* two)
{
    if(one == NULL || two == NULL)
        return false;

    return memcmp(one, two, LINKADDR_SIZE) == 0;
}
