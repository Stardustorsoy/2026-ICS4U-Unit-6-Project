package HLYStudyProgram;

import javax.swing.JOptionPane;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 *
 * @author EdHe0812, YaLad0038, JoYao0601
 */
public class HLYStudyProgram {
    
    private static void quiz(Questions [] questionArray) {
        ArrayList <Integer> wrongQuestions = new ArrayList <Integer> ();
        String [] options = {"A", "B", "C", "D"};
        for(int i = 0; i < questionArray.length; i++){
            int choice = JOptionPane.showOptionDialog(null,
                    "Choose the best option: \n" + questionArray[i].getQuestion(), 
                    "Quiz", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.WARNING_MESSAGE, 
                    null, 
                    options, 
                    options[3]);
            if(choice != questionArray[i].getAnswer()){
                wrongQuestions.add(i);
            }
        }
        String feedbackMsg = "";
        if(wrongQuestions.size() != 0){
            feedbackMsg += "Score: " + (questionArray.length-wrongQuestions.size()) + "/" + questionArray.length;
            for(int i = 0; i < wrongQuestions.size(); i++){
               feedbackMsg += questionArray[wrongQuestions.get(i)].getFeedback() + "\n";
            }
        }
        JOptionPane.showMessageDialog(null, feedbackMsg, "Quiz Feedback", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void studyNotes() {
        String[] studyGuideOptions = {"Back"};
        int choice = JOptionPane.showOptionDialog(null, "PUT STUDY UIDE STUFF FROM FILE",  "Study Guide", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, studyGuideOptions, studyGuideOptions[0]);
        if(choice == 1){
            return;
        }
    }
    
    public static void arrayLoader(Questions [] questionArray){
        try {
            File f = new File("src/HLYStudyProgram/questions.txt");
            Scanner s = new Scanner(f);
            
            

            
            int index = 0;
            while(s.hasNextLine()){
                String questionString = s.nextLine() + "\nA: " + s.nextLine() + "\nB: " + s.nextLine() + "\n" + s.nextLine() + "\n" + s.nextLine();
                int correct = Integer.parseInt(s.nextLine());
                questionArray[index];
            }
            
        } catch (FileNotFoundException e) {
            JOptionPane.showInputDialog("null", "File not found exception");
            System.out.println("hi eddie");
        }
    }
    
    public static void main(String[] args) {
        Questions[] questionArray = new Questions[10];
        arrayLoader(questionArray);
        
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
            if(choice == 0){
                
                quiz(questionArray);
            }
            else if(choice == 1){
                //Study guide code
                studyNotes();
            }
            else{
                System.exit(0);
            }
        }
        
    }
    
    
}



