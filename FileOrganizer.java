import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileOrganizer {

    public String getExtention(File file){
        String filename = file.toString();
        int i = filename.lastIndexOf('.');
        if(i > 0 && i < filename.length() - 1){
            return filename.substring(i+1);
        }else{
            return "";
        }
    }

    public void mapToDirectory(File file){
        String ext = getExtention(file);
        if(ext == "") return;
        int i = file.toString().lastIndexOf('/');
        Path directoryPath = Paths.get(file.toString().substring(0, i+1) + ext);
        Path target = Paths.get(directoryPath.toString() + '/' + file.toString().substring(i+1));
        Path source = Paths.get(file.toString());
        try {
            if(Files.notExists(directoryPath)){
                Files.createDirectories(directoryPath);
                System.out.println("Directory created successfully at: " + directoryPath.toAbsolutePath());
            }
            Files.move(source, target);
        } catch (IOException e) {
            System.err.println("Failed to move file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}