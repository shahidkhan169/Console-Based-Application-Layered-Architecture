package model;

public class Admin {
    private int id;
    private String name;
    private String email;
    private String password;
    private String theatreName;
    private String location;
    public Admin(String name,String email,String password,String theatreName,String location){
        this.name=name;
        this.email=email;
        this.password=password;
        this.theatreName=theatreName;
        this.location=location;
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

    public void setTheatreName(String theatreName){
        this.theatreName=theatreName;
    }

    public void setLocation(String location){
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

    public String getTheatreName(){
        return this.theatreName;
    }

    public String getLocation(){
        return this.location;
    }
}
