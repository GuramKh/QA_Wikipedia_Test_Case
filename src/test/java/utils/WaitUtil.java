package utils;

import aquality.selenium.core.logging.Logger;
import lombok.experimental.UtilityClass;
import org.awaitility.Awaitility;
import org.awaitility.core.ConditionTimeoutException;

import java.io.File;
import java.util.concurrent.TimeUnit;

@UtilityClass
public class WaitUtil {
    public final int DEFAULT_TIMEOUT_SECONDS = 30;
    public final int DEFAULT_POLL_INTERVAL_SECONDS = 1;

    public boolean waitForFileToBeDownloaded(File file) {
        try {
            Awaitility.await()
                    .atMost(DEFAULT_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                    .pollInterval(DEFAULT_POLL_INTERVAL_SECONDS, TimeUnit.SECONDS)
                    .until(file::exists);
            return true;
        } catch (ConditionTimeoutException e) {
            Logger.getInstance().error("File was not downloaded within the timeout period: " + file.getAbsolutePath());
            return false;
        }
    }

    public void deleteFileIfExists(String downloadDir, String fileName) {
        if (downloadDir == null || fileName == null) {
            Logger.getInstance().info("Download directory or filename is null, skipping file deletion");
            return;
        }

        File file = new File(downloadDir + File.separator + fileName);
        if (file.exists()) {
            if (file.delete()) {
                Logger.getInstance().info("File deleted successfully: " + file.getAbsolutePath());
            } else {
                Logger.getInstance().warn("Failed to delete file: " + file.getAbsolutePath());
            }
        } else {
            Logger.getInstance().info("File does not exist, no need to delete: " + file.getAbsolutePath());
        }
    }
}
