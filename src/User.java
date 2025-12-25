public class User {

    private String name;
    private int age;

   // поля не долны быть "public"
    public User(String name, int age) {
        this.name = name;
        this.age=age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("\"Name\" немлжет быть пустым!");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Нужно указать возраст от 0 до 150!");
        }
        this.age = age;
    }
}