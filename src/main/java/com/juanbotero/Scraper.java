package com.juanbotero;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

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

        WebDriverManager.chromedriver().setup();
        

        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--disable-notifications");
       
        options.addArguments("--disable--blink-features=AutomationControlled"); 

        WebDriver driver = new ChromeDriver(options);

        String url  = "http://boca.poligran.edu.co/index.php";
        String user = "score";

        try {
            driver.get(url);

            try {
                WebDriverWait alertWait = new WebDriverWait(driver, Duration.ofSeconds(5));
                alertWait.until(ExpectedConditions.alertIsPresent());
                driver.switchTo().alert().accept();
                System.out.println("Alerta de sesión expirada cerrada.");
            } catch (Exception e) {
                System.out.println("No apareció alerta de sesión.");
            }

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

            List<WebElement> finalPlace = new ArrayList<>();
            List<WebElement> finalTeam = new ArrayList<>();
            List<WebElement> finalExercises = new ArrayList<>();

            for (int i = 0; i < place.size(); i++) {
                if (team.get(i).getText().contains("Cali")) {   //Tunja
                    finalPlace.add(place.get(i));
                    finalTeam.add(team.get(i));
                    finalExercises.add(exercises.get(i));
                }
            }

            for (int i = 0; i < finalPlace.size(); i++) {
                System.out.println("Puesto: " + finalPlace.get(i).getText());
                System.out.println("Equipo: " + finalTeam.get(i).getText());
                System.out.println("Ejercicios resueltos: " + finalExercises.get(i).getText());
                System.out.println("-------------");
            }


        } catch (Exception e) {
            e.printStackTrace();   
        } finally {
            driver.quit();
        }
    }
}
