/**
 * @file log.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief
 * @version 0.1
 * @date 2024-07-04
 *
 * @copyright Copyright (c) 2024
 *
 */

#ifndef LOG_H_
#define LOG_H_

// Module includes
#include "graphics/graphics.h"
#include "net/linkaddr.h"

// Component includes

// C includes
#include <stdio.h>

#ifdef __cplusplus
extern "C" {
#endif

/*----------------------------------------------------------------------------
    Log level macros
 ----------------------------------------------------------------------------*/

#ifdef CONFIG_LOG_LEVEL_NET
#define LOG_LEVEL_NET												CONFIG_LOG_LEVEL_NET
#else
#define LOG_LEVEL_NET												LOG_LEVEL_NONE
#endif
#ifdef CONFIG_LOG_LEVEL_NET_UTILS
#define LOG_LEVEL_NET_UTILS											CONFIG_LOG_LEVEL_NET_UTILS
#else
#define LOG_LEVEL_NET_UTILS											LOG_LEVEL_NONE
#endif

#ifdef CONFIG_LOG_LEVEL_SYS
#define LOG_LEVEL_SYS												CONFIG_LOG_LEVEL_SYS
#else
#define LOG_LEVEL_SYS												LOG_LEVEL_NONE
#endif

#ifdef CONFIG_LOG_LEVEL_CORE
#define LOG_LEVEL_CORE												CONFIG_LOG_LEVEL_CORE
#else
#define LOG_LEVEL_CORE												LOG_LEVEL_INFO
#endif

#ifdef CONFIG_LOG_LEVEL_MAC
#define LOG_LEVEL_MAC												CONFIG_LOG_LEVEL_MAC
#else
#define LOG_LEVEL_MAC												LOG_LEVEL_NONE
#endif

#ifdef CONFIG_LOG_LEVEL_IEEE80211
#define LOG_LEVEL_IEEE80211											CONFIG_LOG_LEVEL_IEEE80211
#else
#define LOG_LEVEL_IEEE80211											LOG_LEVEL_NONE
#endif

#ifdef CONFIG_LOG_LEVEL_NETAPP
#define LOG_LEVEL_NETAPP											CONFIG_LOG_LEVEL_NETAPP
#else
#define LOG_LEVEL_NETAPP											LOG_LEVEL_NONE
#endif

#ifdef CONFIG_LOG_LEVEL_PING
#define LOG_LEVEL_PING												CONFIG_LOG_LEVEL_PING
#else
#define LOG_LEVEL_PING												LOG_LEVEL_NONE
#endif

#ifdef CONFIG_LOG_LEVEL_CHAT
#define LOG_LEVEL_CHAT												CONFIG_LOG_LEVEL_CHAT
#else
#define LOG_LEVEL_CHAT												LOG_LEVEL_NONE
#endif

/*----------------------------------------------------------------------------
    Log colour macros
 ----------------------------------------------------------------------------*/

/*-----
    Log colour reset
 -----*/

/**
 * @brief Reset Colour
 *
 * Terminal escape code to reset both text and background colour
 */
#define COLOUR_RESET												"\033[00;0m"

/*-----
    Log colour text
 -----*/

/**
 * @brief Black Text
 *
 * Terminal escape code for black text
 */
#define COLOUR_BLACK_TEXT											"\033[00;30m"

/**
 * @brief Red Text
 *
 * Terminal escape code for red text
 */
#define COLOUR_RED_TEXT                                             "\033[00;31m"

/**
 * @brief Green Text
 *
 * Terminal escape code for green text
 */
#define COLOUR_GREEN_TEXT                                    		"\033[00;32m"

/**
 * @brief Yellow Text
 *
 * Terminal escape code for yellow text
 */
#define COLOUR_YELLOW_TEXT											"\033[00;33m"

/**
 * @brief Blue Text
 *
 * Terminal escape code for blue text
 */
#define COLOUR_BLUE_TEXT                                          	"\033[00;34m"

/**
 * @brief Purple Text
 *
 * Terminal escape code for purple text
 */
#define COLOUR_PURPLE_TEXT											"\033[00;35m"

/**
 * @brief Cyan Text
 *
 * Terminal escape code for cyan text
 */
#define COLOUR_CYAN_TEXT											"\033[00;36m"

/**
 * @brief White Text
 *
 * Terminal escape code for white text
 */
#define COLOUR_WHITE_TEXT											"\033[00;37m"

/*-----
    Log colour background
 -----*/

/**
 * @brief Black Background
 *
 * Terminal escape code for black background
 */
#define COLOUR_BLACK_BG												"\033[00;40m"

/**
 * @brief Red Background
 *
 * Terminal escape code for red background
 */
#define COLOUR_RED_BG												"\033[00;41m"

/**
 * @brief Green Background
 *
 * Terminal escape code for green background
 */
#define COLOUR_GREEN_BG	                                    		"\033[00;42m"

/**
 * @brief Yellow Background
 *
 * Terminal escape code for yellow background
 */
#define COLOUR_YELLOW_BG											"\033[00;43m"

/**
 * @brief Blue Background
 *
 * Terminal escape code for blue background
 */
#define COLOUR_BLUE_BG                                          	"\033[00;44m"

/**
 * @brief Purple Background
 *
 * Terminal escape code for purple background
 */
#define COLOUR_PURPLE_BG											"\033[00;45m"

/**
 * @brief Cyan Background
 *
 * Terminal escape code for cyan background
 */
#define COLOUR_CYAN_BG												"\033[00;46m"

/**
 * @brief White Background
 *
 * Terminal escape code for red background
 */
#define COLOUR_WHITE_BG												"\033[00;47m"

/**
 * @brief Resets the log colour
 *
 * Removes all custom log colouring, text or background, and returns to the default
 * value
 */
#define LOG_COLOUR_RESET											COLOUR_RESET

/**
 * Se the default colours for all log levels, for both text and background
 */

// Error level
#ifndef LOG_COLOUR_TEXT_ERR
#define LOG_COLOUR_TEXT_ERR											COLOUR_RED_TEXT
#endif

#ifndef LOG_COLOUR_BG_ERR
#define LOG_COLOUR_BG_ERR											COLOUR_RED_BG
#endif

// Warning level
#ifndef LOG_COLOUR_TEXT_WARN
#define LOG_COLOUR_TEXT_WARN										COLOUR_YELLOW_TEXT
#endif

#ifndef LOG_COLOUR_BG_WARN
#define LOG_COLOUR_BG_WARN											COLOUR_YELLOW_BG
#endif

// Information level
#ifndef LOG_COLOUR_TEXT_INFO
#define LOG_COLOUR_TEXT_INFO										COLOUR_BLUE_TEXT
#endif

#ifndef LOG_COLOUR_BG_INFO
#define LOG_COLOUR_BG_INFO											COLOUR_BLUE_BG
#endif

// Debug level
#ifndef LOG_COLOUR_TEXT_DBG
#define LOG_COLOUR_TEXT_DBG											COLOUR_GREEN_TEXT
#endif

#ifndef LOG_COLOUR_BG_DBG
#define LOG_COLOUR_BG_DBG											COLOUR_GREEN_BG
#endif

// General output level
#ifndef LOG_COLOUR_TEXT_PRINT
#define LOG_COLOUR_TEXT_PRINT										COLOUR_CYAN_TEXT
#endif

#ifndef LOG_COLOUR_BG_PRINT
#define LOG_COLOUR_BG_PRINT											COLOUR_CYAN_BG
#endif

/*----------------------------------------------------------------------------
    Log level names
 ----------------------------------------------------------------------------*/

// General output level
#ifndef LOG_LEVEL_NONE_STR
#define LOG_LEVEL_NONE_STR											"None"
#endif
#ifndef LOG_LEVEL_NONE_KEY
#define LOG_LEVEL_NONE_KEY											"PRINT"
#endif
#ifndef LOG_LEVEL_NONE_CHAR
#define LOG_LEVEL_NONE_CHAR											'P'
#endif

#ifndef LOG_LEVEL_ERR_STR
#define LOG_LEVEL_ERR_STR											"Errors"
#endif
#ifndef LOG_LEVEL_ERR_KEY
#define LOG_LEVEL_ERR_KEY											"ERR"
#endif
#ifndef LOG_LEVEL_ERR_CHAR
#define LOG_LEVEL_ERR_CHAR											'E'
#endif

#ifndef LOG_LEVEL_WARN_STR
#define LOG_LEVEL_WARN_STR											"Warnings"
#endif
#ifndef LOG_LEVEL_WARN_KEY
#define LOG_LEVEL_WARN_KEY											"WARN"
#endif
#ifndef LOG_LEVEL_WARN_CHAR
#define LOG_LEVEL_WARN_CHAR											'W'
#endif

#ifndef LOG_LEVEL_INFO_STR
#define LOG_LEVEL_INFO_STR											"Info"
#endif
#ifndef LOG_LEVEL_INFO_KEY
#define LOG_LEVEL_INFO_KEY											"INFO"
#endif
#ifndef LOG_LEVEL_INFO_CHAR
#define LOG_LEVEL_INFO_CHAR											'I'
#endif

#ifndef LOG_LEVEL_DBG_STR
#define LOG_LEVEL_DBG_STR											"Debug"
#endif
#ifndef LOG_LEVEL_DBG_KEY
#define LOG_LEVEL_DBG_KEY											"DBG"
#endif
#ifndef LOG_LEVEL_DBG_CHAR
#define LOG_LEVEL_DBG_CHAR											'D'
#endif

#ifndef LOG_LEVEL_UNKNOWN_STR
#define LOG_LEVEL_UNKNOWN_STR										"N/A"
#endif
#ifndef LOG_LEVEL_UNKNOWN_CHAR
#define LOG_LEVEL_UNKNOWN_CHAR										'?'
#endif

/*----------------------------------------------------------------------------
    Log macros configuration
 ----------------------------------------------------------------------------*/

#ifdef CONFIG_LOG_COLOURED_TEXT
#define LOG_COLOURED_TEXT											CONFIG_LOG_COLOURED_TEXT
#else
#define LOG_COLOURED_TEXT											1
#endif

#ifdef CONFIG_LOG_COLOURED_BG
#define LOG_COLOURED_BG												CONFIG_LOG_COLOURED_BG
#else
#define LOG_COLOURED_BG												!LOG_COLOURED_TEXT
#endif

#ifdef CONFIG_LOG_WITH_NAME
#define LOG_WITH_NAME												CONFIG_LOG_WITH_NAME
#else
#define LOG_WITH_NAME												1
#endif

#ifdef CONFIG_LOG_WITH_NAME_COMPACT
#define LOG_WITH_NAME_COMPACT										CONFIG_LOG_WITH_NAME_COMPACT
#else
#define LOG_WITH_NAME_COMPACT										0
#endif

#ifdef CONFIG_LOG_WITH_CODE
#define LOG_WITH_CODE												CONFIG_LOG_WITH_CODE
#else
#define LOG_WITH_CODE												0
#endif

#ifdef CONFIG_LOG_OUTPUT
#define LOG_OUTPUT(fmt, ...)										CONFIG_LOG_OUTPUT(fmt, ##__VA_ARGS__)
#else
#define LOG_OUTPUT(fmt, ...)										printf(fmt, ##__VA_ARGS__)
#endif

#ifdef CONFIG_LOG_WITH_LINKADDR_COMPACT
#define LOG_WITH_LINKADDR_COMPACT									CONFIG_LOG_WITH_LINKADDR_COMPACT
#else
#define LOG_WITH_LINKADDR_COMPACT									0
#endif

#ifdef CONFIG_LOG_OUTPUT_NAME
#define LOG_OUTPUT_NAME(...)										CONFIG_LOG_OUTPUT_NAME(##__VA_ARGS__)
#else
#define LOG_OUTPUT_NAME(level)										LOG_OUTPUT("[");\
																	if(LOG_COLOURED_TEXT)\
																	{\
																		LOG_OUTPUT("%s", log_to_colour_text(level));\
																	}\
																	else if(LOG_COLOURED_BG)\
																	{\
																		LOG_OUTPUT("%s", log_to_colour_bg(level));\
																	}\
																	if(LOG_WITH_NAME_COMPACT)\
																	{\
																		LOG_OUTPUT("%c-%-5s", log_to_char(level), LOG_NAME_COMPACT != NULL ? LOG_NAME_COMPACT : LOG_NAME);\
																	}\
																	else \
																	{\
																		LOG_OUTPUT("%-5s - %-10s", log_to_key(level), LOG_NAME);\
																	}\
																	if(LOG_COLOURED_TEXT || LOG_COLOURED_BG)\
																	{\
																		LOG_OUTPUT(LOG_COLOUR_RESET);\
																	}\
																	LOG_OUTPUT("] ")
#endif

#ifdef CONFIG_LOG_OUTPUT_CODE
#define LOG_OUTPUT_CODE												CONFIG_OUTPUT_CODE
#else
#define LOG_OUTPUT_CODE												LOG_OUTPUT("[%s: %d] ", __FILE__, __LINE__)
#endif

/*----------------------------------------------------------------------------
    Log function macros
 ----------------------------------------------------------------------------*/

#define LOG(newline, level, output)									do{\
																		if(newline)\
																		{\
																			LOG_OPENER(level);\
																		}\
																		output;\
																	} while(0)

