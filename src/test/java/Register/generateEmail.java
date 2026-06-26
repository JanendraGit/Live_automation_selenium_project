package Register;

import java.util.Date;

public class generateEmail {
    public static void main(String [] args){
        Date date = new Date();
        String dateString = date.toString();
        String removeSpace = dateString.replace(" ", "");
        String removeAll = removeSpace.replace(":", "");
        String emailWithTimeStamp = removeAll+= "@gmail.com";
        System.out.println(emailWithTimeStamp);
    }
}
