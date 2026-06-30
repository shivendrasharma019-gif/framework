package com.framework.dataproviders;

import com.framework.utils.JsonDataReader;
import org.testng.annotations.DataProvider;

/**
 * DATA-DRIVEN LAYER
 * Holds all @DataProvider methods. Tests reference these by name.
 */
public class TestDataProviders {

    @DataProvider(name = "loginData", parallel = true)
    public Object[][] loginData() {
        return JsonDataReader.toDataProvider("loginData.json");
    }
}
