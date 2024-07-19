import java.awt.*;
import java.awt.event.*;

class ExitModal extends Dialog implements ActionListener{
    ExitModal(Frame parent, String title){
        super(parent, title);
        setLayout(new FlowLayout());
		setSize(200,200);
        add(new Label("Do you want to save changes?"));
        Button saveBtn = new Button("save");
        Button dontSavebtn = new Button("don't save");
        Button cancelBtn = new Button("cancel");
        add(saveBtn);
        add(dontSavebtn);
        add(cancelBtn);
        saveBtn.addActionListener(this);
        dontSavebtn.addActionListener(this);
        cancelBtn.addActionListener(this);
		addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				dispose();
			}
		});
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String str = ae.getActionCommand();
        if(str.equals("save")){
            System.out.println("Save");
            // new SaveFile("Save", this, ta);
        }
        else if(str.equals("don't save")){
            System.exit(0);
        }
        else if(str.equals("cancel")){
            dispose();
        }
	}
}