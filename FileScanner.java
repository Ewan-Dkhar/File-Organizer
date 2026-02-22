import java.io.File;

public class FileScanner {
    private File dir;
    private FileOrganizer forg = new FileOrganizer();

    public FileScanner(String dir){
        this.dir = new File(dir);
    }

    public void scanDirectory(){
        File[] files = this.dir.listFiles();
        if (files != null) {
            for (File f : files) {
                forg.mapToDirectory(f);
            }
            System.out.println("Files have been organized successfully.");
        }
    }
}