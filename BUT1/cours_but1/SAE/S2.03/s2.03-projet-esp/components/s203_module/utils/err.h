/**
 * @file err.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief 
 * @version 0.1
 * @date 2026-05-02
 * 
 * @copyright Copyright (c) 2024-2026, INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

#ifndef ERR_H_
#define ERR_H_

#ifdef __cplusplus
extern "C" {
#endif

// Driver includes

// Component includes

// C includes

/*----------------------------------------------------------------------------
    Macro Definition
 ----------------------------------------------------------------------------*/

#define GOTO_ON_FALSE(x, goto_target, format, ...)		do { 					\
		bool err_rc_ = (x);														\
		if (unlikely(!err_rc_)) { 												\
			ret = err_rc_;														\
			LOG_ERR(format __VA_OPT__(,) __VA_ARGS__);							\
			goto goto_target;													\
		}																		\
	} while(0)

#define GOTO_ON_ESP_ERROR(x, goto_target, format, ...)	do {					\
		esp_err_t err_rc_ = (x);												\
		if (unlikely(err_rc_ != ESP_OK )) {										\
			ret = err_rc_;														\
			LOG_ERR(format __VA_OPT__(,) __VA_ARGS__);							\
			goto goto_target;													\
		}																		\
	} while(0);

/*----------------------------------------------------------------------------
    Variables Definition
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Structure Declaration
 ----------------------------------------------------------------------------*/

 /*----------------------------------------------------------------------------
    Private functions Definition
 ----------------------------------------------------------------------------*/

/*----------------------------------------------------------------------------
    Public functions Definition
 ----------------------------------------------------------------------------*/


#ifdef __cplusplus
}
#endif

#endif // ERR_H_