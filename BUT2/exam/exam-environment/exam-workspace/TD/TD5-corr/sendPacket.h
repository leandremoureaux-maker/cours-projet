/**
 * @file sendPacket.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Send Packet header file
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
 * @brief Send a TCP packet to a socket
 * 
 * @param	socket	Socket ID to which send the packet
 * @param	data	Pointer to data buffer from which the data is to be sent
 * @param	len		The max size of the data buffer
 */
void send_tcp_packet(int socket, const uint8_t *data, const size_t len);

/**
 * @brief Send an UDP packet to a socket
 * 
 * 
 * @param	socket	Socket ID to which send the packet
 * @param	data	Pointer to data buffer from which the data is to be sent
 * @param	len		The max size of the data buffer
 * @param	ip		Pointer to the buffer in which the destination IP is
 * @param	port	The destination port number
 */
void send_udp_packet(int socket, const uint8_t *data, const size_t len, char *ip, int port);