import java.lang.StringBuilder;
import java.lang.*;
class Animal {
    int i = 10;
    public void animal() {
        System.out.println("Animal Constructor" +i);
    }
}

class Dog extends Animal {
    int i = 20;
    public void dog() {
        super.animal();  // ✅ Calls Animal() constructor
        System.out.println("Dog Constructor" +i);
    }
}


public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.dog();
        String s = "Nithin";
        StringBuilder sb = new StringBuilder(s);
        StringBuilder sb1 = sb.reverse();
        System.out.println(sb);
        System.out.println(sb1);
        System.out.println(sb1.equals(sb));
    }


}