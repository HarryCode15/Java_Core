
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;



class ReadZipExample{
    public static void main(String[] args) {
        String zipFile = "output.zip";

        try {
            FileInputStream fis = new FileInputStream(zipFile);
            ZipInputStream zis = new ZipInputStream(fis);

            ZipEntry entry;

            while((entry = zis.getNextEntry()) !=null){
                System.out.println("File : "+entry.getName());
                BufferedReader br = new BufferedReader(new InputStreamReader(zis));

                String line;
                while((line = br.readLine()) != null){
                    System.out.println(line);
                }
                zis.closeEntry();
                System.out.println("-----------------------------------");
            }
            zis.close();
            System.out.println("-----------------------------------");
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}