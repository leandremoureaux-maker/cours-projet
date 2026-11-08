/**
 * @file queue.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief 
 * @version 0.1
 * @date 2026-09-24
 * 
 * @copyright Copyright (c) 2021-2026, INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

 // Project Includes
#include "queue.h"

// C includes
#include <bits/pthreadtypes.h>
#include <pthread.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

/*----------------------------------------------------------------------------
    Macro Definitions
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Private Enums
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Private Structures
 ----------------------------------------------------------------------------*/

typedef struct queue_s {

	/**
	 * @brief Pointer to the queue itself, contianing entries of pointers to the
	 * queue contents
	 */
	void ** queue;

	/**
	 * @brief Current number of elements in the queue
	 */
	uint16_t counter;

	/**
	 * @brief The current position in the queue where the next element can be
	 * added
	 */
	uint16_t add_idx;

	/**
	 * @brief The position of the oldest non removed element in the queue
	 */
	uint16_t poll_idx;

	/**
	 * @brief The max size of the queue
	 */
	uint16_t size;

	//------------
	// Thread mecanismes
	//------------

	/**
	 * @brief Boolean to inform threads the queue is closing down
	 */
	bool destroying;

	/**
	 * @brief The number of threads currently accessing the queue
	 */
	uint8_t nb_threads;

	/**
	 * @brief Mutex to secure concurrent access to the queue
	 */
	pthread_mutex_t mutex;

	/**
	 * @brief Condition mecanism for adding elements to the queue
	 */
	pthread_cond_t add_cond;

	/**
	 * @brief Condition mecanism for removing elements from the queue
	 */
	pthread_cond_t poll_cond;

	/**
	 * @brief Conditiion mecanism for when the queue can be destroyed
	 */
	pthread_cond_t destroy_cond;
} queue_t;


/*----------------------------------------------------------------------------
    Private Variables Definitions
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Public Variables Definitions
 ----------------------------------------------------------------------------*/
 
/*----------------------------------------------------------------------------
    Private Function Definitions
 ----------------------------------------------------------------------------*/

bool queue_is_empty(queue_t *queue);
bool queue_is_full(queue_t *queue);
bool queue_add(queue_t *queue, void *elt);
void * queue_poll(queue_t *queue);

/*----------------------------------------------------------------------------
    Private Functions
 ----------------------------------------------------------------------------*/

/**
 * @brief Check of the queue is empty
 * 
 * @param	queue		Pointer to the queue to check
 * @return				True if the queue is empty, False otherwise
 */
bool queue_is_empty(queue_t *queue)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return false;
	}

	return queue->counter == 0;
}

/**
 * @brief Check of the queue is full
 * 
 * @param	queue		Pointer to the queue to check
 * @return				True if the queue is full, False otherwise
 */
bool queue_is_full(queue_t *queue)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return true;
	}

	return queue->counter == queue->size;
}

/**
 * @brief Add an element into the queue
 * 
 * @param	queue		Pointer to the queue into which the element is to be
 *						put
 * @param	elt			Pointer to the element to be put into the queue
 * @return				True if the element has been added into the queue, false
 *						otherwise
 */
bool queue_add(queue_t *queue, void *elt)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return false;
	}
	if(elt == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No element provided\n", __FILE__, __LINE__, __func__);
		return false;
	}
	if (queue_is_full(queue))
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Queue is full\n", __FILE__, __LINE__, __func__);
		return false;
	}

	queue->queue[queue->add_idx++] = elt;
	queue->add_idx %= queue->size;
	queue->counter++;
	return true;
}

/**
 * @brief Get the first element from the queue
 * 
 * @param	queue		Pointer to the queue to get the element from
 * @return				Pointer to the element from the queue, NULL if the queue
 *						is empty
 */
void * queue_poll(queue_t *queue)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return NULL;
	}
	if(queue_is_empty(queue))
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Queue is empty\n", __FILE__, __LINE__, __func__);
		return NULL;
	}

	void* elt = queue->queue[queue->poll_idx];
	queue->queue[queue->poll_idx++] = NULL;
	queue->poll_idx %= queue->size;
	queue->counter--;
	return elt;
}

/*----------------------------------------------------------------------------
    Public Functions
 ----------------------------------------------------------------------------*/

