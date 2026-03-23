package runguiswing;

import za.co.cput.GuiSwing;

/**
 *
 * @author bongi
 */
public class RunGuiSwing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        GuiSwing swing = new GuiSwing();
        
        swing.setDefaultCloseOperation(GuiSwing.EXIT_ON_CLOSE);
        swing.setSize(800, 600);
        swing.setVisible(true);
    }   
    
}
