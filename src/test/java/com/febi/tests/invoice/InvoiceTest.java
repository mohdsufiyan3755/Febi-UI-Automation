package com.febi.tests.invoice;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.febi.base.BaseTest;
import com.febi.pages.InvoicePage;
import com.febi.utils.CommonUtils;
import com.febi.utils.ConfigReader;
import com.febi.utils.ExcelDataProvider;

public class InvoiceTest extends BaseTest {
    private InvoicePage invoicePage;

    @BeforeMethod
    public void loginAndNavigate() {
        loginPage.loginToApplication(ConfigReader.get("username"), ConfigReader.get("password"));
        invoicePage = new InvoicePage(driver);
    }

    @Test(dataProvider = "invoiceData", dataProviderClass = ExcelDataProvider.class)
    public void createInvoiceTest(String invoiceNo, String amount, String vendor, String expected) {
        logger.info("Creating invoice: {}", invoiceNo);
        invoicePage.createInvoice(invoiceNo + CommonUtils.randomString("_AUTO_"));
        System.out.println("Invoice creation executed");
    }
}
