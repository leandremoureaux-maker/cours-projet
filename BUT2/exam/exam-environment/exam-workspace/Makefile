#-------------------------------------------------------------------------------
# Makefile R3.05 - Examen
#
# @author Edward Staddon <edward.staddon@univ-ubs.fr>
#-------------------------------------------------------------------------------

#-------------------------------------------------------------------------------
# Colour code definition
#-------------------------------------------------------------------------------
# These colour codes are ANSI compatible.
# If ANSI is not available, then no colours will be shown

# Colours
COLOUR_RED :=
COLOUR_GREEN :=
COLOUR_YELLOW :=
COLOUR_BLUE :=
COLOUR_PURPLE :=
COLOUR_RESET :=
COLOUR_ESCAPE_CODE :=#\033, not always visible in editor

# If colours have been authorised, set the codes
ifneq ($(NOCOLOUR),1)
    IS_TERMINAL = $(if $(MAKE_TERMOUT), $(MAKE_TERMERR),)
    ifneq ($(IS_TERMINAL),)
        COLOUR_RED := $(COLOUR_ESCAPE_CODE)[01;31m
        COLOUR_GREEN := $(COLOUR_ESCAPE_CODE)[01;32m
        COLOUR_YELLOW := $(COLOUR_ESCAPE_CODE)[01;33m
        COLOUR_BLUE := $(COLOUR_ESCAPE_CODE)[01;34m
        COLOUR_PURPLE := $(COLOUR_ESCAPE_CODE)[01;35m
        COLOUR_RESET := $(COLOUR_ESCAPE_CODE)[0m
    endif
endif

COLOUR_CC := $(COLOUR_GREEN)
COLOUR_LD := $(COLOUR_BLUE)
COLOUR_RM := $(COLOUR_RED)
COLOUR_CP := $(COLOUR_YELLOW)
COLOUR_MKDIR := $(COLOUR_PURPLE)

#-------------------------------------------------------------------------------
# Verbose setup
#-------------------------------------------------------------------------------

# Verbose settings
# Use V=1 with make command to output commands directly
ifeq (${V},1)
    TRACE_CC =
    TRACE_LD =
    TRACE_MKDIR =
    TRACE_RM =\#
    TRACE_CP =
    TRACE_ECHO = \#
    Q ?=
else
    # Trace output of different operations
    TRACE_CC = $(call print_trace_type,$(COLOUR_CC),"CC",$(COLOUR_RESET)) ; $(call print_trace_info,$<)
    TRACE_LD = $(call print_trace_type,$(COLOUR_LD),"LD",$(COLOUR_RESET)) ; $(call print_trace_info,$@)
    TRACE_MKDIR = $(call print_trace_type,$(COLOUR_MKDIR),"MKDIR",$(COLOUR_RESET)) ; $(call print_trace_info,$@)
    TRACE_RM = $(call print_trace_type,$(COLOUR_RM),"RM",$(COLOUR_RESET)) ; $(ECHO)
    TRACE_CP = $(call print_trace_type,$(COLOUR_CP),"CP",$(COLOUR_RESET)) ;  $(call print_trace_info,$< ─→ $@)
    TRACE_ECHO = $(PRINTF) "   " ; $(ECHO)
    Q ?= @
endif

# Char to separate spaces from wrapped text in bash array
TEXT_WRAP_CHAR = "|"

# Function to wrap a path
# Replaces spaces with $(TEXT_WRAP_CHAR) so as not to break paths or returned
# array. Splits path on '/' if possible
# 1 --> path to wrap
# 2 --> number of chars on which to wrap
define wrap_path # NO ADDED SPACES BEFORE CONTENTS, BREAKS MAKE
(`$(ECHO) "$(1)" | sed 's, ,$(TEXT_WRAP_CHAR),g' | sed 's,\/, ,g' | fold -w $(2) -s | sed 's, ,\/,g'`)
endef

# Function to "un wrap" a formated path
# Removes added $(TEXT_WRAP_CHAR) from path and replaces with spaces
# 1 --> path to unwrap
define unwrap_path # NO ADDED SPACES BEFORE CONTENTS, BREAKS MAKE
`$(ECHO) "$(1)" | sed 's,$(TEXT_WRAP_CHAR), ,g'`
endef

# Spacing inset at the start of each trace
TRACE_INSET = 3
# Maximum line width for the trace before text wrapping must occur on the output
# info provided (path)
TRACE_MAX_WIDTH = $(shell tput cols)
# Width for left hand align for each trace type (i.e. CC, MKDIR, RM, etc.)
TRACE_TYPE_WIDTH = 8

# Utility function to print the type of the trace, (i.e. CC, MKDIR, RM, etc.)
# with an inset of $(TRACE_INSET) from the left most curser point. This can be
# the left hand side of the screen, or a previously printed trace tag
# 1 --> The colour code
# 2 --> The type
# 3 --> The colour reset code
define print_trace_type
	$(PRINTF) " %.0s" `seq 1 $(TRACE_INSET)` ; \
	$(PRINTF) "%s%-*s%s " "$(1)" $(TRACE_TYPE_WIDTH) "$(2)" "$(3)"
endef

# Utility function to print the information of the trace, (i.e. path). The
# information is suceptable to wrapping if the provided string overflows the
# $(TRACE_MAX_WIDTH) value. This function uses the `tag_len` variable created in
# the `print_trace_tag` function to determine the inset for subsequent lines of
# wrapped string
# 1 --> the information
define print_trace_info
	info_inset=$$((tag_len + $(TRACE_INSET) + $(TRACE_TYPE_WIDTH) + 1)) ; \
	info_len=$$(($(TRACE_MAX_WIDTH) - info_inset)) ; \
	info=$(call wrap_path,$(1),$${info_len}) ; \
	for i in $${!info[@]} ; do \
		info_line=$(call unwrap_path,$${info[$${i}]}) ; \
		if [ $${i} -gt 0 ] ; then \
			$(PRINTF) " %.0s" `seq 1 $${info_inset}` ; \
		fi ; \
		$(PRINTF) "%-*s\n" $${info_len} "$${info_line}" ;\
	done
endef

#-------------------------------------------------------------------------------
# Custom makefile output wrappers
#-------------------------------------------------------------------------------

# Coloured error messages
define print_error
	$(info $(COLOUR_RED)ERROR: $1$(COLOUR_RESET))
	$(error )
endef

#-------------------------------------------------------------------------------
# Build Config
#-------------------------------------------------------------------------------

ifeq ($(OS),Windows_NT)

    $(call print_error,This build system is not compatible with Windows systems. Please use a Linux device, or WSL.)

else
    SHELL=/bin/bash
    UNAME_S := $(shell uname -s)
    ifeq ($(UNAME_S),Linux)
        MKDIR ?= mkdir
        MKDIR_FLAGS ?= -p
        RM ?= rm
        RM_FLAGS ?= -rf
        CP ?= cp
        CP_FLAGS ?= -f
        ECHO ?= echo
        PRINTF ?= printf --
        CAT ?= cat
        VALGRIND ?= valgrind
        VALGRIND_FLAGS ?= --leak-check=full --show-leak-kinds=all --track-origins=yes
		GDB ?= gdb
		GDB_FLAGS ?=
        EXIT_OK = exit 0
        EXIT_ERR = exit 1
    else

        $(call print_error,This build system is not compatible with non Linux Unix systems. Please use a Linux device, or WSL.)

    endif
endif

BUILD_DIR = ./build
VALGRIND_OUTPUT := valgrind.txt

#-------------------------------------------------------------------------------
# Compiler Options
#-------------------------------------------------------------------------------

CC := gcc
LD := $(CC)
CFLAGS := \
	-Wall -Wextra \
    -Wno-missing-field-initializers \
    -Wno-unused-parameter \
    -Wmissing-declarations \
    -Wmissing-noreturn -Wpointer-arith -Wsizeof-pointer-div\
    -Wcast-align -Wformat -Wformat-security -Wformat-y2k \
    -Winit-self -Wmissing-include-dirs -Wundef \
    -Wredundant-decls -Wshadow \
    -g -gdwarf-2
LDFLAGS := -lpthread -lrt -lm

#-------------------------------------------------------------------------------
# Source files
#-------------------------------------------------------------------------------

EXE_FILE := serverLog
INCLUDE_FILES := -I.
SOURCE_FILES := $(wildcard ./*.c)
OBJECT_FILES := $(subst ./,$(BUILD_DIR)/,$(SOURCE_FILES:%.c=%.o))
ARGS ?= 8080

.PHONY: td clean valgrind gdb

#-------------------------------------------------------------------------------
# Source Code Compilation
#-------------------------------------------------------------------------------

all : ${EXE_FILE}

# Create the build tree
$(BUILD_DIR):
	$(Q)$(TRACE_MKDIR)
	$(Q)$(MKDIR) $(MKDIR_FLAGS) $@

# Compile source code
$(BUILD_DIR)/%.o: ./%.c | $(BUILD_DIR)
	$(Q)$(TRACE_CC)
	$(Q)$(CC) $(CFLAGS) $(INCLUDE_FILES) -c $< -o $@

clean :
	$(Q)$(TRACE_RM) $(BUILD_DIR)
	$(Q)$(RM) $(RM_FLAGS) $(BUILD_DIR)

# Builds the exe file in EXE folter WITH copy to main work directory
$(EXE_FILE) : $(BUILD_DIR)/$(EXE_FILE) Makefile
	$(Q)$(TRACE_CP)
	$(Q)$(CP) $(CP_FLAGS) $< $@

$(BUILD_DIR)/$(EXE_FILE) : $(OBJECT_FILES)
	$(Q)$(TRACE_LD)
	$(Q)$(LD) $(OBJECT_FILES) $(LDFLAGS) -o $@

#-------------------------------------------------------------------------------
# Build system options
#-------------------------------------------------------------------------------

valgrind: ${EXE_FILE}
ifdef VALGRIND
ifeq (,$(shell which $(VALGRIND)))
	$(Q)$(ECHO) "Command '$(VALGRIND)' not installed on your platform"
else
	$(Q)$(TRACE_RM) $(VALGRIND_OUTPUT)
	$(Q)$(RM) $(RM_FLAGS) $(VALGRIND_OUTPUT)
	$(Q)$(TRACE_ECHO) $(VALGRIND) ─→ $(EXE_FILE)
	$(Q)$(VALGRIND) $(VALGRIND_FLAGS) ./$(EXE_FILE) ${EXE_FILE} 2>&1 | tee -a $(VALGRIND_OUTPUT)
endif
endif

gdb: ${EXE_FILE}
ifdef GDB
ifeq (,$(shell which $(GDB)))
	$(Q)$(ECHO) "Command '$(GDB)' not installed on your platform"
else
	$(Q)$(TRACE_ECHO) $(GDB) ─→ $(EXE_FILE)
	$(Q)$(GDB) $(GDB_FLAGS) ./$(EXE_FILE)
endif
endif
