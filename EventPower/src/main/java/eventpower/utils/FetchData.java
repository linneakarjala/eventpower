package eventpower.utils;

import java.io.IOException;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.EntityUtils;

/** 
 * Utility class is useful for HTTP requests, but consider refactoring for better testability and maintainability.
 * In a backend (Spring Boot) context, refactor this as a @Service or @Component and inject dependencies (e.g., RestTemplate or WebClient).
 * Avoid direct use in UI code. Instead, expose backend endpoints and let frontend call them.
 * Add error handling, logging, and possibly retry logic for robustness.
 * Make method signatures more generic (e.g., support POST, headers, etc.) if needed for future API integrations.
 * For unit testing, consider using interfaces and dependency injection.
 * Remove hardcoded User-Agent if possible, or make it configurable.
**/

public class FetchData {

    public FetchData() {

    }

    public String fetch(String url) {

        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);

            // add User-Agent like a browser and accept JSON. Openchargemap requires this.
            // gives otherwise {"status":"error","description":"API requests by robots are temporarily disabled."}
            request.addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) EventPower/1.0");
            request.addHeader("Accept", "application/json");

            // Execute request and return response body
            return httpclient.execute(request, response -> {
                String body = EntityUtils.toString(response.getEntity());

                /*
                int statusCode = response.getCode();
                System.out.println("HTTP Status: " + statusCode);

                if (statusCode != 200) {
                    System.out.println("Warning: Non-OK response body:\n" + body);
                }
                */
                return body;
            });

        } catch (IOException error) {
            System.out.println("Error: " + error.getMessage());
            return "";
        }
    }
}
