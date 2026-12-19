class Student {
    private int age;

    public Student() {
        System.out.println("你好");
    }

    public Student(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

class User {
    private String username;
    private String password;
    private String email;
    private String gender;
    private int age;

    public User() {
    }

    public User(String username, String password, String email, String gender, int age) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.gender = gender;
        this.age = age;
    }

    public void setUsername() {
    }

    public String getUsername() {
        return username;
    }

    public void setPassword() {
    }

    public String getPassword() {
        return password;
    }

    public void setEmail() {
    }

    public String getEmail() {
        return email;
    }

    public void setGender() {
    }

    public String getGender() {
        return gender;
    }

    public void setAge() {
    }

    public int getAge() {
        return age;
    }
}

public class W4Day6 {
    public static void main(String[] args) {


        Student s1 = new Student();
        Student s2 = new Student(18);
        System.out.println(s2.getAge());
    }
}
