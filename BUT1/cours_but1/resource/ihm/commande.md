**Compiler**:
javac --module-path $PATH_TO_FX --add-modules javafx.controls -d ../class ../src/CharacterSheet.java   

javac --module-path $PATH_TO_FX --add-modules javafx.controls -d ../class ../src/*/*.java ../src/view/App.java

javac --module-path $PATH_TO_FX --add-modules javafx.controls,javafx.fxml -d class -sourcepath src `find . -name '*.java'`

**Exetuer:**
java --module-path $PATH_TO_FX --add-modules javafx.controls CharacterSheet

java --module-path $PATH_TO_FX --add-modules javafx.controls -cp ../class models.App

java --module-path $PATH_TO_FX --add-modules javafx.controls,javafx.fxml -cp ../class view.EtudApp

**Javadoc** : 
javadoc -private -author -d ../doc/ \
--module-path $PATH_TO_FX \
--add-modules javafx.controls \
../src/CharacterSheet.java



**Au cas ou plus rien ne marche :** 
// pour avoir le class path qui marche
source ~/.zshrc     

javac --module-path $PATH_TO_FX --add-modules javafx.controls -cp . HelloFX.java  
java --module-path $PATH_TO_FX --add-modules javafx.controls -cp . HelloFX   l