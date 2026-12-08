package HLYStudyProgram;

import javax.swing.JOptionPane;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 *
 * @author EdHe0812, YaLad0038, JoYao0601
 */
public class HLYStudyProgram {
    
    private static void quiz() {
        
    }

    private static void studyNotes() {
        String[] studyGuideOptions = {"Back"};
        int choice = JOptionPane.showOptionDialog(null, "PUT STUDY UIDE STUFF FROM FILE",  "Study Guide", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, studyGuideOptions, studyGuideOptions[0]);
        if(choice == 1){
            return;
        }
    }
    
    public static void arrayLoader(){
        try {
            File f = new File("src/HLYStudyProgram/questions.txt");
            Scanner s = new Scanner(f);
            
            Questions[] questionArray = new Questions[10];
            
            int index = 0;
            while(s.hasNextLine()){
                String questionString = s.nextLine() + "\nA. " + s.nextLine() + "\nB. " + s.nextLine() + "\nC. " + s.nextLine() + "\nD. " + s.nextLine();
                int correct = Integer.parseInt(s.nextLine());
                questionArray[index] = new Questions(questionString, correct, true, "Blank");
            }
            
        } catch (FileNotFoundException e) {
        }
    }
    
    public static void main(String[] args) {
        arrayLoader();
        
        while(true){
            String[] buttonOptions = {"Quiz", "Study Guide"};
            int choice = JOptionPane.showOptionDialog(null,
                    "What do you want to do?", 
                    "Choice", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.WARNING_MESSAGE, 
                    null, 
                    buttonOptions, 
                    buttonOptions[0]);
            if(choice == 1){
                //Quiz code
                quiz();
            }
            else if(choice == 2){
                //Study guide code
                studyNotes();
            }
            else{
                System.exit(0);
            }
        }
        
    }
    
}



