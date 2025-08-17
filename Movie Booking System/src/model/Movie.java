package model;

import java.util.List;

public class Movie {

    private int id;
    private String title;
    private String genre;
    private String description;
    private int adminId;
    public Movie(String title , String genre, String description){
        this.title=title;
        this.genre=genre;
        this.description=description;
    }

    public int getId(){
        return this.id;
    }
    public String getTitle(){
        return this.title;
    }

    public String getGenre(){
        return this.genre;
    }

    public String getDescription() {
        return description;
    }

    public int getAdminId(){
        return this.adminId;
    }

    public void setAdminId(int adminId){
        this.adminId=adminId;
    }

    public void setId(int id){
        this.id=id;
    }

    public void setTitle(String title){
        this.title=title;
    }

    public void setGenre(String genre){
        this.genre=genre;
    }

    public void setDescription(String description){
        this.description=description;
    }

    @Override
    public String toString() {
        return "{ "+this.id+" , "+this.title+" }";
    }
}
