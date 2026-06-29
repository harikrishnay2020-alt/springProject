package com.example.demo.model;

public class userform 
{
    private String name;
    private String email;
    public userform()
    {

    }
    public userform(String name,String email)
    {
        this.name=name;
        this.email=email;
    }
    public String getName ()
    {
        return name;
    }
    public void setName(String name)
{
    this.name=name;
}
    public String getemail ()
    {
        return name;
    }
    public void setemail(String email)
    {
        this.email=email;
    }
}
