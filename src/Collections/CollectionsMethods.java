package Collections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionsMethods {

}

class BinarySearch {
    public static void main(String[] args) {
            ArrayList<Integer> arr = new ArrayList<>();
            arr.add(-3);
            arr.add(8);
            arr.add(12);
            arr.add(-8);
            arr.add(0);
            arr.add(5);
            arr.add(10);
            arr.add(1);
            arr.add(150);
            arr.add(-30);
            arr.add(19);
          System.out.println(arr);
          Collections.sort(arr);
          System.out.println(arr);
          Collections.reverse(arr);
          System.out.println(arr);
          Collections.shuffle(arr);//перемешивает массив
          System.out.println(arr);
////        int a = -8;
////        System.out.println(Collections.binarySearch(arr, a));
////        int b = -9;
////        System.out.println(Collections.binarySearch(arr, b));
//
////        ArrayList<String> arr = new ArrayList<>();
////        arr.add("Awd");
////        arr.add("Bwd");
////        arr.add("Cwd");
////        arr.add("Dwd");
////        arr.add("Ewd");
////        arr.add("Vwd");
////
////        System.out.println(Collections.binarySearch(arr, "Cwd"));
//
//
////
////        Employee emp1 = new Employee(100, 12345, "Zaur");
////        Employee emp2 = new Employee(15, 6542, "Ivan");
////        Employee emp3 = new Employee(123, 852, "Petr");
////        Employee emp4 = new Employee(15, 5678, "Mariya");
////        Employee emp5 = new Employee(182, 125, "Kolya");
////        Employee emp6 = new Employee(15, 9874, "Sasha");
////        Employee emp7 = new Employee(250, 1579, "Elena");
////
////        List<Employee> employeeList = new ArrayList<>();
////        employeeList.add(emp1);
////        employeeList.add(emp2);
////        employeeList.add(emp3);
////        employeeList.add(emp4);
////        employeeList.add(emp5);
////        employeeList.add(emp6);
////        employeeList.add(emp7);
////        System.out.println(employeeList);
//
//        /*
//        Задача: с помощью binarySearch найти индекс emp4
//         */
////        Collections.sort(employeeList);
////        System.out.println(employeeList);
////        System.out.println(Collections.binarySearch(employeeList, new Employee(100, 12345, "Zaur")));

        int[] array = {-3, 19, 12, 43, 1, 2, 9, -5, 8};
        Arrays.sort(array);
        for(int i: array) {
            System.out.print(i + " ");
        }
        System.out.println("");

        int index = Arrays.binarySearch(array, 12);
        System.out.println(index);


    }
}

class Employee implements Comparable<Employee>{
    int id;
    String name;
    int sallary;

    public Employee(int id, int sallary, String name) {
        this.id = id;
        this.sallary = sallary;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", sallary=" + sallary +
                '}';
    }

    public int compareTo(Employee emp1) {
        if(this.id - emp1.id == 0) {
            return this.name.compareTo(emp1.name);
        }
        return  this.id - emp1.id;
    }

}