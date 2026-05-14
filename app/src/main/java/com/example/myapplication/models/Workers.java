package com.example.myapplication.models;

public class Workers {
    private final String name;
    private final String age;
    private final String occupation;
    private final String ethnicity;
    private final int image;

    public Workers(String name , String age , String occupation, String ethnicity, int image){
        this.name=name;
        this.age=age;
        this.occupation=occupation;
        this.ethnicity=ethnicity;
        this.image=image;
    }
    public String getName(){
        return name;
    }
    public String getAge(){
        return age;
    }
    public String getOccupation(){
        return occupation;
    }
    public String getEthnicity(){
        return ethnicity;
    }
    public int getImage() {
        return image;
    }
}
