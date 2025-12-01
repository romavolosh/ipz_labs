package example;
/**
 * Клас 2
 */
public class Class2 implements I_B {
    // Атрибути
    private int field;
    private Class1 class1Reference; // Асоціація з Class1

    // Конструктор
    public Class2(int field, Class1 class1Reference) {
        this.field = field;
        this.class1Reference = class1Reference;
    }

    // Реалізація I_A (успадковано через I_B)
    @Override
    public void methodA() {
        System.out.println("Class2: methodA() (від I_A)");
    }

    // Реалізація I_B
    @Override
    public void methodB() {
        System.out.println("Class2: methodB() (від I_B)");
        // Використання асоційованого об'єкта
        this.class1Reference.method(99);
    }

    // Власний метод
    public double method(String type) { // + method(type): type
        System.out.println("Class2: method() з параметром " + type);
        return 2.5;
    }
}