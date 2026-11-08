/**
 * @file notebook.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Notebook application, allowing to open and write to a text file
 * @version 0.1
 * @date 2026-10-09
 * 
 * @copyright Copyright (c) 2026, IUT Vannes, Université Bretagne Sud, France.
 * 
 */

// -----------------------------------------
// System includes
// -----------------------------------------
#include <errno.h>
#include <signal.h>
#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

// -----------------------------------------
// Macro definitions
// -----------------------------------------

#define STR_LEN				100

// -----------------------------------------
// Variable definitions
// -----------------------------------------

static bool running = true;

// -----------------------------------------
// Function definitions
// -----------------------------------------

void signal_handler(int sig);
FILE* open_file(const char* filename, const bool bin);
void close_file(FILE* file);
void read_file(FILE* file);
void write_file(FILE* file);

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
		fprintf(stderr, "\nSaving file...\n");
		fprintf(stderr, "Press ENTER to close the notebook");
		running = false;
	}
	else {
		fprintf(stderr, "Unexpected signal received, ignoring\n");
	}
}

/**
 * @brief Open a file in either binary or text mode
 * 
 * @param	filename	File to open 
 * @param	bin			Binary flag, if true open in binary mode, text otherwise 
 * @return				Pointer to the FILE element
 */
FILE* open_file(const char* filename, const bool bin)
{
	if (filename == NULL)
		return NULL;

	if (bin)
		return fopen(filename, "ab+");
	else
	 	return fopen(filename, "a+");
}

/**
 * @brief Close a file
 * 
 * @param	file		Pointer to the FILE element to close
 */
void close_file(FILE* file)
{
	if (file == NULL)
		return;

	fclose(file);
}

/**
 * @brief Read the contents of a file until EOF terminator, or shutdown requested
 * 
 * @param	file		Pointer to the FILE element to read from
 */
void read_file(FILE* file)
{
	if (!running || file == NULL)
		return;

	char str[STR_LEN];

	while(running && fgets(str, STR_LEN, file))
		fprintf(stdout, "%s", str);
}

/**
 * @brief Write contents from the stdin to the file until either an input error
 * occures, or a shutdown is requested
 * 
 * @param	file		Pointer to the FILE element to write to
 */
void write_file(FILE* file)
{
	if (!running || file == NULL)
		return;

	char str[STR_LEN];
	int nb_chars = 0;

	while (fgets(str, STR_LEN, stdin) && running)
	{
		fputs(str, file);
		fflush(file);
	}
}

/**
 * @brief Main entry function
 * 
 * @param	argc	Number of command line arguments 
 * @param	argv	List of command line arguments
 * @return			Program exit code
 */
int main(int argc, const char* argv[])
{
	// Check arg length
	if (argc != 3)
	{
		fprintf(stderr, "Invalid number of arguments %d, expected 2\n", argc - 1);
		return EXIT_FAILURE;
	}

	bool bin = false;
	
	// Get type
	if (strcmp(argv[1], "bin") == 0)
		bin = true;
	else if (strcmp(argv[1], "text") != 0)
	{
		fprintf(stderr, "Unknown type option '%s' (expected 'bin' or 'text')\n", argv[1]);
		return EXIT_FAILURE;
	}

	// Set signal handler
	signal(SIGINT, signal_handler);

	const char* filename = argv[2];

	fprintf(stderr, "Opening file '%s'...\n", filename);

	// Open file
	FILE* file;
	if ((file = open_file(filename, bin)) == NULL)
	{
		fprintf(stderr, "Error opening file '%s': %s\n", filename, strerror(errno));
		return EXIT_FAILURE;
	}

	// Read the current file contents
	read_file(file);

	// Write new lines to file
	write_file(file);

	// Close file
	close_file(file);

	return EXIT_SUCCESS;
}