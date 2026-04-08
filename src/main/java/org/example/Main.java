import java.awt.Desktop;
import java.net.URI;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter search word:");
        String word = input.nextLine();

        try {
            Desktop.getDesktop().browse(new URI("https://www.google.com/search?q=" + word));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}