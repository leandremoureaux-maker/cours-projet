/**
 * @file types.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief 
 * @version 0.1
 * @date 2026-05-02
 * 
 * @copyright Copyright (c) 2024-2026, INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

#ifndef TYPES_H_
#define TYPES_H_

#ifdef __cplusplus
extern "C" {
#endif

// Module includes

// Component includes

// C includes
#include <stdint.h>

/*----------------------------------------------------------------------------
    Macro Definition
 ----------------------------------------------------------------------------*/

#define NB_NODES                            7

#define PASSWORD_LEN                        14

/*----------------------------------------------------------------------------
    Variables Definition
 ----------------------------------------------------------------------------*/

 /**
  * @brief Type definition for node ids
  * 
  */
typedef uint8_t node_id_t;

/*----------------------------------------------------------------------------
    Structure Declaration
 ----------------------------------------------------------------------------*/

/**
 * @brief Function status
 *
 * The status returned by certain functions of this module. The values allows to
 * check if all is well, or if any errors occured. Not all values are used by all
 * functions.
 */
typedef enum : uint8_t {
    /**
     * @brief The operation was successful
     */
    SUCCESS,

    /**
     * @brief The operation has failed
	 *
	 * An error has occured somewhere, stopping the operations from completing
	 * correctly. Please see logs as to more details.
     */
    FAILURE,

    /**
     * @brief The operation has already completed successfully
     *
     * Failsafe option, informing the caller if the requested function has
	 * already been called, and completed successfully. Mainly used for system
	 * initialisation of deinitialisation
     */
    RUNNING,



} status_t;

/*----------------------------------------------------------------------------
    Public function Definition
 ----------------------------------------------------------------------------*/


#ifdef __cplusplus
}
#endif

#endif // TYPES_H_