package example;
/**
 * Клас 3
 */
public class Class3 implements I_C {
    // Атрибути
    private boolean field;
    private Class2 class2Component; // Агрегація (Class2 -<> Class3)

    // Конструктор
    public Class3(boolean field, Class2 class2Component) {
        this.field = field;
        this.class2Component = class2Component;
    }

    // Реалізація I_A (успадковано через I_C)
    @Override
    public void methodA() {
        System.out.println("Class3: methodA() (від I_A)");
    }

    // Реалізація I_C
    @Override
    public void methodC() {
        System.out.println("Class3: methodC() (від I_C)");
    }

    // Власний метод
    public void method(long type) { // + method(type): type
        System.out.println("Class3: method() з параметром " + type);
        // Використання агрегованого об'єкта
        this.class2Component.methodB();
    }
}