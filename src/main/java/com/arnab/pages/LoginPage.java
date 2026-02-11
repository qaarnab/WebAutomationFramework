package com.arnab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    //Locators
    private final By initiateSignIn=By.id("initiateSignInButton");
    private final By userNameField = By.id("username");
    private final By continueButton = By.id("continueButton");
    private final By passwordField = By.id("password");
    private final By signinButton = By.id("signinButton");

    //Indivisual actions
    public void initiateSignIn() {
        click(initiateSignIn);
    }
    public void typeUserName(String userName){
        type(userNameField,userName);
    }
    public void clickContinue(){
        click(continueButton);
    }
    public void typePassword(String password){
        type(passwordField,password);
    }
    public void clickSignInButton(){
        click(signinButton);
    }

    //Signin Method
    public void signin(String username, String password){
        initiateSignIn();
        typeUserName(username);
        clickContinue();
        typePassword(password);
        clickSignInButton();

    }


}