#define LOG_OPENER(level)											if(LOG_WITH_NAME) \
																	{ \
																		LOG_OUTPUT_NAME(level);\
																	}\
																	if(LOG_WITH_CODE) \
																	{\
																		LOG_OUTPUT_CODE;\
																	}


#if defined(__cplusplus) && (__cplusplus >  201703L)

#define LOG_TEXT(newline, level, fmt, ...)							do{ \
																		if(level <= LOG_LEVEL)\
																		{\
																			LOG(newline, level, LOG_OUTPUT(fmt __VA_OPT__(,) __VA_ARGS__));\
																			if (newline) { \
																				graphics_update_log(level, LOG_NAME_COMPACT != NULL ? LOG_NAME_COMPACT : LOG_NAME, ""); \
																			} \
																			graphics_update_log(level, NULL, fmt __VA_OPT__(,) __VA_ARGS__); \
																		} \
																	} while(0);

#else

#define LOG_TEXT(newline, level, fmt, ...)							do{ \
																		if(level <= LOG_LEVEL)\
																		{\
																			LOG(newline, level, LOG_OUTPUT(fmt, ##__VA_ARGS__));\
																			if (newline) { \
																				graphics_update_log(level, LOG_NAME_COMPACT != NULL ? LOG_NAME_COMPACT : LOG_NAME, ""); \
																			} \
																			graphics_update_log(level, NULL, fmt, ##__VA_ARGS__); \
																		} \
																	} while(0);


#endif //defined(__cplusplus) && (__cplusplus >  201703L)

#define LOG_EMPTY(level)											do {\
																		if(level <= LOG_LEVEL)\
																			LOG_OUTPUT("\n");\
																	} while(0)

/*
#define LOG_LLADDR(newline, level, ...)								do { \
																		if(level < LOG_LEVEL)\
																		{\
																			LOG_OPENER(newline, level) \
																			if(LOG_WITH_LINKADDR_COMPACT)\
																				log_linkaddr_short(__VA_ARGS__);\
																			else\
																				log_linkaddr(__VA_ARGS__);\
																		}\
																	} while(0)
																	*/

#define LOG_LLADDR(newline, level, ...)								do {\
																		if(level <= LOG_LEVEL)\
																			LOG(newline, level, \
																			if(LOG_WITH_LINKADDR_COMPACT)\
																				log_linkaddr_short(newline, level, __VA_ARGS__);\
																			else\
																				log_linkaddr(newline, level, __VA_ARGS__);\
																		);\
																	} while(0)

