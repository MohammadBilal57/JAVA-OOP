// class Student {
//     // private variables (hidden from outside)
//     private String name;
//     private int age;

//     // Getter method
//     public String getName() {
//         return name;
//     }

//     // Setter method
//     public void setName(String name) {
//         this.name = name;
//     }

//     // Getter method
//     public int getAge() {
//         return age;
//     }

//     // Setter method
//     public void setAge(int age) {
//         if (age > 0) { // Example validation
//             this.age = age;
//         }
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         Student s = new Student();

//         // Using setters to set values
//         s.setName("Bilal");
//         s.setAge(20);

//         // Using getters to access values
//         System.out.println(s.getName());
//         System.out.println(s.getAge());
//     }
// }

class Student {
    private String name;
    private int age;

    public String getname() {
        return name;
    }

    public void setname(String name) {
        this.name = name;
    }

    public int getage() {
        return age;
    }

    public void setage(int age) {
        this.age = age;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();

        s.setname("Hasan");
        s.setage(20);

        System.out.println(s.getname());
        System.out.println(s.getage());
    }
}