import java.awt.*;
import java.awt.event.*;

public class LibraryManagementAWT extends Frame implements ActionListener {

    Label l1, l2, l3;

    TextField t1, t2, t3;

    Button add, update, delete, clear;

    TextArea area;

    String data = "";

    public LibraryManagementAWT() {

        // Frame
        setTitle("Library Management System");
        setSize(600, 500);
        setLayout(null);
        setVisible(true);

        // Labels
        l1 = new Label("Book ID");
        l1.setBounds(50, 70, 100, 30);
        add(l1);

        l2 = new Label("Book Name");
        l2.setBounds(50, 120, 100, 30);
        add(l2);

        l3 = new Label("Author");
        l3.setBounds(50, 170, 100, 30);
        add(l3);

        // TextFields
        t1 = new TextField();
        t1.setBounds(180, 70, 200, 30);
        add(t1);

        t2 = new TextField();
        t2.setBounds(180, 120, 200, 30);
        add(t2);

        t3 = new TextField();
        t3.setBounds(180, 170, 200, 30);
        add(t3);

        // Buttons
        add = new Button("Add");
        add.setBounds(50, 230, 80, 40);
        add(add);

        update = new Button("Update");
        update.setBounds(150, 230, 80, 40);
        add(update);

        delete = new Button("Delete");
        delete.setBounds(250, 230, 80, 40);
        add(delete);

        clear = new Button("Clear");
        clear.setBounds(350, 230, 80, 40);
        add(clear);

        // TextArea
        area = new TextArea();
        area.setBounds(50, 300, 500, 150);
        add(area);

        // Action Listener
        add.addActionListener(this);
        update.addActionListener(this);
        delete.addActionListener(this);
        clear.addActionListener(this);

        // Closing Window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {

        String id = t1.getText();
        String name = t2.getText();
        String author = t3.getText();

        // ADD
        if (e.getSource() == add) {

            data += "Book ID: " + id +
                    " | Book Name: " + name +
                    " | Author: " + author + "\n";

            area.setText(data);
        }

        // UPDATE
        if (e.getSource() == update) {

            area.append("Updated Book ID: " + id + "\n");
        }

        // DELETE
        if (e.getSource() == delete) {

            area.append("Deleted Book ID: " + id + "\n");
        }

        // CLEAR
        if (e.getSource() == clear) {

            t1.setText("");
            t2.setText("");
            t3.setText("");
        }
    }

    public static void main(String[] args) {

        new LibraryManagementAWT();
    }
}