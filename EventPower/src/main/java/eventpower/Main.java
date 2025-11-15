package eventpower;

import java.util.List;

public class Main {
    static void main() {
        String url = "https://jsonplaceholder.typicode.com/todos/3";
        FetchData golden = new FetchData();
        String body = golden.fetch(url);

        System.out.println(body);



        
        // test HandleChargerData class
        String TestUrl =
            "https://api.openchargemap.io/v3/poi/?output=json" +
            "&countrycode=FI" +
            "&maxresults=10" +
            "&key=6bf31539-f478-4182-b976-03382a9815e7" +
            "&latitude=61.45051910705272" +
            "&longitude=23.855616098520407" +
            "&distanceunit=km" +
            "&distance=10" +
            "&levelid=" +
            "&compact=false";
        String TestBody = golden.fetch(TestUrl);
        HandleChargerData handler = new HandleChargerData();
        List<Charger> chargers = handler.parseChargerData(TestBody);
        handler.saveChargers(chargers);

    }
}
