import java.util.*;

public class StudentGradeCalculator{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Name: ");
        String name = sc.nextLine();
        System.out.println("Name: " + name);
        System.out.println("Enter Mark 1: ");
        int m1 = sc.nextInt();
        System.out.println("Enter Mark 2: ");
        int m2 = sc.nextInt();
        System.out.println("Enter Mark 3: ");
        int m3 = sc.nextInt();
        System.out.println("Enter Mark 4: ");
        int m4 = sc.nextInt();
        System.out.println("Enter Mark 5: ");
        int m5 = sc.nextInt();
        double Total = m1+m2+m3+m4+m5;
        System.out.println("Total: " + Total);
        double Average = Total/5;
        System.out.println("Average: " + Average);
        if(Average>=90){
            System.out.println("Grade : " + "O");
        }else if(Average >= 80 && Average < 90){
             System.out.println("Grade : " + "A");
        }else if(Average >= 70 && Average < 80){
             System.out.println("Grade : " + "B");
        }else if(Average >= 60 && Average < 70){
             System.out.println("Grade : " + "C");
        }else if(Average >= 50 && Average < 60){
             System.out.println("Grade : " + "D");
        }else {
             System.out.println("Grade : " + "F");
        }
        if(m1<50 || m2<50 || m3<50 || m4<50 || m5<50){
           System.out.println("Result : FAIL"); 
        }else{
              System.out.println("Result : PASS"); 
        }
    }
}
