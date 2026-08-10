package com.questions;

import java.util.Scanner;

public class QuestionService {
	Question[] questions = new Question[10];
	String[] playerAns = new String[10];
	
	public QuestionService() {

        questions[0] = new Question(
                1,
                "Which keyword is used to inherit a class in Java?",
                "implements",
                "extends",
                "inherits",
                "super",
                "extends");

        questions[1] = new Question(
                2,
                "Which method is the entry point of a Java program?",
                "start()",
                "run()",
                "main()",
                "init()",
                "main()");

        questions[2] = new Question(
                3,
                "Which of the following is not a primitive data type in Java?",
                "int",
                "float",
                "String",
                "char",
                "String");

        questions[3] = new Question(
                4,
                "Which keyword is used to create an object in Java?",
                "this",
                "new",
                "class",
                "object",
                "new");

        questions[4] = new Question(
                5,
                "Which principle of OOP allows a class to have multiple forms?",
                "Encapsulation",
                "Inheritance",
                "Polymorphism",
                "Abstraction",
                "Polymorphism");

        questions[5] = new Question(
                6,
                "Which collection does not allow duplicate elements?",
                "ArrayList",
                "LinkedList",
                "HashSet",
                "Vector",
                "HashSet");

        questions[6] = new Question(
                7,
                "Which exception occurs when dividing a number by zero?",
                "NullPointerException",
                "ArithmeticException",
                "IOException",
                "ClassNotFoundException",
                "ArithmeticException");

        questions[7] = new Question(
                8,
                "Which keyword is used to prevent method overriding?",
                "final",
                "static",
                "const",
                "private",
                "final");

        questions[8] = new Question(
                9,
                "Which interface is implemented by ArrayList?",
                "Set",
                "Map",
                "List",
                "Queue",
                "List");

        questions[9] = new Question(
                10,
                "What is the size of an int data type in Java?",
                "2 bytes",
                "4 bytes",
                "8 bytes",
                "Depends on system",
                "4 bytes");
    }
	
	
	public void playQuiz() {
		int i=0;
		Scanner sc = new Scanner(System.in);
		for(Question q: questions) {
			q.displayQuestion();
			System.out.print("Answer: ");
			playerAns[i++] = sc.next();
		}

                sc.close();
		
	}
	
	public void displayPlayerAns() {
		for(String ans: playerAns) {
			System.out.print(ans+" ");
		}
	}

        public void printScore(){
                int score = 0;
                for(int i=0;i < questions.length; i++){
                        Question que = questions[i];
                        String playerAnswer = playerAns[i];
                        if(que.getAnswer().equals(playerAnswer)){
                                score+=1;
                        }
                }

                System.out.println("Your score is: " + score + "/" + questions.length);
        }
	
}
