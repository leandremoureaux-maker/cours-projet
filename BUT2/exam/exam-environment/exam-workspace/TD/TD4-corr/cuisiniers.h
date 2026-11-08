/**
 * @file cuisiniers.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Cooks for the restaurant, who work on a specific dish from a queue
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
 * @brief Main cook worker function, which keeps taking a dish from the order
 * queue until the queue is closed
 * 
 * @param	arg		Pointer to the order queue
 * @return			Return NULL
 */
void * cook_worker(void *arg);