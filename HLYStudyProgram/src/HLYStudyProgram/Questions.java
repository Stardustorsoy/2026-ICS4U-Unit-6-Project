package HLYStudyProgram;

public class Questions {
String questionText;
int answer;
boolean correct;
String feedback;


public Questions(String questionText, int answer, boolean correct, String feedback){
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
public boolean getCorrect(){
    return correct;
}
public void setCorrect(boolean correct){
    this.correct = correct;
}
public String getFeedback(){
    return feedback;
}
public void setFeedback(String feedback){
    this.feedback = feedback;
}

public String toString(){
    String output = "";
    output += "The question is: " + questionText + "\nThe answer is: " + answer + "\nDid you get the question correct? " + correct +"\nFeedback: " + feedback;
    return output;        
}
public boolean equals(Questions question){
    if (question instanceof Questions) {
                Questions other = (Questions)question;
                return this.questionText.equals(other.questionText) && this.answer == other.answer && this.feedback == other.feedback && this.correct == other.correct;
            }
            return false;
}
public Questions clone(){
     return new Questions(questionText, answer, correct, feedback);
}

}
