import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class SaveFile extends MenuItem implements ActionListener{
    int key = 3;
    Frame parent;
    TextArea ta;
    SaveFile(String title, Frame parent, TextArea ta){
        super(title);
        this.parent = parent;
        this.ta = ta;
        addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae){
        int encryptedData = 0;
        String encryptedText = "";
        FileDialog fd = new FileDialog(parent, "Save File", FileDialog.SAVE);
		fd.setVisible(true);
        if(fd.getDirectory() != null && fd.getFile() != null){
            System.out.println(fd.getDirectory());
            System.out.println(fd.getFile());
            File f = new File(fd.getFile());
            try{
                FileOutputStream fos = new FileOutputStream(f);
                String line = ta.getText();
                System.out.println("Original String: " + line);
                System.out.println("Key: " + key);
                char textArr[] = line.toCharArray();
                for(char c: textArr){
                    encryptedData = (c + key);
                    encryptedText += Character.toString((char)encryptedData); 
                }
                System.out.println("Encrypted Text: " + encryptedText);
                byte b[] = encryptedText.getBytes();
                fos.write(b);
            }catch(FileNotFoundException e){
                System.out.println("File not Found Caught");
            }catch(IOException e){
                System.out.println("IOException Caught!");
            } 
        }
    }
}
   

