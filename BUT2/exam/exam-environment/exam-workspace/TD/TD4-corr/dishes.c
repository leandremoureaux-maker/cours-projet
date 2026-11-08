/**
 * @file dishes.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief 
 * @version 0.1
 * @date 2026-09-24
 * 
 * @copyright Copyright (c) 2021-2026, INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

 // Project Includes
#include "dishes.h"

// C includes
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>
#include <time.h>

/*----------------------------------------------------------------------------
    Macro Definitions
 ----------------------------------------------------------------------------*/

#define MAX_DISH_STRING_LENGTH				4096

#define DISH_STRING_LENGTH_REMAINING(str)	(MAX_DISH_STRING_LENGTH - strlen(str)) 

/*----------------------------------------------------------------------------
    Private Enums
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Private Structures
 ----------------------------------------------------------------------------*/

typedef struct dish_s {
	/**
	 * @brief String representing the name of the dish
	 */
	char* name;

	/**
	 * @brief Time needed to cook this dish
	 */
	uint8_t cook_duration;
} dish_t;


/*----------------------------------------------------------------------------
    Private Variables Definitions
 ----------------------------------------------------------------------------*/

static dish_t dishes[] = {
	{"Fish 'n Chips", 15},
	{"Crepes", 10},
	{"Pinaple Pizza", 25},
	{"Double Steakhouse Burger", 20},
	{"Edward's Special Cakes", 5}
};

static bool rand_initialised = false;

/*----------------------------------------------------------------------------
    Public Variables Definitions
 ----------------------------------------------------------------------------*/
 
/*----------------------------------------------------------------------------
    Private Function Definitions
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Private Functions
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Public Functions
 ----------------------------------------------------------------------------*/

dish_t * dish_get_dish(dish_id_t nb)
{
	if (nb > NB_DISHES)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Dish id %d invalid (0 <= id < %d)\n", __FILE__, __LINE__, __func__, nb, NB_DISHES);
		return NULL;
	}

	return &dishes[nb];
}

/*---------------------------------------------------------------------------*/

dish_t * dish_get_random_dish(void)
{
	if (!rand_initialised)
	{
		srand(time(NULL));
		rand_initialised = true;
	}

	return &dishes[rand() % NB_DISHES];
}

/*---------------------------------------------------------------------------*/

uint8_t dish_get_cook_duration(dish_t *dish)
{
	if (dish == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No dish provided\n", __FILE__, __LINE__, __func__);
		return 0;
	}

	return dish->cook_duration;
}

/*---------------------------------------------------------------------------*/

char * dish_print_dishes(void)
{
	char * dishes_str = (char *) malloc(sizeof(char) * MAX_DISH_STRING_LENGTH);
	if(dishes_str == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] Could not create dishes string: OUT OF MEMORY\n", __FILE__, __LINE__, __func__);
		return NULL;
	}

	dishes_str[0] = '\0';

	snprintf(dishes_str, DISH_STRING_LENGTH_REMAINING(dishes_str), "**** Dishes: ****\n");
	for (dish_id_t id = 0; id < NB_DISHES && DISH_STRING_LENGTH_REMAINING(dishes_str) > 0; id++)
		snprintf(dishes_str, DISH_STRING_LENGTH_REMAINING(dishes_str), "**** > %u: %s (Cooking time: %us) ****\n", id, dishes[id].name, dishes[id].cook_duration);
	
	if (DISH_STRING_LENGTH_REMAINING(dishes_str) == 0)
		fprintf(stderr, "ERROR: [%s | %d | %s()] Dish string too long\n", __FILE__, __LINE__, __func__);
	
	return dishes_str;
}

/*---------------------------------------------------------------------------*/

char * dish_to_str(dish_t *dish)
{
	if (dish == NULL)
	{
		fprintf(stderr, "ERROR: [%s | %d | %s()] No dish provided\n", __FILE__, __LINE__, __func__);
		return NULL;
	}

	return dish->name;
}

