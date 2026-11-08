/**
 * @file cuisiniers.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Restaurant cooks source file
 * @version 0.1
 * @date 2026-10-10
 * 
 * @copyright Copyright (c) 2026, IUT Vannes, Université Bretagne Sud, France.
 * 
 */

// -----------------------------------------
// Local includes
// -----------------------------------------
#include "cuisiniers.h"
#include "dishes.h"
#include "queue.h"

// -----------------------------------------
// System includes
// -----------------------------------------
#define __USE_GNU 1
#include <pthread.h>
#include <stdio.h>
#include <unistd.h>

// -----------------------------------------
// Macro definitions
// -----------------------------------------

// -----------------------------------------
// Variable definitions
// -----------------------------------------

// -----------------------------------------
// Function definitions
// -----------------------------------------

// -----------------------------------------
// Function implementation
// -----------------------------------------

void * cook_worker(void *arg)
{
	if (arg == NULL)
		return NULL;

	queue_t* queue = (queue_t*) arg;
	dish_t* dish = NULL;
	char name[64];
	pthread_getname_np(pthread_self(), name, 64);

	fprintf(stderr, "Cook %s - Starting the day...\n", name);

	while ((dish = queue_wait_poll(queue)) != NULL)
	{
		fprintf(stderr, "Cook %s - Working on dish %s (%d seconds)...\n", name, dish_to_str(dish), dish_get_cook_duration(dish));
		sleep(dish_get_cook_duration(dish));
		fprintf(stderr, "Cook %s - Finished dish %s\n", name, dish_to_str(dish));
	}

	fprintf(stderr, "Cook %s - Leaving for the day...\n", name);

	return NULL;
}