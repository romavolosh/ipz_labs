package example;
/**
 * Основний клас для демонстрації роботи класів і інтерфейсів.
 *
 *
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Створення об'єктів ---");

        Class1 obj1 = new Class1("C1_Field");
        Class2 obj2 = new Class2(42, obj1);
        Class3 obj3 = new Class3(true, obj2);

        System.out.println("\n--- Виклики методів ---");

        // Class1
        obj1.methodA();
        obj1.method(10);

        System.out.println("--- Class2 (I_B extends I_A) ---");


        obj2.methodB(); // Викликає метод з obj1
        obj2.methodA(); // Успадкований від I_A
        obj2.method("hello");

        System.out.println("--- Class3 (I_C extends I_A) ---");

        // Class3
        obj3.methodC();
        obj3.methodA(); // Успадкований від I_A
        obj3.method(12345L); // Викликає метод з obj2

        System.out.println("\n--- Демонстрація поліморфізму через I_A ---");

        // Оскільки Class2 і Class3 реалізують інтерфейси, які успадковують I_A
        I_A ref1 = obj1;
        I_A ref2 = obj2;
        I_A ref3 = obj3;

        ref1.methodA(); // Class1: methodA()
        ref2.methodA(); // Class2: methodA()
        ref3.methodA(); // Class3: methodA()
    }
}