package eventpower;

import eventpower.utils.FetchData;

public class Main {
    static void main() {
        String url = "https://jsonplaceholder.typicode.com/todos/3";
        FetchData golden = new FetchData();
        String body = golden.fetch(url);

        System.out.println(body);
    }
}
