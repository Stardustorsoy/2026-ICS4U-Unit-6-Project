package HLYStudyProgram;

public class Questions {
String questionText;
int answer;
String feedback;


public Questions(String questionText, int answer, String feedback){
    this.questionText = questionText;
    this.answer = answer;
}

public String getQuestion(){
    return questionText;
}
public void setQuestion(String questionText){
    this.questionText = questionText;
}
public int getAnswer(){
    return answer;
}
public void setAnswer(int answer){
    this.answer = answer;
}
public String getFeedback(){
    return feedback;
}
public void setFeedback(String feedback){
    this.feedback = feedback;
}

public String toString(){
    String output = "";
    output += "The question is: " + questionText + "\nThe answer is: " + answer +"\nFeedback: " + feedback;
    return output;        
}
public boolean equals(Questions question){
    if (question instanceof Questions) {
                Questions other = (Questions)question;
                return this.questionText.equals(other.questionText) && this.answer == other.answer && this.feedback == other.feedback;
            }
            return false;
}
public Questions clone(){
     return new Questions(questionText, answer, feedback);
}

}
