import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

public class ClientInteract {

    public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
        OInteract fella = new OInteract();
        Scanner user = new Scanner(System.in);

        System.out.println("Chat with the fella (type 'exit' to quit):");

        while (true) {
            System.out.print("You: ");
            String s = user.nextLine();

            if (s.equalsIgnoreCase("exit")) break;

            if(s == "") //change this to work on an inactivity timer
            {
                s = "the user [the person you are speaking with] has the following apps open >> " + ScanApps.getApps() + "Based on that as well as your personality, make an inferred comment about the user or what the user is doing. Only mention 1-2 of the more prominent apps (like browsers or games/major software), and ignore system applications";

            }

            if (s.contains("AdminAccess.AlterPersonality"))
            {
                System.out.print("Enter new personality, please start with the phrase: you are a...");
                String p = user.nextLine();
                fella.changePersonality(p);

            }
            else if(s.contains("AdminAccess.AlterName")) {
                System.out.print("Enter new name");
                String n = user.nextLine();
                fella.changeName(n);
            }
            else
            {
                fella.promptf(s);
            }

        }

        user.close();
    }


}
