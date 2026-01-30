package dev.mishraj.collection;

import lombok.*;

import java.util.HashMap;
import java.util.Objects;

@Getter
@Setter

@AllArgsConstructor
@ToString
class Student {
    private final int id;
    private final String name;

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || !getClass().equals(o.getClass())) return false;
        Student s = (Student) o;
        return Objects.equals(this.name, s.name) && this.id == s.id;

    }
    @Override
    public int hashCode(){
        return Objects.hash(id, name);
    }


}
public class PracticeHashMap {

    public static void main(String[] args) {
        HashMap<Student, String> map = new HashMap<>(6);
        map.put(null, "with null key");
        map.put(null, "modified Null Key");

        map.put(new Student(1, "abhiram"), "Student Abhiram");
        map.put(new Student(2, "Pratima"), "Student Pratima");
        map.put(new Student(3, "Abhiram"), "Student Abhiram");

        System.out.println(map);
        map.entrySet().forEach(System.out::println);
    }
}
