import java.io.*;

public class Task8 {

    public static void main(String[] args) throws Exception {
        Student student = new Student("Лапушкин Илья Андреевич", 21, "РИМ-150950", 4.5);
        File file = new File("lr7/student.ser");

        // Сериализация
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(student);
            System.out.println("Объект сериализован в файл: " + file.getName());
            System.out.println("Исходный объект: " + student);
        }

        // Десериализация
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Student restored = (Student) ois.readObject();
            System.out.println("\nОбъект восстановлен из файла:");
            System.out.println("Имя: " + restored.getName());
            System.out.println("Возраст: " + restored.getAge());
            System.out.println("Группа: " + restored.getGroup());
        }

        file.delete();
    }
}

class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;
    private String group;
    private double gpa;

    public Student(String name, int age, String group, double gpa) {
        this.name = name;
        this.age = age;
        this.group = group;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGroup() { return group; }

    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", group='" + group + "}";
    }
}
