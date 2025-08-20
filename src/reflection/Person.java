package reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Person {

    private String name;
    public int age;

    public Person() {
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    private void printName() {
        System.out.println("Name: " + name);
    }

}

class Reflection {
    public static void main(String[] args) throws Exception {
        Class<Person> personClass = Person.class;

        System.out.println("Class: " + personClass.getSimpleName());

        for (Field fields : personClass.getDeclaredFields()) {
            System.out.println("\nFields Type:" + fields.getType().getTypeName() + ", Fields Name:" + fields.getName());
        }

       for(Method methods : personClass.getDeclaredMethods()){
           System.out.println("\nMethod Name:" + methods.getName() + ", Method Type:" + methods.getReturnType().getTypeName());
       }

       Person person = new Person("Nezrin", 18);

        Method declaredMethod = Person.class.getDeclaredMethod("printName");
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(person);

        Constructor<Person> declaredConstructor = Person.class.getDeclaredConstructor(String.class, int.class);
        Person person1 = declaredConstructor.newInstance("Salam", 10);
        declaredMethod.invoke(person1);

    }
}
