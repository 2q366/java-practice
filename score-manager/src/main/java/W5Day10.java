public class W5Day10 {
    public static void main(String[] args) {
        //构造方法：String() String(byte[] bytes) String(char[] value)
        //成员方法：charAt(int index) codePointAt(int index)
        String s1 = "abc";
        System.out.println(s1);
        String s2 = new String("abc");
        System.out.println(s2);
        char[] chs = {'a', 'b', 'c'};
        String s3 = new String(chs);
        System.out.println(s3);
        //直接赋值 s1 和 new String 创建的 s2，直接赋值的s1在专门的串池中，串池在堆空间中，但所有直接赋值的字符串都在串池空间，new出来的是在堆空间里的单独空间
        //1.用 API 文档查一个类，先看在哪个包和适用版本，构造方法在字段摘要下面
        //2.String s = "abc"; 和 String s2 = new String("abc"); 的内容一样，它们指向的都是堆内存(老师上课说JDK7后串池属于堆)，但是对应的堆内存里的不同空间
        //3.new String(char[] chs) 这个构造方法先在堆内存中开辟一个空间，然后把chs里的内容变成字符串再放到新开辟的空间中。
    }
}