#define LOG_BYTES(newline, level, ...)								do {\
																		if(level <= LOG_LEVEL)\
																			LOG(newline, level, log_bytes(newline, level, __VA_ARGS__));\
																	} while(0)


#define LOG_BITS(newline, level, ...)								do {\
																		if(level <= LOG_LEVEL)\
																			LOG(newline, level, log_bits(newline, level, __VA_ARGS__));\
																	} while(0)


#define LOG_FLAG(newline, level, ...)								do {\
																		if(level <= LOG_LEVEL)\
																			LOG(newline, level, log_flag(newline, level, __VA_ARGS__));\
																	} while(0)


/*----------------------------------------------------------------------------
    Log command macros
 ----------------------------------------------------------------------------*/

#define LOG_ERR(...)												LOG_TEXT(true, LOG_LEVEL_ERR, __VA_ARGS__)
#define LOG_WARN(...)												LOG_TEXT(true, LOG_LEVEL_WARN, __VA_ARGS__)
#define LOG_INFO(...)												LOG_TEXT(true, LOG_LEVEL_INFO, __VA_ARGS__)
#define LOG_DBG(...)												LOG_TEXT(true, LOG_LEVEL_DBG, __VA_ARGS__)
#define LOG_PRINT(...)												LOG_TEXT(true, LOG_LEVEL_NONE, __VA_ARGS__)

