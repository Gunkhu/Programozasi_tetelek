import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Solution {
    static List<Integer> nums = List.of(35,27,42,33,85);
    static List<Employee> empList = Arrays.asList(
        new Employee(1,"Petke Péter","Szeged",398),
        new Employee(2,"Lóti Imre","Pécs",392),
        new Employee(3,"Tem Irén","Szeged",399)
    );

    public static void task01(){
        System.out.println("Kiválasztás tétel:");
        int ker = 42;
        int i = 0;
        while(nums.get(i) != ker){
            i++;
        }
        System.out.println("Index: " + i);
    }

    public static void getTemIndex(){
        String ker = "Tem Irén";
        int i = 0;
        while(!empList.get(i).getName().equals(ker)){
            i++;
        }
        System.out.println("Tem Irén indexe: " + i);
    }

        public static void task02(){
        System.out.println("Kiválasztás tétel:");
        int ker = 142;
        int n = nums.size();
        int i = 0;
        while(i < n && nums.get(i) != ker){
            i++;
        }
        if(i<n){
            System.out.println("Megvan, index: " + i);
        }else{
            System.out.println("Nincs meg");
        }
        
    }

    public static void searchTem(){
        String ker = "Tem Irén";
        int n = empList.size();
        int i = 0;
        while(i<n && !empList.get(i).getName().equals(ker)){
            i++;
        }
        if(i<n){
            System.out.println("Megvan, index: " + i);
        }else{
            System.out.println("Nincs meg");
        }
    }

    public static void task03(){
        System.out.println("Másolás tétel:");
       
        List<Integer> noveltSzamok = new ArrayList<>();
        
        nums.forEach(e-> {
            int newValue = e + 5;
            noveltSzamok.add(newValue);
        });
        noveltSzamok.forEach(System.out::println);
    }
    public static void increaseSalary(){
        System.out.println("Fizetés növelés...");
        List<Employee> noveltFizetessel = new ArrayList<>();
        empList.forEach(e->{
            var emp = new Employee(
                e.getId(),
                e.getName(),
                e.getCity(),
                (int)(e.getSalary() * 1.1)
            );
            noveltFizetessel.add(emp);
        });
        noveltFizetessel.forEach(System.out::println);
    }

    public static void task04(){
        System.out.println("Kiválogatás tétel ...");
        List<Integer> valogatott = new ArrayList<>();
        for (Integer i : nums) {
            if(i > 40){
                valogatott.add(i);
            }
        }
        valogatott.forEach(System.out::println);
    }
    public static void getSzeged(){
        List<Employee> szegedList = new ArrayList<>();
        for (Employee emp : empList) {
            if(emp.getCity().equals("Szeged")){
                szegedList.add(emp);
            }
        }
        szegedList.forEach(System.out::println);
    }

    public static void task05(){
        System.out.println("Szétválogatás tétel");
        List<Integer> lessNums = new ArrayList<>();
        List<Integer> biggerNums = new ArrayList<>();
        for (Integer num : nums) {
            if(num <= 40){
                lessNums.add(num);
            }else{
                biggerNums.add(num);
            }
        }
        System.out.println("Kissebb elemek:");
        lessNums.forEach(System.out::println);
        System.out.println("Nagyobb elemek:");
        biggerNums.forEach(System.out::println);
    }
    public static void szetvalogatas(){
    List<Employee> szegedList = new ArrayList<>();
    List<Employee> egyebList = new ArrayList<>();
        for (Employee emp : empList) {
            if(emp.getCity().equals("Szeged")){
                szegedList.add(emp);
            }else{
                egyebList.add(emp);
            }
        }
        System.out.println("Szegediek:");
        szegedList.forEach(System.out::println);
        System.out.println("Nem szegediek:");
        egyebList.forEach(System.out::println);


    }

    public static void task06(){
        System.out.println("Metszet tétel:");
        List<Integer> a = List.of(3,8,2,4,6);
        List<Integer> b = List.of(3,6,5,9,1);
        List<Integer> c = new ArrayList<>();
        int n = a.size();
        int m = b.size();
        for(int i = 0; i < n ;i++){
            int j = 0;
            while(j<m && b.get(j) != a.get(i)){
                j++;
            }
            if(j<m){
                c.add(a.get(i));
            }
            }
            
            a.forEach(e -> System.out.print(e + " "));
            System.out.println();
            b.forEach(e -> System.out.print(e + " "));
            System.out.println();
            c.forEach(e -> System.out.print(e + " "));
        }
        public static void szegediDolgozok(){

            List<Employee> a = Arrays.asList(
        new Employee(1,"Petke Péter","Szeged",398),
        new Employee(2,"Lóti Imre","Pécs",392),
        new Employee(3,"Lak Ferenc","Szeged",399)
        );

            List<Employee> b = Arrays.asList(
        new Employee(1,"Tron Béla","Szeged",392),
        new Employee(2,"Lak Ferenc","Pécs",391),
        new Employee(3,"Is Elemér","Szeged",393)
        );
        
        List<Employee> c = new ArrayList<>();
        int n = a.size();
        int m = b.size();
        

        for(int i = 0;i<n ;i++){
            int j = 0;
            while(j<m && !b.get(j).getName().equals(a.get(i).getName())){
                j++;
            }if(j<m){
                c.add(a.get(i));
            }
        }
        c.forEach(System.out::println);
    
    
    }
        

}

