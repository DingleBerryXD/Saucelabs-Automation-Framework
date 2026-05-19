package com.saucedemo.enums;
public enum UserType {
    STANDARD_USER("standard_user"),
    LOCKED_OUT_USER("locked_out_user"),
    PROBLEM_USER("problem_user"),
    PERFORMANCE_GLITCH_USER("performance_glitch_user"),
    ERROR_USER("error_user"),
    VISUAL_USER("visual_user");
    private final String username;
    UserType(String u){username=u;}
    public String getUsername(){return username;}
    public static UserType fromString(String text){
        for(UserType u:values()) if(u.username.equalsIgnoreCase(text)||u.name().equalsIgnoreCase(text)) return u;
        throw new IllegalArgumentException("Unknown user: "+text);
    }
}
