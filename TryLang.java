import java.util.Scanner;
public class TryLang {
    static Scanner scan = new Scanner(System.in);
    public static void main(String [] args){
        String name;

        System.out.println("Enter your name: ");
        name = scan.nextLine();

        switch (name){
            case "Gio":
            System.out.println("Gwapo");
            break;
            case "Eduardo":
            System.out.println("Cute");
            break;
            case "Gerald":
            System.out.println("Baho Tae");
            default :
            System.out.println("Invalid name");
            break;
        }

    }
}
