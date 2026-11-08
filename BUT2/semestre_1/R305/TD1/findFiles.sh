#!/bin/bash

findFiles(){
#Q2.1

ls -1 $1 | while :
do
	read line
	if [ -z "${line}" ]
	then
		break
	fi
	if [ -d "$1/${line}" ]
	then 
		findFiles "$1/${line}" $2
		#Q2.2
		elif [ $2 -lt "$(stat -c%s "$1/${line}")" ]
		then
			echo "$(stat -c%s "$1/${line}") : $1/${line}"
		else
			echo "${line} trop petit : $(stat -c%s "$1/${line}")"
	fi
done 
}

findFiles $1 $2

#Q13
# sur un grand système de fichier on peux faire ralentire la machinne a cause de la récursiviter 
# jusq'au potentiel crash si la machine est peux puissante ou même si le système de fichier est vraiment énorme
# je peux justifier par le fait que actuellement sur ma machines actuel qui est peux puissante si je lance ce code dans un un système de fichier 
# d'une application snap par exemple ma machinne connais déja un petit ralentissement alors que l'application na pas un si grand système de fichier que ça 