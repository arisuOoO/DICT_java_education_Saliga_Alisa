package CurrencyExchange;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import org.json.JSONObject;

public class CurrencyExchange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Map<String, JSONObject> cache = new HashMap<>();
        String baseCurrency = null;

        System.out.print("Enter your base currency: ");
        baseCurrency = scanner.nextLine().trim().toLowerCase();

        while (true) {
            System.out.print("Enter the target currency (or empty to exit): ");
            String targetCurrency = scanner.nextLine().trim().toLowerCase();
            if (targetCurrency.isEmpty()) break;

            System.out.print("Enter the amount: ");
            double amount = Double.parseDouble(scanner.nextLine().trim());

            System.out.println("Checking the cache...");
            JSONObject data;
            if (cache.containsKey(baseCurrency)) {
                System.out.println("It is in the cache!");
                data = cache.get(baseCurrency);
            } else {
                System.out.println("Sorry, but it is not in the cache!");
                try {
                    String url = "http://www.floatrates.com/daily/" + baseCurrency + ".json";
                    HttpClient client = HttpClient.newHttpClient();
                    HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
                    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                    data = new JSONObject(response.body());
                    cache.put(baseCurrency, data);
                } catch (Exception e) {
                    System.out.println("Error fetching currency data: " + e.getMessage());
                    continue;
                }
            }

            if (targetCurrency.equals(baseCurrency)) {
                System.out.println("You received " + String.format("%.2f", amount) + " " + targetCurrency.toUpperCase() + ".");
            } else if (data.has(targetCurrency)) {
                double rate = data.getJSONObject(targetCurrency).getDouble("rate");
                double converted = amount * rate;
                System.out.println("You received " + String.format("%.2f", converted) + " " + targetCurrency.toUpperCase() + ".");
            } else {
                System.out.println("Currency not found!");
            }
        }

        scanner.close();
        System.out.println("Exiting program...");
    }
}
