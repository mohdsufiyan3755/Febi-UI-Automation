package com.febi.utils;

import org.testng.annotations.DataProvider;

public class ExcelDataProvider {
    @DataProvider(name = "loginData")
    public static Object[][] loginData() {
        return ExcelUtils.getSheetData("LoginData");
    }

    @DataProvider(name = "existingUser")
    public static Object[][] existingUser() {
        return ExcelUtils.getSheetData("ExistingUser");
    }

    @DataProvider(name = "vendorData")
    public static Object[][] vendorData() {
        return ExcelUtils.getSheetData("VendorData");
    }

    @DataProvider(name = "invoiceData")
    public static Object[][] invoiceData() {
        return ExcelUtils.getSheetData("InvoiceData");
    }
}
