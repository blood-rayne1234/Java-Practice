package practice;

public class Employee {
   String name;
   int age;
   String Dept;

    public Employee(String Ename){
        this.name = Ename;
    }

    public Employee(int Eage){
        this.age = Eage;
    }

    public Employee(String Ename,String EDept, int Eage){
        this.name = Ename;
        this.Dept = EDept;
        this.age = Eage;
    }

    void display(){
        System.out.println("Name: "+name);
        if(age!=0){
            System.out.println("Age:"+age);
        }
        if(Dept!=null){
            System.out.println("Dept"+Dept);

        }

    }


    public static void main(String[] args) {
       Employee emp = new Employee("akanksha","commerce",87);
        emp.display();

        Employee emp1 = new Employee("akanksha");
        emp1.display();
    }
}
