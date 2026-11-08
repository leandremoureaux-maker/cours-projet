/**
 * @file receivePacket.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Receive Packet header file 
 * @version 0.1
 * @date 2026-10-10
 * 
 * @copyright Copyright (c) 2026, IUT Vannes, Université Bretagne Sud, France.
 * 
 */

// -----------------------------------------
// Local includes
// -----------------------------------------

// -----------------------------------------
// System includes
// -----------------------------------------
#include <stddef.h>
#include <stdint.h>

// -----------------------------------------
// Macro definitions
// -----------------------------------------

// -----------------------------------------
// Public variable definitions
// -----------------------------------------

// -----------------------------------------
// Public function definitions
// -----------------------------------------

/**
 * @brief Receive a TCP packet from a socket
 * 
 * @param	socket	Socket ID from which to receive the packet
 * @param	data	Pointer to data buffer into which the data is to be put
 * @param	len		The max size of the data buffer
 * @return			The size of the data received
 */
size_t receive_tcp_packet(int socket, uint8_t *data, const size_t len);

/**
 * @brief Receive an UDP packet from a socket
 * 
 * @param	socket	Socket ID from which to receive the packet
 * @param	data	Pointer to data buffer into which the data is to be put
 * @param	len		The max size of the data buffer
 * @param	ip		Pointer to the buffer into which the source IP is put
 * @param	port	Pointer to the int where the source port is put
 * @return			The size of the data received
 */
size_t receive_udp_packet(int socket, uint8_t *data, const size_t len, char *ip, int *port);