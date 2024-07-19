import java.awt.*;
import java.awt.event.*;

class FindDialog extends Dialog implements ActionListener{
    Label l1;
    TextField t1;
    Button btnFind, btnCancel;
    HelperFunctions help;
    TextArea ta;
    String textToBeSearched;
    FindDialog(Frame parent, String title, TextArea ta){
        super(parent, title);
        this.ta = ta;
        l1 = new Label("Find what:");
        t1 = new TextField(30);
        btnFind = new Button("Find");
        btnCancel = new Button("Cancel");

        l1.setBounds(20, 50, 70, 20);
        t1.setBounds(120, 50, 100, 20);
        btnFind.setBounds(235, 50, 70, 30);
        btnCancel.setBounds(235, 50, 70, 30);
        add(l1);
        add(t1);
        add(btnFind);
        add(btnCancel);
        btnFind.addActionListener(this);
        btnCancel.addActionListener(this);

        addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				dispose();
			}
            public void windowOpened(WindowEvent we){
                t1.setText(textToBeSearched);
            }
		});
        setSize(400,200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        help = new HelperFunctions();
        String str = ae.getActionCommand();
        String findStr = ta.getText();
        String textToBeSearched = t1.getText();
        if(str.equals("Find")){
            help.find(findStr, ta, textToBeSearched);
        }
        else if(str.equals("Cancel")){
            dispose();
        }
    }
}

public class FindItem extends MenuItem implements ActionListener{
    Frame parent;
    TextArea ta;
    FindItem(String title, Frame parent, TextArea ta){
        super(title);
        this.parent = parent;
        this.ta = ta;
        addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae){
        FindDialog dialog = new FindDialog(parent, "Find", ta);
    }
}
