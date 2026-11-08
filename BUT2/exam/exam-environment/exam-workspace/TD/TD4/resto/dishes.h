/**
 * @file dishes.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief 
 * @version 0.1
 * @date 2026-09-24
 * 
 * @copyright Copyright (c) 2021-2026, INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

#ifndef DISHES_H
#define DISHES_H

// Project Includes

// C Includes
#include <stdint.h>

/*----------------------------------------------------------------------------
    Macro Definitions
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Public Enums
 ----------------------------------------------------------------------------*/

typedef enum : uint8_t {
	FISHNCHIPS = 0,
	CREPES,
	PIZZA,
	BURGER,
	CAKE,

	// Add new dishes here

	NB_DISHES	// Must be last element, represents the total number of dishes
} dish_id_t;

/*----------------------------------------------------------------------------
    Public Structures
 ----------------------------------------------------------------------------*/

typedef struct dish_s dish_t;

/*----------------------------------------------------------------------------
    Public Variables
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Public Functions
 ----------------------------------------------------------------------------*/

/**
 * @brief Get a dish from it's ID number
 * 
 * @param	nb		The ID number of the dish
 * @return			Pointer to the private dish structure of the requested dish
 *					NULL if the dish doesn't exist
 */
dish_t * dish_get_dish(dish_id_t nb);

/**
 * @brief Get a random dish
 * 
 * @return			Pointer to the private dish structure of a random dish
 */
dish_t * dish_get_random_dish(void);

/**
 * @brief Get the cooking duration
 * 
 * @param	dish	Pointer to the current dish
 * @return			The cooking duration of the provided dish
 */
uint8_t dish_get_cook_duration(dish_t *dish);

/**
 * @brief Get the information of all dishes
 *
 * @return			Pointer to a string contining all dishes.
 *					The pointer MUST BE FREED after use
 */
char * dish_print_dishes(void);

/**
 * @brief Get the name of the dish
 * 
 * @param	dish	Pointer to the current dish
 * @return			Pointer to the dishes name
 */
char * dish_to_str(dish_t *dish);

#endif