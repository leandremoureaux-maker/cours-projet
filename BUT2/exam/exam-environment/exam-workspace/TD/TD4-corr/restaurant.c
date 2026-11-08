/**
 * @file restaurant.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Restaurant source file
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
#include <signal.h>
#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>

// -----------------------------------------
// Macro definitions
// -----------------------------------------

#define MAX_ORDERS				5

// -----------------------------------------
// Variable definitions
// -----------------------------------------

static bool shutdown = false;

// -----------------------------------------
// Function definitions
// -----------------------------------------

void signal_handler(int sig);

// -----------------------------------------
// Function implementation
// -----------------------------------------

/**
 * @brief Signal handler for SIGINT
 * 
 * @param	sig		Captured signal
 */
void signal_handler(int sig)
{
	if (sig == SIGINT)
	{
		fprintf(stdout, "\nThe restaurant is closed...\n");
		shutdown = true;
	}
	else {
		fprintf(stderr, "Unexpected signal received, ignoring\n");
	}
}

/**
 * @brief Main restaurant function
 * 
 * @param	argc	Number of arguments
 * @param	argv	Array of string arguments
 * @return			Program exit value
 */
int main(int argc, char* argv[])
{
	// Check arg length
	if (argc != 2)
	{
		fprintf(stderr, "Invalid number of arguments %d, expected 1\n", argc - 1);
		return EXIT_FAILURE;
	}

	// Get the number of cooks
	int nb_cooks = atoi(argv[1]);
	if(nb_cooks == 0)
	{
		fprintf(stderr, "Please specify at least one cook\n");
		return EXIT_FAILURE;
	}

	// Set signal handler
	signal(SIGINT, signal_handler);

	// Create the queue
	queue_t *queue = queue_new(MAX_ORDERS);

	fprintf(stdout, "Opening the restaurant with %d cooks...\n", nb_cooks);

	// Start cooks
	pthread_t cooks[nb_cooks];
	char name[64];
	for(int i = 0; i < nb_cooks; i++)
	{
		pthread_create(&cooks[i], NULL, cook_worker, queue);
		sprintf(name, "%d", i + 1);
		pthread_setname_np(cooks[i], name);
	}

	// Quick sleep to allow cooks to start
	usleep(500);

	// Pick random order until shutdown requested
	dish_t *dish = NULL;
	while(!shutdown)
	{
		dish = dish_get_random_dish();
		fprintf(stdout, "Adding dish %s to orders...\n", dish_to_str(dish));
		queue_wait_add(queue, dish);
		sleep(1);
	}

	// Destroy the queue
	fprintf(stdout, "Removing all remaining orders\n");
	queue_destroy(queue);

	// Wait for all cooks to stop
	fprintf(stdout, "Waiting for cooks to stop working\n");
	for(int i = 0; i < nb_cooks; i++)
		pthread_join(cooks[i], NULL);

	fprintf(stdout, "The restaurant is now closed...\n");

	return EXIT_SUCCESS;
}