#define LOG_ERR_(...)												LOG_TEXT(false, LOG_LEVEL_ERR, __VA_ARGS__)
#define LOG_WARN_(...)												LOG_TEXT(false, LOG_LEVEL_WARN, __VA_ARGS__)
#define LOG_INFO_(...)												LOG_TEXT(false, LOG_LEVEL_INFO, __VA_ARGS__)
#define LOG_DBG_(...)												LOG_TEXT(false, LOG_LEVEL_DBG, __VA_ARGS__)
#define LOG_PRINT_(...)												LOG_TEXT(false, LOG_LEVEL_NONE, __VA_ARGS__)

#define LOG_EMPTY_ERR()												LOG_EMPTY(LOG_LEVEL_ERR)
#define LOG_EMPTY_WARN()											LOG_EMPTY(LOG_LEVEL_WARN)
#define LOG_EMPTY_INFO()											LOG_EMPTY(LOG_LEVEL_INFO)
#define LOG_EMPTY_DBG()												LOG_EMPTY(LOG_LEVEL_DBG)
#define LOG_EMPTY_PRINT()											LOG_EMPTY(LOG_LEVEL_NONE)

#define LOG_LLADDR_ERR(addr)										LOG_LLADDR(true, LOG_LEVEL_ERR, addr)
#define LOG_LLADDR_WARN(addr)										LOG_LLADDR(true, LOG_LEVEL_WARN, addr)
#define LOG_LLADDR_INFO(addr)										LOG_LLADDR(true, LOG_LEVEL_INFO, addr)
#define LOG_LLADDR_DBG(addr)										LOG_LLADDR(true, LOG_LEVEL_DBG, addr)
#define LOG_LLADDR_PRINT(addr)										LOG_LLADDR(true, LOG_LEVEL_NONE, addr)

