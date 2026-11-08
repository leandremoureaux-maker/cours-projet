#!/bin/bash
# -----------------------------------------------------------
# Script to update forked repo to newest updates
#
# Author: Edward Staddon
# Version: 1.0
# Data: 20/05/2026
# -----------------------------------------------------------

# -----------------------------------------------------------
# Parameters
# -----------------------------------------------------------

UPSTREAM="https://forgens.univ-ubs.fr/gitlab/sae-but1/s2.03-projet-esp.git"

# -----------------------------------------------------------
# Main function
# -----------------------------------------------------------

echo "> Adding remote upstream ..."
git remote add upstream $UPSTREAM 2>1 1>/dev/null

echo "> Fetching source repo updates ..."
git fetch upstream 1> /dev/null

echo "> Checkout out main branch ..."
git checkout main 2>1 1> /dev/null

echo "> Merging new updates"
git merge upstream/main 1> /dev/null

if [ $? == 1 ]; then
	printf "> \033[01;31mERROR\033[00m: Conflict detected, please resolve merge\n"
	echo "> You can use the mergetool 'meld' to help"
else
	printf "> \033[01;32mSUCCESS\033[00m: Merge completed\n"
	git push 2>1 1>/dev/null
fi
