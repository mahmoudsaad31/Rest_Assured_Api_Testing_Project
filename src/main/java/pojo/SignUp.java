package pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SignUp {

    @JsonProperty("First_name")
    private String firstName ;

    @JsonProperty("Last_name")
    private String lastName ;

    @JsonProperty("Job_title")
    private String jobTitle ;

    @JsonProperty("email")
    private String email ;

    @JsonProperty("password")
    private String password ;

    public SignUp(){
    }

    public SignUp(String firstName, String lastName, String jobTitle, String email, String password) {
        this.firstName = firstName;
        this.password = password;
        this.email = email;
        this.jobTitle = jobTitle;
        this.lastName = lastName;
    }
}
