  import java.util.Scanner;
public class voting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int age = Integer.parseInt(sc.nextLine().trim());
      if (age>=18){
        System.out.println(name+"can vote");
      }
        else {
            System.out.println(name + " is "  + age  + ", which is less than 18");
        }

        // Check and print
    }
}


