import java.awt.*;
import java.awt.event.*;
import java.io.*;

class UINotepad extends Frame implements ActionListener{
	UINotepad obj = this;
	Menu fileMenu, editMenu;
	OpenFile open;
	SaveFile save;
	NewFile newItem;
	ReplaceItem replaceItem;
	FindItem findItem;	
	MenuBar mbar;
	TextArea ta;
	UINotepad(){
		super("Notepad");
		setSize(1000,1000);
		setVisible(true);
        ta = new TextArea("", 10, 60, TextArea.SCROLLBARS_BOTH);
        add(ta);
		mbar = new MenuBar();
		setMenuBar(mbar);
		fileMenu = new Menu("file");
		editMenu = new Menu("Edit");
		mbar.add(fileMenu);
		mbar.add(editMenu);
		open = new OpenFile("open", this, ta);
		save = new SaveFile("save", this, ta);
		newItem = new NewFile("new", ta);
		fileMenu.add(open);
		fileMenu.add(save);
		fileMenu.add(newItem);

		replaceItem = new ReplaceItem("Replace", this, ta);
		findItem = new FindItem("Find", this, ta);
		editMenu.add(findItem);
		editMenu.add(replaceItem);

		addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				if((ta.getText()).equals("")){
					System.exit(0);
				}else{
					new ExitModal(obj, "Notepad");
				}
			}
		});
	}

	public void actionPerformed(ActionEvent ae){}
}
