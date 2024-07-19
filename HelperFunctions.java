import java.awt.*;
import java.lang.String;

public class HelperFunctions{
    NotFoundModal obj;
    public void find(String findStr, TextArea ta, String textToBeSearched){
        int index = 0;
        String start, text;
        try{
            start = textToBeSearched;
            text = ta.getText();
            index = text.indexOf(start);
            if(index != -1){
                ta.select(index, index + start.length());
            }
            else{
                new NotFoundModal(null, findStr, textToBeSearched);
            }
        }catch(Exception e){
            System.out.println("Caught");
        }
    }

}