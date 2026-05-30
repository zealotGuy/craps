import java.util.Scanner;
public class craps {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to Street Craps!");
        System.out.println("Press Enter to roll your dice...");
        scan.nextLine();
        int dice1 = (int)(Math.random() * 6) + 1;
        int dice2 = (int)(Math.random() * 6) + 1;
        int total = dice1 + dice2;
        System.out.println("you rolled:");
       
        if (dice1 == 1) {
            System.out.println("---------");
            System.out.println("|       |");
            System.out.println("|   o   |");
            System.out.println("|       |");
            System.out.println("---------");
        }
        if (dice1 == 2) {
            System.out.println("---------");
            System.out.println("| o     |");
            System.out.println("|       |");
            System.out.println("|     o |");
            System.out.println("---------");
        }
        if (dice1 == 3) {
            System.out.println("---------");
            System.out.println("| o     |");
            System.out.println("|   o   |");
            System.out.println("|     o |");
            System.out.println("---------");
        }
        if (dice1 == 4) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("|       |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }
        if (dice1 == 5) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("|   o   |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }
        if (dice1 == 6) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }

        if (dice2 == 1) {
            System.out.println("---------");
            System.out.println("|       |");
            System.out.println("|   o   |");
            System.out.println("|       |");
            System.out.println("---------");
        }
        if (dice2 == 2) {
            System.out.println("---------");
            System.out.println("| o     |");
            System.out.println("|       |");
            System.out.println("|     o |");
            System.out.println("---------");
        }
        if (dice2 == 3) {
            System.out.println("---------");
            System.out.println("| o     |");
            System.out.println("|   o   |");
            System.out.println("|     o |");
            System.out.println("---------");
        }
        if (dice2 == 4) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("|       |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }
        if (dice2 == 5) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("|   o   |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }
        if (dice2 == 6) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }

        System.out.println("total: " + total);

        System.out.println("the computer rolls:");
        int comp1 = (int)(Math.random() * 6) + 1;
        int comp2 = (int)(Math.random() * 6) + 1;
        int compTotal = comp1 + comp2;

        if (comp1 == 1) {
            System.out.println("---------");
            System.out.println("|       |");
            System.out.println("|   o   |");
            System.out.println("|       |");
            System.out.println("---------");
        }
        if (comp1 == 2) {
            System.out.println("---------");
            System.out.println("| o     |");
            System.out.println("|       |");
            System.out.println("|     o |");
            System.out.println("---------");
        }
        if (comp1 == 3) {
            System.out.println("---------");
            System.out.println("| o     |");
            System.out.println("|   o   |");
            System.out.println("|     o |");
            System.out.println("---------");
        }
        if (comp1 == 4) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("|       |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }
        if (comp1 == 5) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("|   o   |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }
        if (comp1 == 6) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }

        if (comp2 == 1) {
            System.out.println("---------");
            System.out.println("|       |");
            System.out.println("|   o   |");
            System.out.println("|       |");
            System.out.println("---------");
        }
        if (comp2 == 2) {
            System.out.println("---------");
            System.out.println("| o     |");
            System.out.println("|       |");
            System.out.println("|     o |");
            System.out.println("---------");
        }
        if (comp2 == 3) {
            System.out.println("---------");
            System.out.println("| o     |");
            System.out.println("|   o   |");
            System.out.println("|     o |");
            System.out.println("---------");
        }
        if (comp2 == 4) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("|       |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }
        if (comp2 == 5) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("|   o   |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }
        if (comp2 == 6) {
            System.out.println("---------");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("---------");
        }

        System.out.println("computer's total: " + compTotal);
        boolean doneP = false;
        boolean doneC = false;
        int pointP = 0;
        int pointC = 0;
        if (total == 7 || total == 11) {
            System.out.println("congratulations  you win!");
            doneP = true;
        } 
        else if (total == 2 || total == 3 || total == 12) {
            System.out.println("awww man you lose ):");
            doneP = true;
        } 
        else {
            pointP = total;
            System.out.println("points: " + pointP);
        }
        if (compTotal == 7 || compTotal == 11) {
            System.out.println("wow computer won first try");
            doneC = true;
        } 
        else if (compTotal == 2 || compTotal == 3 || compTotal == 12) {
            System.out.println("whoops computer lost first try");
            doneC = true;
        } 
        else {
            pointC = compTotal;
            System.out.println("computer points: " + pointC);
        }
        while (!doneP || !doneC) {
            System.out.println("roll again (press enter)");
            scan.nextLine();
            if (!doneP) {
                dice1 = (int)(Math.random() * 6) + 1;
                dice2 = (int)(Math.random() * 6) + 1;
                total = dice1 + dice2;
                System.out.println("you rolled: " + total);
                if (total == pointP) {
                    System.out.println("wowee you won"); 
                    doneP = true;
                } 
                else if (total == 7) {
                    System.out.println(" you rolled a 7 and lost");
                    doneP = true;
                }
            }
            if (!doneC) {
                comp1 = (int)(Math.random() * 6) + 1;
                comp2 = (int)(Math.random() * 6) + 1;
                compTotal = comp1 + comp2;
                System.out.println("the computer rolled " + compTotal);
                if (compTotal == pointC) {
                    System.out.println("computer wins");
                    doneC = true;
                } 
                else if (compTotal == 7) {
                    System.out.println("computer got a 7 and lost");
                    doneC = true;
                }
            }
            if (doneP || doneC) {
                break;
            }
        }
        System.out.println("game over");
        scan.close();
    }
}
