package CODSOFT_TASK4;

public class Quiz {

    private Question[] questions;

    public Quiz() {

        questions = new Question[]{

                new Question(
                        "Which language is used for Android Development?",
                        new String[]{
                                "1. Python",
                                "2. Java",
                                "3. C++",
                                "4. PHP"
                        },
                        2
                ),

                new Question(
                        "Who developed Java?",
                        new String[]{
                                "1. Microsoft",
                                "2. Google",
                                "3. Sun Microsystems",
                                "4. Apple"
                        },
                        3
                ),

                new Question(
                        "JVM stands for?",
                        new String[]{
                                "1. Java Variable Machine",
                                "2. Java Virtual Machine",
                                "3. Java Version Machine",
                                "4. Java Visual Machine"
                        },
                        2
                ),

                new Question(
                        "Which keyword creates an object?",
                        new String[]{
                                "1. object",
                                "2. new",
                                "3. create",
                                "4. class"
                        },
                        2
                ),

                new Question(
                        "Java is a ____ language.",
                        new String[]{
                                "1. Procedural",
                                "2. Object Oriented",
                                "3. Machine",
                                "4. Assembly"
                        },
                        2
                )

        };
    }

    public void startQuiz() {

        int score = 0;

        System.out.println("=================================");
        System.out.println("      QUIZ APPLICATION");
        System.out.println("=================================");

        for (int i = 0; i < questions.length; i++) {

            Question q = questions[i];

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(q.getQuestion());

            for (String option : q.getOptions())
                System.out.println(option);

            System.out.println("Answer within 10 seconds:");

            int answer = TimerInput.getAnswer(10);

            if (answer == q.getCorrectAnswer()) {
                System.out.println("Correct");
                score++;
            } else {
                System.out.println("Wrong");
                System.out.println("Correct Answer : " + q.getCorrectAnswer());
            }
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Total Questions : " + questions.length);
        System.out.println("Correct : " + score);
        System.out.println("Wrong : " + (questions.length - score));

        double percentage = (score * 100.0) / questions.length;

        System.out.printf("Percentage : %.2f%%\n", percentage);

        if (percentage >= 50)
            System.out.println("Status : PASS");
        else
            System.out.println("Status : FAIL");
    }
}