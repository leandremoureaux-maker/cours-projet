/**
 * @file queue.c
 * @author
 * @brief 
 * @version 0.1
 * @date 2026-09-24
 */

// Project Includes
#include "queue.h"

// C includes
#include <pthread.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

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
    pthread_mutex_t mutex;
    pthread_cond_t cond_add;
    pthread_cond_t cond_poll;

} queue_t;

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
 * @param   queue       Pointer to the queue to check
 * @return              True if the queue is empty, False otherwise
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
 * @param   queue       Pointer to the queue to check
 * @return              True if the queue is full, False otherwise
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
 * @param   queue       Pointer to the queue into which the element is to be
 *                      put
 * @param   elt         Pointer to the element to be put into the queue
 * @return              True if the element has been added into the queue, false
 *                      otherwise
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
 * @param   queue       Pointer to the queue to get the element from
 * @return              Pointer to the element from the queue, NULL if the queue
 *                      is empty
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
    queue->size = size;

    pthread_mutex_init(&queue->mutex, NULL);
    pthread_cond_init(&queue->cond_add, NULL);
    pthread_cond_init(&queue->cond_poll, NULL);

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

    pthread_mutex_destroy(&queue->mutex);
    pthread_cond_destroy(&queue->cond_add);
    pthread_cond_destroy(&queue->cond_poll);
    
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
    
    while (queue_is_empty(queue)) {
        pthread_cond_wait(&queue->cond_poll, &queue->mutex);
    }
    
    void *elt = queue_poll(queue);
    
    pthread_cond_signal(&queue->cond_add);
    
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
    
    while (queue_is_full(queue)) {
        pthread_cond_wait(&queue->cond_add, &queue->mutex);
    }

    queue_add(queue, elt);
    
    pthread_cond_signal(&queue->cond_poll);
    
    pthread_mutex_unlock(&queue->mutex);
}