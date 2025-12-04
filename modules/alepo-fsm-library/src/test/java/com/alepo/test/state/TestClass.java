package com.alepo.test.state;

public class TestClass {

  public static void main(String args[]) {
    
    
    String pig7 = "seven7";
    String cat = "seven";
    String cat7 = cat + "7";
    String dog7 = "seven" + "7";
    System.out.println(pig7 == cat7);
    System.out.println(cat7 == dog7);
    System.out.println(pig7 == dog7);
    cat7 = cat.concat("7");
    dog7 = "seven".concat("7");
    System.out.println(pig7 == cat7);
    System.out.println(cat7 == dog7);
    System.out.println(pig7 == dog7);
  }
}
