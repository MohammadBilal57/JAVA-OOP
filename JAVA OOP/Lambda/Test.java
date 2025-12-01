package Lambda;

public class Test {
    public static void main(String[] args) {
        Student student = (String name) -> {
            return name + " is a student of Computer Science";
        };
        System.out.println(student.getinfo("Haseeb"));
    }
}