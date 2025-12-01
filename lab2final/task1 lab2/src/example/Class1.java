package example;
/**
 * Клас 1
 */
public class Class1 implements I_A {
    // Атрибути
    private String field;

    // Конструктор
    public Class1(String field) {
        this.field = field;
    }

    // Реалізація I_A
    @Override
    public void methodA() {
        System.out.println("Class1: methodA() (від I_A)");
    }

    // Власний метод
    public String method(int type) { // + method(type): type
        System.out.println("Class1: method() з параметром " + type);
        return "Result from Class1";
    }
}