#define LOG_LLADDR_ERR_(addr)										LOG_LLADDR(false, LOG_LEVEL_ERR, addr)
#define LOG_LLADDR_WARN_(addr)										LOG_LLADDR(false, LOG_LEVEL_WARN, addr)
#define LOG_LLADDR_INFO_(addr)										LOG_LLADDR(false, LOG_LEVEL_INFO, addr)
#define LOG_LLADDR_DBG_(addr)										LOG_LLADDR(false, LOG_LEVEL_DBG, addr)
#define LOG_LLADDR_PRINT_(addr)										LOG_LLADDR(false, LOG_LEVEL_NONE, addr)

#define LOG_BYTES_ERR(bytes, len)									LOG_BYTES(true, LOG_LEVEL_ERR, bytes, len)
#define LOG_BYTES_WARN(bytes, len)									LOG_BYTES(true, LOG_LEVEL_WARN, bytes, len)
#define LOG_BYTES_INFO(bytes, len)									LOG_BYTES(true, LOG_LEVEL_INFO, bytes, len)
#define LOG_BYTES_DBG(bytes, len)									LOG_BYTES(true, LOG_LEVEL_DBG, bytes, len)
#define LOG_BYTES_PRINT(bytes, len)									LOG_BYTES(true, LOG_LEVEL_NONE, bytes, len)

