package com.arnab.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class icaPage extends BasePage {
    //locators
    private final By letsGo = By.xpath("//span[text()=\" Okay, let's go \"]");
    private final By newChat = By.xpath("//div[@class='cds--tile side-panel__prompt-history']/div/span[2]");
    private final By openChat = By.xpath("//a[text()='Open Chat']");
    private final By closePopup = By.xpath("//button[@aria-label='Close']");
    private final By closeGotIt = By.xpath("//button[@data-testid='select-chat-type-popover-button']");
    private final By plusIcon = By.xpath("//button[@data-testid='select-chat-type-button']");
    private final By insertAssistant = By.xpath("//div[text()='Insert Assistant & Agent']");
    private final By searchBox = By.xpath("//input[@id='Describe the assistant or agent you are looking for..._id']");
    private final By plusButton = By.xpath("(//button[@data-testid='ica-insert-assistant-agent-tile'])[1]");
    private final By chatTextArea = By.xpath("//textarea[@id='chat-input__text-area']");
    private final By sendButton = By.xpath("//button[@data-testid='send-prompt-container-send-button']");

    //induvisual action
    public void clickLetsGoButton(){
        click(letsGo);
    }
   public void clickNewChatButton() throws InterruptedException {
      click(newChat);
       Thread.sleep(20000);
       System.out.println("-------------FailingPrevious------------------clickNewChatButton() --------------------------------------");
    }
    public void clickOpenChatButton(){
        click(openChat);
        System.out.println("-------------------------------clickOpenChatButton() --------------------------------------");

    }
    public void clickClosePopupButton(){
        click(closePopup);
    }
    public void clickCloseGotItButton(){
        click(closeGotIt);
    }
    public void clickPlusIconButton()  {

        click(plusIcon);
    }
    public void clickInsertAssistantButton(){
        click(insertAssistant);
    }
    public void clickAndSetSearchBox() throws InterruptedException {
        click(searchBox); // assuming click(By) resolves the element internally

        typeInField(searchBox, "PMI - Developer buddy");
    }
    public void clickPlusButton() throws InterruptedException {
        Thread.sleep(10000);
        click(plusButton);
        Thread.sleep(10000);
        System.out.println("-------------------------------clickPlusButton() --------------------------------------");
    }
    public void clickChatTextArea(String prompt) throws InterruptedException {
        //click(chatTextArea);
        typeInChatBox(chatTextArea,prompt );
        System.out.println("-------------------------------clickChatTextArea() --------------------------------------");

    }
    public void clickSendButton(){
        clickWhenClickable(sendButton);
        System.out.println("-------------------------------clickSendButton() --------------------------------------");
    }

    //ICA LOGIN
    public void initiateSignIn() throws InterruptedException {
        Thread.sleep(60000);

    }
    public void waitAsAsked(int val) throws InterruptedException {
        Thread.sleep(val*1000);
    }

    // ICA SEARCH
    public void accessICA() throws InterruptedException {
        clickLetsGoButton();
        clickOpenChatButton();
        clickClosePopupButton();
        clickCloseGotItButton();

        clickNewChatButton();
        clickPlusIconButton();
        clickInsertAssistantButton();
        clickAndSetSearchBox();
        // Initial wait for UI stabilization (adjust as needed)
        waitAsAsked(10);
        // EXACT path for your test resource
        clickPlusButton();

        List<String> prompts = loadPromptsCsv("testdata/prompt.csv");
        if (prompts.isEmpty()) {
            throw new IllegalStateException("No prompts loaded from ptestdata/prompt.csv");
        }
        System.out.printf("Loaded %d prompts. Starting to send...%n", prompts.size());
        int index = 0;
        //int index = ThreadLocalRandom.current().nextInt(1, 8000); // 1..8000 inclusive
        for (String prompt : prompts) {
            index++;
            // Pick a random row (0..size-1) and use it for this iteration
            int rand0 = ThreadLocalRandom.current().nextInt(prompts.size());
            prompt = prompts.get(rand0); // reassign prompt from a random row
            // (Optional) show the chosen row number as 1-based

            System.out.printf("Sending prompt %d/%d%n", index, prompts.size());
            // Your existing actions
            clickChatTextArea(prompt);
            clickSendButton();
            // Optional: small wait between sends to avoid rate limiting
            waitAsAsked(10);
        }
        // Optional: final wait to allow last response to complete
        waitAsAsked(30);
    }
    // CSV loader: first column per row is the prompt; skips blanks and comments
    private List<String> loadPromptsCsv(String resourceName) {
        List<String> prompts = new ArrayList<>();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new IllegalStateException("Resource not found on classpath: " + resourceName);
            }
            try (CSVReader reader = new CSVReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                reader.forEach(row -> {
                    if (row.length > 0) {
                        String prompt = row[0].trim();
                        if (!prompt.isEmpty() && !prompt.startsWith("#")) {
                            prompts.add(prompt);
                        }
                    }
                });
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read prompts from " + resourceName, e);
        }
        return prompts;
    }


}
