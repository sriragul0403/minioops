import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class DownloadKaggleDataset {

    // Kaggle API endpoint
    private static final String KAGGLE_URL =
        "https://www.kaggle.com/api/v1/datasets/download/vitthalmadane/energy-consumption-time-series-dataset";

    // Replace with your Kaggle credentials
    private static final String USERNAME = "sriragulk";
    private static final String KEY = "dcd6fb2f60adee385f32d324731b6878";

    public static void main(String[] args) {
        String zipName = "energy_dataset.zip";
        try {
            System.out.println("🔄 Downloading dataset from Kaggle...");

            URL url = new URL(KAGGLE_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            String auth = USERNAME + ":" + KEY;
            String encoded = Base64.getEncoder().encodeToString(auth.getBytes());
            conn.setRequestProperty("Authorization", "Basic " + encoded);

            if (conn.getResponseCode() != 200) {
                System.out.println("❌ HTTP " + conn.getResponseCode() + " — check username/API key!");
                return;
            }

            try (InputStream in = conn.getInputStream()) {
                Files.copy(in, new File(zipName).toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            System.out.println("✅ Download complete → " + new File(zipName).getAbsolutePath());

            // Automatically unzip
            unzip(zipName, ".");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void unzip(String zipFile, String destDir) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                File newFile = new File(destDir, entry.getName());
                if (entry.isDirectory()) {
                    newFile.mkdirs();
                } else {
                    new File(newFile.getParent()).mkdirs();
                    try (FileOutputStream fos = new FileOutputStream(newFile)) {
                        byte[] buffer = new byte[1024];
                        int len;
                        while ((len = zis.read(buffer)) > 0) {
                            fos.write(buffer, 0, len);
                        }
                    }
                }
                zis.closeEntry();
            }
        }
        System.out.println("📂 Extracted dataset to: " + new File(destDir).getAbsolutePath());
    }
}
