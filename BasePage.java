package com.sd.testing.automationcore.pagemodels.web.page;

import com.sd.testing.automationcore.Constants;
import com.sd.testing.automationcore.selenium.ParentDriver;
import com.sd.testing.automationcore.selenium.browser.page.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * All Global Objects and Actions in the Web Application is maintained here.
 */
public class BasePage extends Page {

    public BasePage(ParentDriver driver) {
        super(driver);
    }

    public String getURL() {
            return System.getProperty("test.url");
    }
}
