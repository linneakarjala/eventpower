package eventpower.utils;

import java.io.IOException;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.EntityUtils;

public class FetchData {

    public FetchData() {

    }

    public String fetch(String url){

        // create http client
        try(CloseableHttpClient httpclient = HttpClients.createDefault()) {
            // execute GET method with http client
            return httpclient.execute(
                    new HttpGet(url),
                    response -> {
                        // extract response body
                        String body = EntityUtils.toString(response.getEntity());
                        return body;
                    });
        }
        catch(IOException error) {
            System.out.println("Error: " + error.getMessage());
            return "";
        }
    }
}
