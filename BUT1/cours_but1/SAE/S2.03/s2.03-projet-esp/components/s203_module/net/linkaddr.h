/**
 * @file linkaddr.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief
 * @version 0.1
 * @date 2024-07-01
 *
 * @copyright Copyright (c) 2024
 *
 */

#ifndef LINKADDR_H_
#define LINKADDR_H_

// C includes
#include <stdint.h>

/*----------------------------------------------------------------------------
    Macro definitions
 ----------------------------------------------------------------------------*/

/**
 * @brief The size of a MAC address
 *
 * The size of a layer 2 MAC address in Bytes
 */
#ifdef CONFIG_LINKADDR_SIZE
#define LINKADDR_SIZE                                       CONFIG_LINKADDR_SIZE
#else
#define LINKADDR_SIZE                                       6
#endif

/*----------------------------------------------------------------------------
    Structure definitions
 ----------------------------------------------------------------------------*/

/**
 * @brief ayer 2 MAC address
 *
 * The MAC address as specified in the TCP/IP standard and used by
 * Wi-Fi and BLE connections for inter-device communications.
 */
typedef union linkaddr {
    uint8_t u8[LINKADDR_SIZE];
    uint16_t u16[LINKADDR_SIZE/2];
} linkaddr_t;

/*----------------------------------------------------------------------------
    Constant definitions
 ----------------------------------------------------------------------------*/

/**
 * @brief Broadcast MAC address
 *
 * Layer 2 broadcast MAC address
 */
extern const linkaddr_t linkaddr_broadcast;

/**
 * @brief MAC address of device
 *
 * The layer 2 address of this device
 *
 * FIXME: This doesn't count for multi-techno, needs to be updated to array, same for broadcast
 */
extern linkaddr_t linkaddr_node;

/*----------------------------------------------------------------------------
    Public function definitions
 ----------------------------------------------------------------------------*/

/**
 * @brief Create new linkaddr from byte array
 *
 * @return pointer to newly created address, NULL if an error occured
 *
 * Create a new layer 2 address object from a byte array. If the object
 * can be created, a pointer to its object in memory is returned.
 */
linkaddr_t* new_linkaddr(const uint8_t*);

/**
 * @brief Copy new layer 2 address
 *
 * @param dst copy address too structure
 * @param src copy address from byte array
 *
 * Create a new layer 2 address from a byte array. The contents of the byte
 * array are copyied to the existing address object
 */
void new_linkaddr_copy(linkaddr_t*, const uint8_t*);

/**
 * @brief Copy layer 2 address
 *
 * @param src copy address from
 * @param dst copy address too
 *
 * Copy a layer 2 MAC address from one structure to another
 */
void linkaddr_copy(linkaddr_t*, linkaddr_t*);

/**
 * @brief Compare 2 layer 2 addresses
 *
 * @param one the first to compare
 * @param two the second to compare
 * @return
 *          - true: the same address
 *          - false: different addresses, or one is NULL
 *
 * Compare two MAC addresses together to see if they are the same
 */
bool linkaddr_cmp(const linkaddr_t*, const linkaddr_t*);

#endif
