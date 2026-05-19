package com.saucedemo.exceptions;
public class ElementNotFoundException extends FrameworkException {
    public ElementNotFoundException(String el){super("Element not found: "+el);}
    public ElementNotFoundException(String el,Throwable t){super("Element not found: "+el,t);}
}
