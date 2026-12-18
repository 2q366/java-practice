class GirlFriend2{
    private int age;
    public void setAge(int a){
        if (a >= 18 && a < 50){
            age = a;
        }else {
            System.out.println("年龄不合法");
        }
    }
    public int getAge(){
        return age;
    }
    private String name;
    public void setName(String a){
        name = a;
    }
    public String getName(){
        return name;
    }
    private String gender;
    public void setGender(String a){
        gender = a;
    }
    public String getGender(){
        return gender;
    }
}
public class W4Day5 {
    public static void main(String[] args) {
        GirlFriend2 g1 = new GirlFriend2();
        g1.setAge(18);
        g1.setName("源源");
        g1.setGender("萌妹子");
        System.out.println(g1.getName());
        System.out.println(g1.getGender());
        System.out.println(g1.getAge());
    }
}
