package model.entity;

import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class StudentList {

    private ListProperty<Student> students = new SimpleListProperty<>(FXCollections.observableArrayList());

    public ObservableList<Student> getStudents() {
        return students.get();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void removeStudent(Student s) {
        students.remove(s);
    }

    public void clearList() {
        students.clear();
    }

}