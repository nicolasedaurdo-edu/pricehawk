package ehb.be.pricehawk.service;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.springframework.stereotype.Service;

@Service
public class PriceScraper {

public double fetchPrice(String url, String selector){
        try (Playwright playwright = Playwright.create();
             Browser browser = playwright.chromium().launch()) {
            Page page = browser.newPage();
            page.navigate(url);
            String text = page.locator(selector).first().innerText();
            return parsePrice(text);
        }
    }
    double parsePrice(String text) {
        String cleaned = text.replaceAll("[^0-9,.]", "");
        if (cleaned.contains(",")) {
            cleaned = cleaned.replace(".", "").replace(",", ".");
        }
        return Double.parseDouble(cleaned);
    }
}

