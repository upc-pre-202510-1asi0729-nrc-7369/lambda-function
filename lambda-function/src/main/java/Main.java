import upc.edu.ExampleInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args){


        //Ejemplo para computeIfAbsent

        Map<String, String> myExampleMap = new HashMap<>();

        myExampleMap.put("platano", "10");
        myExampleMap.put("manzana", "30");

        String value1 = myExampleMap.computeIfAbsent("naranja", (f) -> "50");
        System.out.println("Comportamiento cuando no existe el key: " + value1);
        System.out.println("Mapa: " + myExampleMap);

        String value2 = myExampleMap.computeIfAbsent("platano", (f) ->"No hago nada");
        System.out.println("Comportamiento cuando existe el key: " + value2);
        System.out.println("Mapa: " + myExampleMap);


        //Ejemplo de  FunctionalInterface

        ExampleInterface suma = (a, b) -> a + b; // Usando una expresión lambda
        int resultado = suma.calculate(5, 3); // resultado es 8
        System.out.println("El resultado es: " + resultado);


        //Ejemplo reaplaceAll

        Map<String, Integer> salaries = new HashMap<>();
        salaries.put("John", 40000);
        salaries.put("Freddy", 30000);
        salaries.put("Samuel", 50000);
        System.out.println(salaries);


        salaries.replaceAll((name, oldValue) -> name.equals("Freddy") ? oldValue : oldValue + 10000);

        System.out.println(salaries);


        //Ejemplo AnyMacth, AllMacth y NoneMatch

        List<String> listExample = new ArrayList<>();
        listExample.add("wilder");
        listExample.add("julio");

        boolean isValid = listExample.stream().anyMatch(element -> element.contains("wilder")); // true
        System.out.println(isValid);

        boolean isValidOne = listExample.stream().allMatch(element -> element.contains("wilder")); //false
        System.out.println(isValidOne);

        boolean isValidTwo = listExample.stream().noneMatch(element -> element.contains("wilder")); // false
        System.out.println(isValidTwo);

    }
}
