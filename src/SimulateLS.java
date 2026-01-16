import java.io.File;
import java.util.Scanner;

public class SimulateLS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the full path to the directory:");
        String path = scanner.nextLine();

        File directory = new File(path);

        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("The specified path does not exist or is not a directory.");
            return;
        }

        File[] files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                String type = file.isDirectory() ? "<DIR>" : "<FILE>";

                String permissions = "";
                permissions += file.canRead() ? "r" : "-";
                permissions += file.canWrite() ? "w" : "-";
                permissions += file.isHidden() ? "h" : "-";

                System.out.printf("%s %s %s%n", file.getAbsolutePath(), type, permissions);
            }
        }
        scanner.close();
    }
}