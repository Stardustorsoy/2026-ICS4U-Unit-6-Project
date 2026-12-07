package HLYStudyProgram;

import javax.swing.JOptionPane;

/**
 *
 * @author EdHe0812, YaLad0038, JoYao0601
 */
public class HLYStudyProgram {
    public static void main(String[] args) {
        System.out.println("Hi Test max");
        String[] buttonOptions = {"Quiz", "Study Guide"};
        while(true){
            JOptionPane.showOptionDialog(null,
                    "What do you want to do?", 
                    "Choice", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.WARNING_MESSAGE, 
                    null, 
                    buttonOptions, 
                    buttonOptions[0]);

        }
    }
    
}
