package pages.editors;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class QuizEditor extends QuizForm{
    public QuizEditor(WebDriver driver) {
        super(driver);
    }

    public String getQuizName(){
        return quizNameFld.getAttribute("value");
    }

    public String getQuestionTitle(){
        try {
            return wait.until(ExpectedConditions.visibilityOf(questionTitleFld)).getAttribute("value");
        } catch (TimeoutException e){
            throw new IllegalStateException("Question form not open");
        }
    }

    public String getAnswer(int number){
        String id = "answer-" + number;
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id))).getAttribute("value");
        } catch (TimeoutException e){
            throw new IllegalStateException("Question form not open");
        }
    }

    public String getTimeLimit(){
        try {
            return wait.until(ExpectedConditions.visibilityOf(timeLimitFld)).getAttribute("value");
        } catch (TimeoutException e){
            throw new IllegalStateException("Question form not open");
        }
    }
}
