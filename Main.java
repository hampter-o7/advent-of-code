
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Expected: Main [sourceFile] [workspaceFolder]");
            System.exit(1);
        }

        try {
            Path sourceFile = Paths.get(args[0]).toAbsolutePath().normalize();
            Path workspace = Paths.get(args[1]).toAbsolutePath().normalize();
            String fileName = sourceFile.getFileName().toString();
            if (fileName.equals("FolderAndFileGenerator.java")) {
                System.out.println("Running FolderAndFileGenerator...");
                FolderAndFileGenerator.main(new String[0]);
                return;
            }

            String relativePath = workspace.relativize(sourceFile).toString();
            String className = relativePath
                    .replaceFirst("\\.java$", "")
                    .replace('/', '.')
                    .replace('\\', '.');
            System.out.println("Running: " + className);
            Class<?> partClass = Class.forName(className);
            partClass.getDeclaredConstructor().newInstance();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}