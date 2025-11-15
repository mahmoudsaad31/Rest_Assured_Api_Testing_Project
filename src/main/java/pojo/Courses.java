package pojo;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Courses {

    private String title;
    private String describtion;
    private String type;
    private String language;


    public Courses() {
    }

    public Courses(String title, String describtion, String type, String language) {
        this.title = title;
        this.describtion = describtion;
        this.type = type;
        this.language = language;
    }
}