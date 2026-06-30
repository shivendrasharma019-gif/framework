package com.framework.keywords;

/**
 * KEYWORD-DRIVEN LAYER
 * Represents ONE row/step from keywords.json — e.g. "type username = Admin".
 * Plain data holder (POJO), filled automatically by Jackson when keywords.json is read.
 */
public class TestStep {

    private int stepNo;
    private String keyword;       // e.g. "type", "click", "verify_text"
    private String locatorType;   // e.g. "id", "name", "xpath"
    private String locatorValue;  // e.g. "username"
    private String value;         // e.g. "Admin" (text to type, or expected value)

    public int getStepNo() { return stepNo; }
    public void setStepNo(int stepNo) { this.stepNo = stepNo; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public String getLocatorType() { return locatorType; }
    public void setLocatorType(String locatorType) { this.locatorType = locatorType; }

    public String getLocatorValue() { return locatorValue; }
    public void setLocatorValue(String locatorValue) { this.locatorValue = locatorValue; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}
