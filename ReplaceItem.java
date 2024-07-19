import java.awt.*;
import java.awt.event.*;

class ReplaceDialog extends Dialog implements ActionListener{
    Label l1,l2;
    TextField t1, t2;
    Button btnFindNext, btnReplace, btnReplaceAll, btnCancel;
    HelperFunctions help;
    TextArea ta;

    ReplaceDialog(Frame parent, String title, TextArea ta){
        super(parent, title, true);
        this.ta = ta;
        setLayout(null);
        l1 = new Label("Find what:");
        l2 = new Label("Replace with:");
        t1 = new TextField(30);
        t2 = new TextField(30);
        btnFindNext = new Button("Find");
        btnReplace = new Button("Replace");
        btnReplaceAll = new Button("Replace All");
        btnCancel = new Button("Cancel");

        l1.setBounds(20, 50, 70, 20);
        l2.setBounds(20, 80, 90, 20);
        t1.setBounds(120, 50, 100, 20);
        t2.setBounds(120, 80, 100, 20);
        btnFindNext.setBounds(235, 50, 70, 30);
        btnReplace.setBounds(235, 80, 70, 30);
        btnReplaceAll.setBounds(235, 110, 70, 30);
        btnCancel.setBounds(235, 140, 70, 30);
        add(l1);
        add(l2);
        add(t1);
        add(t2);
        add(btnFindNext);
        add(btnReplace);
        add(btnReplaceAll);
        add(btnCancel);

        btnFindNext.addActionListener(this);
        btnReplace.addActionListener(this);
        btnReplaceAll.addActionListener(this);
        btnCancel.addActionListener(this);

        addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				dispose();
			}
		});
        setSize(400,200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        help = new HelperFunctions();
        String str = ae.getActionCommand();
        String originalStr = ta.getText();
        String textToBeSearched = t1.getText();
        String forReplaceString = help.find(originalStr, ta, textToBeSearched);
        String textToBeReplaced = t2.getText();
        if(str.equals("Find")){
            help.find(originalStr, ta, textToBeSearched);
        }
        if(str.equals("Replace")){
            originalStr.replace(originalStr,textToBeReplaced);
        }
        else if(str.equals("Cancel")){
            dispose();
        }
    }
}

public class ReplaceItem extends MenuItem implements ActionListener{
    Frame parent;
    TextArea ta;

    ReplaceItem(String title, Frame parent, TextArea ta){
        super(title);
        this.parent = parent;
        this.ta = ta;
        addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae){
        ReplaceDialog dialog = new ReplaceDialog(parent, "Replace", ta);
    }
}
