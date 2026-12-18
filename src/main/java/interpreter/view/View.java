package interpreter.view;

import interpreter.controller.Controller;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.repository.IRepository;
import interpreter.repository.Repository;

import java.util.Scanner;

public class View {
    public void menu(){
        Scanner scanner  = new Scanner(System.in);
        while(true){
            System.out.println("\n--- Toy Language Interpreter ---");
            System.out.println("1. Run Example 1: " + Examples.ex1);
            System.out.println("2. Run Example 2: " + Examples.ex2);
            System.out.println("3. Run Example 3: " + Examples.ex3);
            System.out.println("4. Run Example 4: " + Examples.ex4);
            System.out.println("5. Run Example 5: " + Examples.ex5);
            System.out.println("6. Run Example 6: " + Examples.ex6);
            System.out.println("7. Run Example 7: " + Examples.ex7);
            System.out.println("8. Run Example 8: " + Examples.ex8);
            System.out.println("9. Run Example 9: " + Examples.ex9);
            System.out.println("10. Run Example 10: " + Examples.ex10);
            System.out.println("10. Run Example 11: " + Examples.ex11);
            System.out.println("0. Exit");
            System.out.print("Input option: ");

            String option = scanner.nextLine();
            if (option.equals("0")){
                System.out.println("Bye bye");
                break;
            }
            IStmt selectedProgram = switch(option){
                case "1" -> Examples.ex1;
                case "2" -> Examples.ex2;
                case "3" -> Examples.ex3;
                case "4" -> Examples.ex4;
                case "5" -> Examples.ex5;
                case "6" -> Examples.ex6;
                case "7" -> Examples.ex7;
                case "8" -> Examples.ex8;
                case "9" -> Examples.ex9;
                case "10" -> Examples.ex10;
                case "11" -> Examples.ex11;
                default -> null;
            };

            if (selectedProgram == null) {
                System.out.println("Invalid option. Please try again.");
                continue;
            }
            runProgram(selectedProgram);
        }
    }

    private void runProgram(IStmt selectedProgram){
        try{
            //fresh new program state
            PrgState state = PrgState.of(selectedProgram);
            IRepository repo = new Repository(state, "log.txt");
            Controller ctr = new Controller(repo, true);
            ctr.allStep();
        }catch(MyException e){
            System.out.println("Interpreter error: " + e.getMessage());
        }catch(Exception e){
            System.out.println("System error: " + e.getMessage());
        }
    }
}