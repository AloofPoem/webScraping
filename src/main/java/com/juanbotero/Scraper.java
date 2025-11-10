package com.juanbotero;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scraper {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        WebDriverManager.chromedriver().setup();
        

        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--disable-notifications");
       
        options.addArguments("--disable--blink-features=AutomationControlled"); 
        //options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKyt/537.36 (KHTML, like Gecko) Chrome/142.0.7444.135 Safari/537.36");

        WebDriver driver = new ChromeDriver(options);

        try {
            String user = "score";
            String url  = sc.nextLine();
            driver.get(url);

            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));

            wait.until(ExpectedConditions.presenceOfElementLocated(By.name("name")));
            
            WebElement inputUser = wait.until(ExpectedConditions.elementToBeClickable(By.name("name")));
            
            inputUser.clear();
            inputUser.sendKeys(user);
            
            WebElement login = driver.findElement(By.cssSelector("input[type='submit'][value='Login']"));
            login.click();
            
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("myscoretable")));
            

            List<WebElement> place = driver.findElements(By.cssSelector("table tbody tr.sitegroup1 td:nth-child(1)"));
            List<WebElement> team = driver.findElements(By.cssSelector("table tbody tr.sitegroup1 td:nth-child(3)"));
            List<WebElement> exercises = driver.findElements(By.cssSelector("table tbody tr.sitegroup1 td:last-child"));

            System.out.println(place.size());

            for (int i = 0; i < place.size(); i++) {
                System.out.println("Puesto: " + place.get(i).getText());
                System.out.println("Equipo: " + team.get(i).getText());
                System.out.println("Ejercicios resueltos: " + exercises.get(i).getText());
                System.out.println("-------------");
            }


        } catch (Exception e) {
            e.printStackTrace();   
        } finally {
            driver.quit();
            sc.close();
        }
    }
}
