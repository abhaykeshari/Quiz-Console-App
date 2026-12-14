import java.util.Scanner;

public class QuestionService {
    String[] selection = new String[5];
    Question[] questions = new Question[5];
    public QuestionService(){
        questions[0] = new Question(1, "4", "2", "4", "6", "8", "What is the size of int?");
        questions[1] = new Question(2, "8", "2", "4", "6", "8", "what is the size of double?");
        questions[2] = new Question(3, "2", "2", "4", "6", "8", "What is the size of char?");
        questions[3] = new Question(4, "4", "2", "4", "6", "8", "What is the size of float?");
        questions[4] = new Question(5, "8", "2", "4", "6", "8", "What is the size of long?");


    }
    public void playQuiz(){
        int i = 0 ;
        for(Question q : questions){
            System.out.print("Question ID: " + q.getId() + " ");
            System.out.println(q.getQuestion());
            System.out.println("1. " + q.getOption1());
            System.out.println("2. " + q.getOption2());
            System.out.println("3. " + q.getOption3());
            System.out.println("4. " + q.getOption4());
            System.out.print("Enter your answer: ");
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;
        }
        
    }
    public void printScore(){
        int score = 0;
        for(int i = 0 ; i < questions.length ; i++){
            Question q = questions[i];
            String actualAnswer = q.getAnswer();
            String userAnswer = selection[i];
            if(actualAnswer.equals(userAnswer)){
                score++;
            }
        } 
        System.out.println("============== Your Score ===========");
        System.out.println("total questions: " + questions.length);
        System.out.println("correct answers: " + score);
        System.out.println("incorrect answers: " + (questions.length - score));
        System.out.println("final score: " + score + "/" + questions.length);
        System.out.println("percentage: " + (score * 100 / questions.length) + "%");
        System.out.println("====================================");
    }
}
