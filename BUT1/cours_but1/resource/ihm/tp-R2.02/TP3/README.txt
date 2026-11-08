compilation (sous linux): 
javac --module-path $PATH_TO_FX --add-modules javafx.controls -d ../class ../src/*/*.java ../src/view/App.java


éxécution (sous linux):
java --module-path $PATH_TO_FX --add-modules javafx.controls -cp ../class view.App