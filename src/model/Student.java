package model;

public class Student {

    private int id;
    private String name;
    private int age;
    private String email;


    public Student (int sId, String sName, int sAge, String sEmail) {
        this.id = sId;
        this.name = sName;
        this.age = sAge;
        this.email = sEmail;
    }

    public int getId () {
        return id;
    }

    public void setId (int identification) {
        this.id = identification;
    }

    public String getName () {
        return name;
    }

    public void setName (String n) {
        this.name = n;
    }

    public int getAge () {
        return age;
    }

    public void setAge (int a) {
        this.age = a;
    }

    public String getEmail () {
        return email;
    }

    public void setEmail (String e) {
        this.email = e;
    }












}
