package org.example;

/**
 * Hello world!
 *
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class App
{
    private static class UserData {
        private final String name;
        private final String lastName;
        private final String group;

        // Конструктор
        public UserData(String name, String lastName, String group) {
            this.name = name;
            this.lastName = lastName;
            this.group = group;
        }
    }

    public static void main( String[] args )
    {

        UserData student = new UserData("Voloshyn", "Roman", "IO-44");

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String jsonOutput = gson.toJson(student);

        System.out.println(jsonOutput);
    }
}
