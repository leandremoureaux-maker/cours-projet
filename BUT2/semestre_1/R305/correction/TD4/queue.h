/**
 * @file queue.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief 
 * @version 0.1
 * @date 2026-09-24
 * 
 * @copyright Copyright (c) 2021-2026, INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

#ifndef QUEUE_H
#define QUEUE_H

// Project Includes

// C Includes
#include <stdint.h>
#include <stdbool.h>

/*----------------------------------------------------------------------------
    Macro Definitions
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Public Enums
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Public Structures
 ----------------------------------------------------------------------------*/

typedef struct queue_s queue_t;

/*----------------------------------------------------------------------------
    Public Variables
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Public Functions
 ----------------------------------------------------------------------------*/

/**
 * @brief Create a new queue of a specific size
 * 
 * @param	size		The size of the created queue
 * @return				Pointer to the created queue structure, NULL if the
 *						queue could not be created
 */
queue_t * queue_new(uint16_t size);

/**
 * @brief Destroy the provided queue and clear all associated memory
 * 
 * @param	queue		Pointer to the queue to destroy
 */
void queue_destroy(queue_t *queue);

/**
 * @brief Get the number of elements currently in the queue
 * 
 * @param	queue		Pointer to the queue to check
 * @return				Number of elemements currently in the queue
 */
uint16_t queue_get_nb_elements(queue_t *queue);

/**
 * @brief Empty all elements from the queue
 * 
 * @param	queue		Pointer to the queue to empty
 */
void queue_clear(queue_t *queue);

/**
 * @brief Wait until there is at least one element in the queue that can be
 * consumed
 * 
 * @param	queue		Pointer to the queue to wait on
 * @return				Pointer to the element from the queue, NULL if wait
 *						interrupted
 */
void * queue_wait_poll(queue_t *queue);

/**
 * @brief Wait until there is at least one free spot in the queue into which a
 * new element can be added
 * 
 * @param	queue		Pointer to the queue to wait on 
 * @param	elt			The element to add
 */
void queue_wait_add(queue_t *queue, void *elt);

#endif