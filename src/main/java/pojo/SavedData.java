package pojo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SavedData {
    String token;
    String invalidToken = "eyJhbGciOiJIUzI1N1iIsInR5cCI6IkpXVCJ9.eyJlbWFpbCI6Ik1vaGFtbWVkLkVsc2F5YWFkQGdtYWlsLmNvbSIsImlhdCI6MTczNTUwNDY5NCwiZXhwIjoxNzM1NTA4Mjk0LCJzdWIiOiI0In0.FiRz0gg8xx1B2WhlLIA9kLe95DJbA34urOVFKe2yqls";
    String expiredToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJlbWFpbCI6Ik1vaGFtbWVkLnNhbWlyQGdtYWlsLmNvbSIsImlhdCI6MTczNTU3MTA3MywiZXhwIjoxNzM1NTc0NjczLCJzdWIiOiIxIn0.eFb2F5skKzrdL_2ynDlmgknPpYmqo7QdOjZ915lm_Xo";
    int CourseId;
    int userId;
    String userEmail;

    public String getToken(String TOKEN){
        String AccessToken="" ;
        if (TOKEN.equals("valid")) {AccessToken=token;}
        else if (TOKEN.equals("invalid")) {AccessToken=invalidToken;}
        else if (TOKEN.equals("empty")) {AccessToken="";}
        else if (TOKEN.equals("expired")) {AccessToken=expiredToken;}
        return AccessToken;
    }

}
