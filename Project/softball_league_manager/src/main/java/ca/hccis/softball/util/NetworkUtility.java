package ca.hccis.softball.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class NetworkUtility {
    private static final Logger logger = LoggerFactory.getLogger(NetworkUtility.class);

    /**
     * Base code from: https://medium.com/swlh/getting-json-data-from-a-restful-api-using-java-b327aafb3751
     * @param urlString api url
     * @return query result
     */
    public static String connectToApi(String urlString) {
        try {
            logger.info("Attempting to connect to: ***{}***", urlString);

            URL url = new URL(urlString);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            // Get the response code
            int response = conn.getResponseCode();

            if (response != 200) {
                throw new RuntimeException("HttpResponseCode: " + response);
            } else {
                StringBuilder inline = new StringBuilder();
                Scanner scanner = new Scanner(url.openStream());

                // Write all the JSON data into a string using a scanner
                while (scanner.hasNext()) {
                    inline.append(scanner.nextLine());
                }

                // Close the scanner
                scanner.close();

                return inline.toString();
            }
        } catch (Exception e) {
            logger.error("Exception connecting to url: {}", e.getMessage());
            return null;
        }
    }
}