queue_t * queue_new(uint16_t size)
{
	if (size == 0)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Could not create queue of size 0\n", __FILE__, __LINE__, __func__);
		return NULL;
	}

	queue_t *queue = (queue_t*) malloc(sizeof(queue_t));
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Could not create queue: OUT OF MEMORY\n", __FILE__, __LINE__, __func__);
		return NULL;
	}


	queue->queue = (void**) malloc(sizeof(void *) * size);
	if(queue->queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Could not create queue list of size %u\n", __FILE__, __LINE__, __func__, size);
		free(queue);
		return NULL;
	}

	queue->counter = 0;
	queue->add_idx = 0;
	queue->poll_idx = 0;
	queue->nb_threads = 0;
	queue->size = size;

	queue->destroying = false;
	if (pthread_mutex_init(&queue->mutex, NULL) != 0)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Could not create mutex\n", __FILE__, __LINE__, __func__);
		free(queue->queue);
		free(queue);
		return NULL;
	}

	if (pthread_cond_init(&queue->add_cond, NULL) != 0)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Could not create add condition\n", __FILE__, __LINE__, __func__);
		pthread_mutex_destroy(&queue->mutex);
		free(queue->queue);
		free(queue);
		return NULL;
	}

	if (pthread_cond_init(&queue->poll_cond, NULL) != 0)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Could not create poll condition\n", __FILE__, __LINE__, __func__);
		pthread_cond_destroy(&queue->add_cond);
		pthread_mutex_destroy(&queue->mutex);
		free(queue->queue);
		free(queue);
		return NULL;
	}

	if (pthread_cond_init(&queue->destroy_cond, NULL) != 0)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Could not create destroy condition\n", __FILE__, __LINE__, __func__);
		pthread_cond_destroy(&queue->poll_cond);
		pthread_cond_destroy(&queue->add_cond);
		pthread_mutex_destroy(&queue->mutex);
		free(queue->queue);
		free(queue);
		return NULL;
	}

	return queue;
}

/*---------------------------------------------------------------------------*/

void queue_destroy(queue_t *queue)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return;
	}

	pthread_mutex_lock(&queue->mutex);
	queue->destroying = true;

	pthread_cond_broadcast(&queue->add_cond);
	pthread_cond_broadcast(&queue->poll_cond);

	while (queue->nb_threads > 0)
		pthread_cond_wait(&queue->destroy_cond, &queue->mutex);

	pthread_mutex_unlock(&queue->mutex);

	pthread_cond_destroy(&queue->destroy_cond);
	pthread_cond_destroy(&queue->poll_cond);
	pthread_cond_destroy(&queue->add_cond);
	pthread_mutex_destroy(&queue->mutex);

	free(queue->queue);
	free(queue);
}

/*---------------------------------------------------------------------------*/

uint16_t queue_get_nb_elements(queue_t *queue)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return 0;
	}

	return queue->counter;
}

/*---------------------------------------------------------------------------*/

void queue_clear(queue_t *queue)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return;
	}

	for (uint16_t i = 0; i < queue->counter; i++)
		queue->queue[i] = NULL;

	queue->counter = 0;
	queue->add_idx = 0;
	queue->poll_idx = 0;
}

/*---------------------------------------------------------------------------*/

void * queue_wait_poll(queue_t *queue)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return NULL;
	}

	pthread_mutex_lock(&queue->mutex);

	if (queue->destroying)
	{
		pthread_mutex_unlock(&queue->mutex);
		return NULL;
	}

	queue->nb_threads++;

	while (queue_is_empty(queue) && !queue->destroying)
	{
		pthread_cond_wait(&queue->poll_cond, &queue->mutex);
	}

	if (queue->destroying)
	{
		queue->nb_threads--;
		if (queue->nb_threads == 0)
			pthread_cond_signal(&queue->destroy_cond);
		pthread_mutex_unlock(&queue->mutex);
		return NULL;
	}

	void *elt = queue_poll(queue);

	pthread_cond_signal(&queue->add_cond);

	queue->nb_threads--;

	if (queue->nb_threads == 0 && queue->destroying)
		pthread_cond_signal(&queue->destroy_cond);

	pthread_mutex_unlock(&queue->mutex);

	return elt;
}

/*---------------------------------------------------------------------------*/

void queue_wait_add(queue_t *queue, void *elt)
{
	if(queue == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No queue provided\n", __FILE__, __LINE__, __func__);
		return;
	}
	if(elt == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No element provided\n", __FILE__, __LINE__, __func__);
		return;
	}

	pthread_mutex_lock(&queue->mutex);

	if (queue->destroying)
	{
		pthread_mutex_unlock(&queue->mutex);
		return;
	}

	queue->nb_threads++;

	while (queue_is_full(queue) && !queue->destroying)
	{
		pthread_cond_wait(&queue->add_cond, &queue->mutex);
	}

	if (queue->destroying)
	{
		queue->nb_threads--;
		if (queue->nb_threads == 0)
			pthread_cond_signal(&queue->destroy_cond);
		pthread_mutex_unlock(&queue->mutex);
		return;
	}

	queue_add(queue, elt);

	pthread_cond_signal(&queue->poll_cond);

	queue->nb_threads--;

	if (queue->nb_threads == 0 && queue->destroying)
		pthread_cond_signal(&queue->destroy_cond);

	pthread_mutex_unlock(&queue->mutex);
}
