package za.co.cput;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 *
 * @author bongi
 */
public class GuiSwing extends JFrame implements ActionListener{
    private JLabel lblHeading;
    
    private JLabel lblName;
    private JLabel lblMobile;
    private JTextField txtName;
    private JTextField txtMobile;
    
    private JLabel lblStudent;
    private JRadioButton ugRButton;
    private JRadioButton pgRButton;
    private ButtonGroup btnGroup;
     
    private JLabel lblAddress;
    private JTextArea txtAddress;
    
    private JCheckBox chBox;
    private JLabel lblTCs;
    
    private JButton subBtn;
    private JButton resBtn;
    
    private JTextArea txtDisplay;
    private JPanel pnlLeft;
    private JPanel pnlRight;
    
public GuiSwing() {
    super("Student Registration");
    
    this.setLayout(new BorderLayout());
    
    lblHeading = new JLabel("Student Registration");
    lblName = new JLabel("Name ");
    lblMobile = new JLabel("Mobile ");
    txtName = new JTextField(15);
    txtMobile = new JTextField(15);
    lblStudent = new JLabel("Student...");
    ugRButton = new JRadioButton("Under grad");
    pgRButton = new JRadioButton("Post grad");
    
    lblAddress = new JLabel("Address");
    txtAddress = new JTextArea(15,20);
    chBox = new JCheckBox();
    lblTCs = new JLabel("Accept Terms And Conditions.");
    subBtn = new JButton("Submit");
    resBtn = new JButton("Reset");
    txtDisplay = new JTextArea(20, 30);
    pnlLeft = new JPanel();
    pnlRight = new JPanel();
    
    btnGroup = new ButtonGroup();
    btnGroup.add(ugRButton);
    btnGroup.add(pgRButton);
    
    pnlLeft.setLayout(new GridLayout(0,2));
    pnlRight.setLayout(new BorderLayout());
    
    this.add(pnlLeft, BorderLayout.WEST);
    this.add(pnlRight, BorderLayout.EAST);
    
    lblHeading.setHorizontalAlignment(JLabel.CENTER);
    this.add(lblHeading, BorderLayout.NORTH);
    
    
    
    pnlLeft.add(lblName);
    pnlLeft.add(txtName);
    pnlLeft.add(lblMobile);
    pnlLeft.add(txtMobile);
    pnlLeft.add(lblStudent);
    pnlLeft.add(ugRButton);
    pnlLeft.add(pgRButton);
    pnlLeft.add(lblAddress);
    pnlLeft.add(txtAddress);
    pnlLeft.add(chBox);
    pnlLeft.add(lblTCs);
    pnlLeft.add(subBtn);
    pnlLeft.add(resBtn);
    pnlRight.add(txtDisplay);
    
    subBtn.addActionListener(this);

    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == subBtn) {
            String name = txtName.getText();
            String mobile = txtMobile.getText();
            String address = txtAddress.getText();

        }
    }
}
