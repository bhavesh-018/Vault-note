import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class OpenFile extends MenuItem implements ActionListener{
    int decKey = 3;
    String str;
    Frame parent;   
    TextArea ta;
    OpenFile(String title, Frame parent, TextArea ta){
        super(title);
        this.parent = parent;
        this.ta = ta;
        addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae){
        FileDialog fd = new FileDialog(parent, "Open File", FileDialog.LOAD);
		fd.setVisible(true);
        File f = new File(fd.getDirectory() + fd.getFile());
        int decryptedData = 0;
        String decryptedText = "";
        try{
            FileInputStream fis = new FileInputStream(f);
            BufferedReader br = new BufferedReader(new InputStreamReader(fis));
            String line;
            while((line = br.readLine()) != null){
                char textArr[] = line.toCharArray();
                for(char c: textArr){
                    decryptedData = (c - decKey);
                    decryptedText += Character.toString((char)decryptedData); 
                }
                ta.append(decryptedText + "\n");
            }
            System.out.println();
            br.close();
            fis.close();
        }catch(FileNotFoundException e){
            System.out.println("File not Found Caught");
        }catch(IOException e){
            System.out.println("IOException Caught!");
        }
    }
}
