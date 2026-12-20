package hust.soict.cs.swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NumberGrid extends JFrame {
    private JButton [] btnNumbers = new JButton[10];
    private JButton btnDelete, btnReset;
    private JTextField tfDisplay;

    public NumberGrid(){

        tfDisplay = new JTextField(20);
        tfDisplay.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel panelButtons = new JPanel(new GridLayout(4,3));
        addButtons(panelButtons);

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(tfDisplay,BorderLayout.NORTH);
        cp.add(panelButtons, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Number Grid");
        setSize(100,200);
        setVisible(true);
    }
    void addButtons(JPanel panelButtons){
        ButtonListener btnListener = new ButtonListener();
        for(int i = 1; i <= 9; i++){
            btnNumbers[i] = new JButton("" + i);
            panelButtons.add(btnNumbers[i]);
            btnNumbers[i].addActionListener(btnListener);
        }
        
        btnDelete = new JButton("DEL");
        panelButtons.add(btnDelete);
        btnDelete.addActionListener(btnListener);

        btnNumbers[0] = new JButton("0");
        panelButtons.add(btnNumbers[0]);
        btnNumbers[0].addActionListener(btnListener);

        btnReset = new JButton("C");
        panelButtons.add(btnReset);
        btnReset.addActionListener(btnListener);
    }

    private class ButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            String button = e.getActionCommand();
            String tfString = tfDisplay.getText();
            if(button.charAt(0) >= '0' && button.charAt(0) <= '9'){
                tfDisplay.setText(tfString + button);
            }
            else if (button.equals("DEL")){
                //handles the "DEL" case
                if (tfString != null && !tfString.isEmpty()){
                    tfString = tfString.substring(0, tfString.length()-1);
                    tfDisplay.setText(tfString);
                }

            }
            else{
                //handles the "C" case
                tfString = "";
                tfDisplay.setText(tfString);
            }
        }
    }
    public static void main(String [] args){
        new NumberGrid();
    }
}
