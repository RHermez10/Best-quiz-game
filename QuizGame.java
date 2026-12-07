import java.util.Scanner;
import java.util.InputMismatchException;

public class QuizGame {
    public static int totalQuestions = 0;
    public static void main(String[] args) {
        // Define questions for Sport category
        Question[] sport = { 
                new Question(Category.SPORT, "Which country won the 2026 World Cup??",
                        new String[] { "Argentina", "Spain", "Brazil" }, "Spain"),

                new Question(Category.SPORT, "Which national team does Messi play for?",
                        new String[] { "Sweden", "Italy", "Argentina" }, "Argentina"),

                new Question(Category.SPORT, "In which sport is a puck used?",
                        new String[] { "Handball", "Tennis", "Ice hockey" }, "Ice hockey")
        };

        // Define questions for Geography category
        Question[] geography = {
                new Question(Category.GEOGRAPHY, "Which is the world's largest country by surface area?",
                        new String[] {  "Russia", "China", "USA" }, "Russia"),

                new Question(Category.GEOGRAPHY, "What is the capital of Australia?",
                        new String[] { "Sydney", "Canberra", "Perth" }, "Canberra"),

                new Question(Category.GEOGRAPHY,
                        "Which river is the longest in the world according to the most common geographical measurement?",
                        new String[] { "The Nile", "The Amazon", "The Mississippi" }, "The Nile")
        };

        Scanner scanner = new Scanner(System.in);

        welcomeAndInstructions();
        System.out.println("Enter your name to get started!");

        Player player = new Player(scanner.nextLine());

        System.out.println("\nWelcome " + player.getName() + "! Choose a category or play all categories.");
        System.out.println("1. Sport");
        System.out.println("2. Geography");
        System.out.println("3. Both categories");

        int chosenCategory = getValidAnswer(scanner);
        

        System.out.println("\nChoose how you define yourself by inserting 1 or 2: \n1. Beginner (1 point for each correct answer)\n2. Expert (your score will be calculated based on elapsed time)");

        int scoringMethod = scanner.nextInt();
        
        // Set the player's expertise level according to the chosen scoring method
        switch (scoringMethod) {
            
            case 1:
                player.setIsExpert(false);;
                System.out.println("\nYou have chosen to play as a Beginer! \n ");

                break;

            case 2:
                player.setIsExpert(true);   
                System.out.println("\nYou have chosen to play as an Expert!\n - You get 5 points if you answer the question in 3 seconds \n - You get 2 points if you answer the question in 10 seconds \n - You get 1 point if you answer the question in 15 seconds, otherwise no point!\n");
               
                break;
        
            default:
                System.out.println("Your input is not valid!");
                break;
        }


        // Switch statement to select category of questions
        
        switch (chosenCategory) {

            case 1:

                totalQuestions = sport.length;
                playQuestions(sport, player, scanner);
        
                break;

            case 2:

                totalQuestions = geography.length;
                playQuestions(geography, player, scanner);

                break;

            case 3:
                totalQuestions = sport.length + geography.length;
                playQuestions(sport, player, scanner);
                System.out.println("\nYou have answered all the questions in this category!\n");
                scanner.nextLine(); // Consume the newline character
                scanner.nextLine(); // Wait for the user to press Enter
                playQuestions(geography, player, scanner);

                break;

        }

        // När spelet är slut visa resultat
        System.out.println("\n|-------------|Game finished|-------------|\n");
        System.out.println(player.getName() + ", from " + totalQuestions + " questions, you have correctly answered to " + player.getNumberOfCorrectAnswers() + " of them ("+ Math.round((double) player.getNumberOfCorrectAnswers() / totalQuestions * 100) + "%). You got " + player.getPoints() + " points.\n");
        //if (player.getIsExpert()==true) {

            System.out.println("You spent " + player.getTotalTime() + " seconds for answering all of those questions.\n");
            System.out.println("Your best answering time was: " + player.getAnsweringTime().stream().filter(time -> time > 0).min(Long::compare).orElse(0L) + " second(s)"); 
            System.out.println("Your worst answering time was: " +player.getAnsweringTime().stream().filter(time -> time > 0) .max(Long::compare).orElse(0L) + " seconds."); 
            System.out.println("The average of your answering times was: " + (double) Math.round(player.getAnsweringTime().stream() .filter(time -> time > 0) .mapToLong(Long::longValue).average() .orElse(0.0)*100)/100 + " seconds.\n");
        //}
        scanner.close();
    }
    
