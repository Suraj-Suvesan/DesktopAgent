import java.io.*;
import java.nio.file.*;
import java.util.*;
public class MemoryManager
{
    private final static String conversationFilePath = "Conversation.txt";

    public static String loadConversation()
    {
        try {
            return Files.readString(Path.of(conversationFilePath));
        } catch(IOException e){
            return "";
        }

    }

    public static void updateConversation(String user, String assistant)
    {
        try{
            List<String> lines = new ArrayList<>();

            if(Files.exists(Path.of(conversationFilePath)))
            {
                lines.addAll(Files.readAllLines(Path.of(conversationFilePath)));


            }

            lines.add("\n[User]: " + user);
            lines.add("\n[Assistant]: " + assistant);

            if(lines.size()> 20)
            {
                lines = lines.subList(lines.size() - 20, lines.size());

            }

            Files.write(Path.of(conversationFilePath), lines);
        }catch (IOException e)
        {
            System.out.println("ERROR: failed to update chat history");

        }

    }
}