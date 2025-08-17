package model;

public class User {

    private int id;
    private String name;
    private String email;
    private String password;
    private String location;

    public User(String name, String email, String password,String location){
        this.name=name;
        this.email=email;
        this.password=password;
        this.location=location;
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getEmail(){
        return this.email;
    }

    public String getPassword(){
        return this.password;
    }

    public String getLocation(){
        return this.location;
    }

    public void setId(int id){
        this.id=id;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public void setPassword(String password){
        this.password=password;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString(){
        return "User{ "+this.id+" , "+ this.name +" , "+this.email+" , "+this.location+" }";
    }
}