    // Method to display welcome message and instructions
    static void welcomeAndInstructions() {
        System.out.println("\nWelcome to the Quiz game!\n");
        System.out.println("Choose one or both categories.");
        System.out.println("Each category contains 3 questions.");
        System.out.println("Each question has 3 alternatives.");
        System.out.println("Answer by typing 1, 2 or 3.");
        //System.out.println("Each correct answer gives 1 point.");
        System.out.println("Collect as many points as possible!\n");
    }



    // Method to control if the player has entered a valid answer or not
    static int getValidAnswer(Scanner scanner) {

        int playerAnswer = 0;

        do {
            try {
                playerAnswer = scanner.nextInt();

                if (playerAnswer < 1 || playerAnswer > 3) {
                    System.out.println("Invalid answer. Please type 1, 2 or 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        } while (playerAnswer < 1 || playerAnswer > 3);

        return playerAnswer;
    }



    // Method to calculate elapsed time in seconds
    public static long elapsedTimeCalculator(long startTime, long endTime) {

        
        long elapsedTime = (endTime - startTime) / 1_000_000_000;
        
        return elapsedTime;
    }   



    public static int questionIndex=0;
    
    public static void playQuestions(Question[] questions, Player player, Scanner scanner) {

        

        for (Question question : questions) { 

            questionIndex++;
            long startTime = 0;
            long endTime = 0;
            
            if(questionIndex == 1) {
                    System.out.println("\nPlease press Enter when you are ready to start.");
                    scanner.nextLine(); // Consume the newline character
                    scanner.nextLine(); // Wait for the user to press Enter )
            
            } else if(questionIndex < totalQuestions){ // If the player has not answered all the questions in this category, then we will ask if he/she is ready for next question{
                    System.out.println("\nIf you are ready for next question, please press Enter.");
                    scanner.nextLine(); // Consume the newline character
                    scanner.nextLine(); // Wait for the user to press Enter )

            } else if (questionIndex == totalQuestions) { // If the player has answered all the questions in this category, then we will inform him/her that this is the last question in this category
                    System.out.println("\nNext question is your last question\n");
                    //System.out.println(player.getAnsweringTime());
                                
                    }
            
            question.shuffleAnswers();

            System.out.println(question.getQuestionText());

            for (int i = 0; i < question.getAnswers().length; i++) {
                System.out.println((i + 1) + " " + question.getAnswers()[i]);
            }
            startTime = System.nanoTime();
        
            int playerAnswer = getValidAnswer(scanner);
            endTime = System.nanoTime();
            
            player.addTotalTime(elapsedTimeCalculator(startTime, endTime));
            System.out.println("\nYou answered this question in "+ elapsedTimeCalculator(startTime, endTime) +" seconds");
            player.setAnsweringTime(questionIndex, elapsedTimeCalculator(startTime, endTime));

            String selectedAnswer = question.getAnswers()[playerAnswer - 1];
                    
            // If the player answer the question correctly, based on type of player (Begineer or Expert) respective points will be added
            if (question.isCorrect(selectedAnswer)) {
               
              if(player.getIsExpert() == true){ // If the player is an Expert, Here we control Elapsed time and respective points for Expert player

                            player.addPoints(player.scoreCalculator(elapsedTimeCalculator(startTime, endTime)));
                            player.setNumberofCorrectAnswers();
                            /* player.addTotalTime(elapsedTimeCalculator(startTime, endTime));
                            System.out.println("\nYou answered this question in "+ elapsedTimeCalculator(startTime, endTime) +" seconds and therfore you got "+ player.scoreCalculator(elapsedTimeCalculator(startTime, endTime)) +" point(s)!\n");
                            player.setAnsweringTime(questionIndex, elapsedTimeCalculator(startTime, endTime));
                             */
                            System.out.println("Therefore you got "+ player.scoreCalculator(elapsedTimeCalculator(startTime, endTime)) +" point(s)!\n");
                            /* if(questionIndex < questions.length){ // If the player has not answered all the questions in this category, then we will ask if he/she is ready for next question{
                                System.out.println("\nIf you are ready for next question, please press Enter.");
                                scanner.nextLine(); // Consume the newline character
                                scanner.nextLine(); // Wait for the user to press Enter 
                            } else {
                                System.out.println("\nYou have answered all the questions in this category!\n");
                                //System.out.println(player.getAnsweringTime());
                                
                            } */
                            
                // If the player is a Beginner, 1 point will be added for each correct answer          
                } else if(player.getIsExpert() == false){ 
                            
                            player.addPoints(1);
                            player.setNumberofCorrectAnswers();
                            //System.out.println("\nNice! You got one point!\n");
                            System.out.println("Your answer was correct and you got 1 point!\n");
                        }   

            }else {
                        System.out.println("\nYour asnwer was wrong! The correct answer was: " + question.getCorrectAnswer()+ "\n");
                    }
        


        }

    }
    
    }

