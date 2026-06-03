package com.febi.tests.vendor;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.febi.base.BaseTest;
import com.febi.pages.VendorPage;
import com.febi.utils.CommonUtils;
import com.febi.utils.ConfigReader;
import com.febi.utils.ExcelDataProvider;

public class VendorTest extends BaseTest {
    private VendorPage vendorPage;

    @BeforeMethod
    public void loginAndNavigate() {
        loginPage.loginToApplication(ConfigReader.get("username"), ConfigReader.get("password"));
        vendorPage = new VendorPage(driver);
    }

    @Test(dataProvider = "vendorData", dataProviderClass = ExcelDataProvider.class)
    public void createVendorTest(String vendorName, String type, String gst, String expected) {
        logger.info("Creating vendor: {}", vendorName);
        vendorPage.createVendor(vendorName + CommonUtils.randomString("_AUTO_"));
        System.out.println("Vendor creation executed");
    }
}