#define LOG_BYTES_ERR_(bytes, len)									LOG_BYTES(false, LOG_LEVEL_ERR, bytes, len)
#define LOG_BYTES_WARN_(bytes, len)									LOG_BYTES(false, LOG_LEVEL_WARN, bytes, len)
#define LOG_BYTES_INFO_(bytes, len)									LOG_BYTES(false, LOG_LEVEL_INFO, bytes, len)
#define LOG_BYTES_DBG_(bytes, len)									LOG_BYTES(false, LOG_LEVEL_DBG, bytes, len)
#define LOG_BYTES_PRINT_(bytes, len)								LOG_BYTES(false, LOG_LEVEL_NONE, bytes, len)

#define LOG_BITS_ERR(bits, len)										LOG_BITS(true, LOG_LEVEL_ERR, bits, len)
#define LOG_BITS_WARN(bits, len)									LOG_BITS(true, LOG_LEVEL_WARN, bits, len)
#define LOG_BITS_INFO(bits, len)									LOG_BITS(true, LOG_LEVEL_INFO, bits, len)
#define LOG_BITS_DBG(bits, len)										LOG_BITS(true, LOG_LEVEL_DBG, bits, len)
#define LOG_BITS_PRINT(bits, len)									LOG_BITS(true, LOG_LEVEL_NONE, bits, len)

#define LOG_BITS_ERR_(bits, len)									LOG_BITS(false, LOG_LEVEL_ERR, bits, len)
#define LOG_BITS_WARN_(bits, len)									LOG_BITS(false, LOG_LEVEL_WARN, bits, len)
#define LOG_BITS_INFO_(bits, len)									LOG_BITS(false, LOG_LEVEL_INFO, bits, len)
#define LOG_BITS_DBG_(bits, len)									LOG_BITS(false, LOG_LEVEL_DBG, bits, len)
#define LOG_BITS_PRINT_(bits, len)									LOG_BITS(false, LOG_LEVEL_NONE, bits, len)

#define LOG_FLAG_ERR(flags, len, flag, name)						LOG_FLAG(true, LOG_LEVEL_ERR, flags, len, flag, name)
#define LOG_FLAG_WARN(flags, len, flag, name)						LOG_FLAG(true, LOG_LEVEL_WARN, flags, len, flag, name)
#define LOG_FLAG_INFO(flags, len, flag, name)						LOG_FLAG(true, LOG_LEVEL_INFO, flags, len, flag, name)
#define LOG_FLAG_DBG(flags, len, flag, name)						LOG_FLAG(true, LOG_LEVEL_DBG, flags, len, flag, name)
#define LOG_FLAG_PRINT(flags, len, flag, name)						LOG_FLAG(true, LOG_LEVEL_NONE, flags, len, flag, name)

