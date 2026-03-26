import java.util.scanner;
public class readingvalues{
    public static void main(string args[]){
        string name;
        int age;
        double salary;
        char sex;
        scanner inp=new scanner(system.in);
        system.out.println("Enter your name");
        name=inp.nextLine();
        system.out.println("Enter your Age");
        age=inp.nextInt();
        system.out.println("Enter your Salary");
        Salary=inp.nextDouble();
        system.out.println(
            "Enter M for Male and F for Female");
            sex=inp.next().charAt(0);

            system.out.println("The Employee Details are");
            system.out.println("------------------------");
            system.out.println("The Employee Name:" + name);
            system.out.println("The Employee Age:" + age);
            system.out.println("The Employee salary:"+ salary);
            system.out.println("The Employee sex:"+ sex);
        )


    }
}