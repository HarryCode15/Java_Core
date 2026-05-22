
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

class CreateZipExample {

    public static void main(String[] args) {
        String zipFileName = "output.zip";

        String[] filesToZip = {
            "data.txt",
            "sample.txt"
        };

        try {
            FileOutputStream fos = new FileOutputStream(zipFileName);
            ZipOutputStream zos = new ZipOutputStream(fos);

            for (String file : filesToZip) {
                FileInputStream fis = new FileInputStream(file);

                ZipEntry zipEntry = new ZipEntry(file);
                zos.putNextEntry(zipEntry);

                byte[] buffer = new byte[1024];
                int length;

                while ((length = fis.read(buffer)) > 0) {
                    zos.write(buffer, 0, length);
                }
                zos.closeEntry();
                fis.close();
            }

            zos.close();
            fos.close();

            System.out.println("Zip file created successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