#define LOG_FLAG_ERR_(flags, len, flag, name)						LOG_FLAG(false, LOG_LEVEL_ERR, flags, len, flag, name)
#define LOG_FLAG_WARN_(flags, len, flag, name)						LOG_FLAG(false, LOG_LEVEL_WARN, flags, len, flag, name)
#define LOG_FLAG_INFO_(flags, len, flag, name)						LOG_FLAG(false, LOG_LEVEL_INFO, flags, len, flag, name)
#define LOG_FLAG_DBG_(flags, len, flag, name)						LOG_FLAG(false, LOG_LEVEL_DBG, flags, len, flag, name)
#define LOG_FLAG_PRINT_(flags, len, flag, name)						LOG_FLAG(false, LOG_LEVEL_NONE, flags, len, flag, name)


/*----------------------------------------------------------------------------
    Log types
 ----------------------------------------------------------------------------*/

/**
 * @brief Log level values
 *
 * Acceptable values for the log level. Any other value is considered as not valid,
 * and the level is considered as LOG_LEVEL_NONE
 */
typedef enum log_level : uint8_t {
	// No logs are printed
    LOG_LEVEL_NONE = 0,

	// Only error logs are printed
    LOG_LEVEL_ERR,

	// Only errors and warnings are printed
    LOG_LEVEL_WARN,

	// Only errors, warnings and information logs are printed
    LOG_LEVEL_INFO,

	// All logs are printed
    LOG_LEVEL_DBG,
} log_level_t;

/*----------------------------------------------------------------------------
    Log function signatures
 ----------------------------------------------------------------------------*/

/**
 * @brief Print the mac address
 *
 * @param addr the address to print
 *
 * Print the mac address in the format aa:bb:cc:dd:ee:ff
 */
void log_linkaddr(bool, log_level_t, const linkaddr_t*);

/**
 * @brief Print a shortened mac address
 *
 * @param addr the address to print
 *
 * Print the mac address in a shortened format as MAC-eeff
 */
void log_linkaddr_short(bool, log_level_t, const linkaddr_t*);

/**
 * @brief Print the contents as a byte array
 *
 * @param data pointer to byte array
 * @param len length of byte array
 *
 * Prints the contents of the byte array in hexadecimal format
 */
void log_bytes(bool, log_level_t, const uint8_t*, size_t);

/**
 * @brief Print the contents as a bit array
 *
 * @param data pointer to array of bytes
 * @param len length of byte array
 *
 * Prints the contents of the byte array in binary format
 */
void log_bits(bool, log_level_t, const uint8_t*, size_t);

/**
 * @brief Print the presence of a flag
 *
 * @param flags variable containing flags present
 * @param flag flag to check of present
 * @param name string representation of the flag
 *
 * Prints if a flag is present in a common format. Only the bit coresponding
 * to the requested flag is printed, with all others as dots.
 */
void log_flag(bool, log_level_t, const uint8_t*, size_t, uint32_t, char*);

/**
 * @brief Get the log level of a core component
 *
 * @param component name of core component
 * @return the components log level
 *
 * Return the log level of the specified core component
 */
log_level_t log_get_level(const char*);

/**
 * @brief Get the log level name
 *
 * @param level the log level
 * @return string representation of the log level
 *
 * Converts the requested log level into its corresponding string representation
 */
char* log_to_str(log_level_t);

/**
 * @brief Get the log level key
 *
 * @param level the log level
 * @return string representation of the log level key
 *
 * Converts the requested log level into its corresponding key representation used in
 * the log output
 */
char* log_to_key(log_level_t);

/**
 * @brief Get the log level character
 *
 * @param level the log level
 * @return character representation of the log level
 *
 * Converts the requested log level into its corresponding character representation
 */
char log_to_char(log_level_t);

/**
 * @brief Get the text colour
 *
 * @param level the log level
 * @return escape code for the text colour
 *
 * Get the text colour escape code corresponding to the log level provided
 */
char* log_to_colour_text(log_level_t);

/**
 * @brief Get the background colour
 *
 * @param level the log level
 * @return escape code for the background colour
 *
 * Get the background colour escape code corresponding to the log level provided
 */
char* log_to_colour_bg(log_level_t);

#ifdef __cplusplus
}
#endif


#endif
