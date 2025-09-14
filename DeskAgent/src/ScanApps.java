import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class ScanApps {

    public static String getApps()
    {
        ArrayList<String> apps = new ArrayList<>();

        try {

            String command = "powershell.exe -command \"Get-Process | Where-Object { $_.MainWindowTitle } | Select-Object -ExpandProperty ProcessName\"";
            Process process = Runtime.getRuntime().exec(command);

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) { //adds apps to list thru powershell
                line = line.trim();
                if (!line.isEmpty() && !apps.contains(line)) {
                    apps.add(line);
                }
            }
            reader.close();
        } catch (Exception e) {

            return "ERROR: " + OInteract.getName() + " could not detect open windows";

        }
        return String.join(", ", apps);
    }
}
