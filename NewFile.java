import java.awt.*;
import java.awt.event.*;

public class NewFile extends MenuItem implements ActionListener{
    TextArea ta;
    NewFile(String title,TextArea ta){
        super(title);
        this.ta = ta;
        addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae){
        ta.setText("");
    }
}
