package com.virgingamesautomation.steps;

import com.virgingamesautomation.propertyreader.PropertyReader;
import com.virgingamesautomation.utility.Utility;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends Utility {
    @Before
    public void setUP(){
        selectBrowser(PropertyReader.getInstance().getProperty("browser"));
        acceptCookiesIfPresent();
    }
    @After
    public void tearDown(Scenario scenario){
        if(scenario.isFailed()){
           final byte[] screenShot= getScreenShot();
           scenario.attach(screenShot,"image/png",scenario.getName());
        }
//        closeBrowser();
    }
}
