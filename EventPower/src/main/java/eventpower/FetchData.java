package eventpower;

import java.io.IOException;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.EntityUtils;

public class FetchData {

    public FetchData() {

    }

    public String fetch(String url) {

        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);

            // Lisää selaimen kaltainen User-Agent ja hyväksy JSON. Opencahermap vaatii tämän.
            // palauttaa muuten {"status":"error","description":"API requests by robots are temporarily disabled."}
            request.addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) EventPower/1.0");
            request.addHeader("Accept", "application/json");

            // Suorita pyyntö ja palauta vastauksen body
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
