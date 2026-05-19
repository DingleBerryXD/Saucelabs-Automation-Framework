package com.saucedemo.enums;
public enum SortOrder {
    NAME_A_TO_Z("az","Name (A to Z)"),
    NAME_Z_TO_A("za","Name (Z to A)"),
    PRICE_LOW_TO_HIGH("lohi","Price (low to high)"),
    PRICE_HIGH_TO_LOW("hilo","Price (high to low)");
    private final String value; private final String displayText;
    SortOrder(String v,String d){value=v;displayText=d;}
    public String getValue(){return value;}
    public String getDisplayText(){return displayText;}
}
