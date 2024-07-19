import java.awt.*;
import java.awt.event.*;
public class NotFoundModal extends Dialog implements ActionListener{
    Button okButton;
    NotFoundModal(Frame parent, String title, String textToBeSearched){
        super(parent, title);
        setLayout(new FlowLayout());
		setSize(200,200);
        add(new Label("'" + textToBeSearched + "' Not found"));
        okButton = new Button("OK");
        add(okButton);
        okButton.addActionListener(this);
        addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				dispose();
			}
		});
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        String str = ae.getActionCommand();
        if(str.equals("OK")){
            dispose();
        }
    }
}
