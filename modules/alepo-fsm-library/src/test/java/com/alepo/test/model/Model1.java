package com.alepo.test.model;


public class Model1 {

  private int status;
  private String str = "";

  public void setStatus(int status) {
    this.status = status;
  }

  public int getStatus() {
    return status;
  }


  

  public void notify(String str) {
    this.str += str;
  }

  public String getNotifications() {
    return str;
  }



}
