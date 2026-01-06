package Console_Project;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class JournalApp {
    static Scanner sc = new Scanner(System.in);
    public static String RESET = "\u001B[0m", RED = "\u001B[31m", GREEN = "\u001B[32m", YELLOW = "\u001B[93m",
            BLUE = "\u001B[34m", CYAN = "\u001B[36m", BOLD = "\u001B[1m", WHITE_BOLD = "\u001B[1;37m",
            BRIGHT_PURPLE = "\u001B[95m";
    static Logger log = LogManager.getLogger();

    public static void main(String[] args) throws SQLException {

        Journalist.loadJournalData();
        Journalist journalist ;
        System.out.println(CYAN + BOLD + "-------------------------------------------------");
        System.out.println("=========== Welcome to ZS Journal App ===========");
        System.out.println("-------------------------------------------------" + RESET);
        log.info("Journal App Started");
        int option;
        int roleOption;
        // Authentication loop
        do {
            while (true) {
                try {
                    log.info("Log in menu Displayed");
                    System.out.println(BRIGHT_PURPLE +
                            "\n╔══════════════════════════════════╗" +
                            "\n║            LOGIN MENU            ║" +
                            "\n╠══════════════════════════════════╣" +
                            "\n║  1. Sign In                      ║" +
                            "\n║  2. Sign Up                      ║" +
                            "\n║  3. Exit                         ║" +
                            "\n╚══════════════════════════════════╝" +
                            RESET
                    );

                    System.out.print(GREEN + "Enter the option: " + RESET);
                    option = sc.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    sc.nextLine();
                    log.warn("User entered the invalid options");
                    System.out.println(YELLOW + " Enter the valid input" + RESET);
                }
            }

            switch (option) {
                case 1:
                    System.out.println(GREEN + "\n ====== Welcome to Signin Page ====== \n" + RESET);
                    log.info("user selected sign in");
                    // signIn
                    do {
                        while (true) {
                            try {
                                System.out.println(BRIGHT_PURPLE +
                                        "\n╔══════════════════════════════════╗" +
                                        "\n║             SIGN In              ║" +
                                        "\n╠══════════════════════════════════╣" +
                                        "\n║  1. Journalist                   ║" +
                                        "\n║  2. User                         ║" +
                                        "\n║  3. Back                         ║" +
                                        "\n╚══════════════════════════════════╝" +
                                        RESET
                                );

                                System.out.print(GREEN + "Enter the option: " + RESET);
                                roleOption = sc.nextInt();
                                break;

                            } catch (InputMismatchException e) {
                                sc.nextLine();
                                log.warn("User entered wrong option");
                                System.out.println(YELLOW + " Enter the valid input\n" + RESET);
                            }
                        }
                        Authentication auth = new Authentication();

                        switch (roleOption) {
                            case 1:

                                String journalistArr = "";
                                journalistArr = auth.signIn(roleOption);
                                if (journalistArr.isEmpty()){
                                    System.out.println(YELLOW + "Entered Email or password is wrong "+RESET);
                                    break;
                                }
                                String[] temp = journalistArr.split(",");
                                journalist = new Journalist(temp[0], temp[1], temp[2],
                                        Integer.parseInt(temp[3]),Integer.parseInt(temp[3]));
//                                log.info(""+);
                                journalistMenu(journalist);
                                roleOption = 3;
                                break;

                            case 2:

                                String userArr = "";
                                userArr = auth.signIn(roleOption);
                                if (userArr.isEmpty()){
                                    System.out.println(YELLOW + "Entered Email or password is wrong "+RESET);
                                    break;
                                }

                                temp = userArr.split(",");
                                boolean isPremium = temp[3].equals("1");
                                User user = new User(temp[0], temp[1], temp[2], Integer.parseInt(temp[3]), isPremium);

                                userMenu(user);
                                roleOption = 3;
                                break;
                            case 3:
                                System.out.println("Thank you..... Exiting!!\n");
                                log.info("User exit");
                                break;
                            default:
                                System.out.println(YELLOW + "Enter the correct Option\n " + RESET);
                                log.warn("User Entered the wrong data");
                                break;
                        }
                    } while (roleOption != 3);

                    break;
                case 2:

                    // signUp
                    do {
                        while (true) {
                            try {
                                System.out.println(BRIGHT_PURPLE +
                                        "\n╔══════════════════════════════════╗" +
                                        "\n║             SIGN UP              ║" +
                                        "\n╠══════════════════════════════════╣" +
                                        "\n║  1. Journalist                   ║" +
                                        "\n║  2. User                         ║" +
                                        "\n║  3. Back                         ║" +
                                        "\n╚══════════════════════════════════╝" +
                                        RESET
                                );

                                System.out.print(GREEN + "Enter the option: " + RESET);
                                roleOption = sc.nextInt();
                                sc.nextLine();
                                break;

                            } catch (InputMismatchException e) {
                                sc.nextLine();
                                System.out.println(YELLOW + " ❌ Enter the valid input\n" + RESET);
                                log.warn("User entered the wrong data");
                            }
                        }
                        Authentication auth = new Authentication();
                        String[] temp;
                        switch (roleOption) {

                            case 1:

                                String journalistArr = "";
                                    journalistArr = auth.signup(roleOption,sc);
                                    if (journalistArr.isEmpty()){
                                        System.out.println(YELLOW + "Entered Email or password is wrong "+RESET);
                                        break;
                                    }
                                temp = journalistArr.split(",");
                                journalist = new Journalist(temp[0], temp[1], temp[2],
                                        Integer.parseInt(temp[3]),Integer.parseInt(temp[4]));
                                log.info("Journalist sign up");
                                journalistMenu(journalist);
                                roleOption = 3;
                                break;
                            case 2:
                                String userArr = "";
                                    userArr = auth.signup(roleOption,sc);
                                    log.info("User sign up");

                                    if (userArr.isEmpty()){
                                        System.out.println(YELLOW + "Entered Email or password is wrong "+RESET);
                                        break;
                                    }
                                
                                temp = userArr.split(",");
                                User user = new User(temp[0], temp[1], temp[2], 0, Boolean.parseBoolean(temp[3]));
                                System.out.println("going to user menu");
                                log.info("going to user menu");
                                userMenu(user);
                                roleOption = 3;
                                break;
                            case 3:
                                System.out.println("Thank you..... Exiting!!");
                                log.info("User back to main menu");
                                break;
                            default:
                                System.out.println(YELLOW + "Enter the correct Option\n " + RESET);
                                break;
                        }
                    } while (roleOption != 3);

                    break;
                case 3:
                    System.out.println("Thank you for visiting..... Exiting!!!\n");
                    log.info("User sign out");
                    break;
                default:
                    System.out.println(YELLOW + "Enter the correct Option\n " + RESET);
                    log.warn("User entered wrong data");
                    break;
            }
        } while (option != 3);

    }

    public static void journalistMenu(Journalist journalist) throws SQLException {
        int option;
        int id;
        String title;
        String content;
        boolean isPremium;

        do {
            while (true) {
                try {
                    System.out.println(BRIGHT_PURPLE+
                            "\n╔══════════════════════════════════════════╗" +
                            "\n║             JOURNALIST MENU              ║" +
                            "\n╠══════════════════════════════════════════╣" +
                            "\n║ 1. Create Journal                        ║" +
                            "\n║ 2. Edit Journal                          ║" +
                            "\n║ 3. Display My Journal                    ║" +
                            "\n║ 4. Display All Journal                   ║" +
                            "\n║ 5. Search Journal                        ║" +
                            "\n║ 6. Remove Journal                        ║" +
                            "\n║ 7. Back                                  ║" +
                            "\n╚══════════════════════════════════════════╝"+RESET
                    );
                    System.out.print("Enter your Option: ");
                    option = sc.nextInt();
                    sc.nextLine();
                    break;

                } catch (InputMismatchException e) {
                    sc.nextLine();
                    log.warn("User entered wrong data");
                    System.out.println(YELLOW + " ❌ Enter the valid input\n" + RESET);
                }
            }

            switch (option) {
                case 1:
                    System.out.print("Enter the title: ");
                    title = sc.nextLine();
                    System.out.print("Enter the Content: ");
                    content = sc.nextLine();
                    System.out.print("Enter the journal is premium or not(y/n): ");
                    char premium = sc.next().charAt(0);
                    isPremium = (premium == 'y' || premium == 'Y');
                    journalist.createJournal(title, content, isPremium);
                    log.trace("Creating a journal");
                    break;
                case 2:
                    journalist.viewAvailableJournal();
                    System.out.print("Enter the id of the journal: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    boolean isFound = journalist.checkJournalId(id,journalist);
                    if(isFound){
                        System.out.println("\n1.Title \n2.content \n3.Both");
                        System.out.print("Enter the option to edit the Journal: ");
                        int editOPtion = sc.nextInt();

                        sc.nextLine();
                        if(editOPtion == 1){
                            System.out.print("Enter the title: ");
                            title = sc.nextLine();
                            journalist.editTitle(title,id,journalist);
                        }
                        else if(editOPtion == 2){
                            System.out.print("Enter the Content: ");
                            content = sc.nextLine();
                            journalist.editContent(content,id,journalist);
                        }
                        else if(editOPtion == 3){
                            System.out.print("Enter the title: ");
                            title = sc.nextLine();
                            System.out.print("Enter the Content: ");
                            content = sc.nextLine();
                            journalist.editJournal(title, content, id, journalist);
                        }
                        else{
                            System.out.println(YELLOW + "Enter the correct Option" + RESET);
                        }

                        log.trace("Editing a journal");
                        break;
                    }
                    System.out.println("Enter the correct Journal id");
                    break;

                case 3:
                    journalist.myJournal(journalist);
                    log.info("View own Journals");
                    break;
                case 4:
                    journalist.displayAllJournal();
                    log.info("View all journals");
                    break;

                case 5:
                    System.out.print("Enter the title or key word of the journal: ");
                    String searchWord = sc.nextLine();
                    journalist.searchJournal(searchWord.toLowerCase());
                    break;
                case 6:
                    journalist.viewAvailableJournal();
                    System.out.print("Enter the id of the journal: ");
                    id = sc.nextInt();
                    journalist.deleteJournal(id,journalist);
                    log.info("Journal removed");
                    break;
                case 7:
                    System.out.println("Thank you!! Exiting....\n");
                    log.info("User Exit");
                    break;
                default:
                    System.out.println(YELLOW + "Enter the correct Option\n " + RESET);
                    break;
            }
        } while (option != 7);
    }

    public static void userMenu(User user) {
        int option;
        int id;

        do {
            while (true) {
                try {
                    System.out.println(BRIGHT_PURPLE+
                            "\n╔══════════════════════════════════════════╗" +
                            "\n║             User MENU                    ║" +
                            "\n╠══════════════════════════════════════════╣" +
                            "\n║ 1. View Available Journals               ║" +
                            "\n║ 2. Add to Favourites                     ║" +
                            "\n║ 3. View Favourites                       ║" +
                            "\n║ 4. Search Journal                        ║" +
                            "\n║ 5. Like Journal                          ║" +
                            "\n║ 6. View Liked Journals                   ║" +
                            "\n║ 7. Comment on Journal                    ║" +
                            "\n║ 8. Upgrade to Premium User               ║" +
                            "\n║ 9. Back                                  ║" +
                            "\n╚══════════════════════════════════════════╝"+RESET
                    );
                    System.out.print("Enter the option: ");
                    option = sc.nextInt();
                    sc.nextLine();
                    break;
                } catch (Exception e) {
                    sc.nextLine();
                    log.warn("User entered the wrong data");
                    System.out.println(YELLOW + " ❌ Enter the valid input\n" + RESET);
                }
            }

            switch (option) {
                case 1:
                    user.viewAvailableJournal();
                    log.info("Diaplay all Journals");
                    break;
                case 2:
                    user.viewJournalDetails();
                    System.out.print("Enter the id of the title: ");
                    id = sc.nextInt();
                    user.addFavourites(id);
                    log.info("User added the favourite journals");
                    break;
                case 3:
                    user.viewFavourite();
                    log.info("User viewed the favourite journals");

                    break;
                case 4:
                    System.out.print("Enter the title or key word of the journal: ");
                    String searchWord = sc.nextLine();
                    user.searchJournal(searchWord.toLowerCase());
                    log.trace("User searched the journals");
                    break;
                case 5:
                    user.viewJournalDetails();
                    System.out.print("Enter the id of the title: ");
                    id = sc.nextInt();
                    user.likeJournal(id,user);
                    log.info("User add the like");
                    break;
                case 6:
                    user.viewLikedJournal();
                    log.info("User views the liked journals");
                    break;
                case 7:
                    user.viewJournalDetails();
                    System.out.print(CYAN+"Enter the id of the title: "+RESET);
                    id = sc.nextInt();
                    sc.nextLine();
                    boolean isFound = user.checkJournalId(id);
                    if(isFound) {
                        System.out.print(CYAN + "Enter the comment of the journal: " + RESET);
                        String comment = sc.nextLine();
                        user.commentOnJournal(id, comment);
                        log.info("User commented on journal");
                    }
                    else{
                        System.out.println(YELLOW + "Enter the correct Journal Id" + RESET);
                    }
                    break;
                case 8:
                    System.out.println(CYAN+"============= Upgrade to Premium ============="+RESET);
                    System.out.print("Enter the subscription amount 100: ");
                    int amount = sc.nextInt();
                    if(amount == 100){
                        user.upgradeToPremium();
                        break;
                    }
                    System.out.println("Enter the correct Amount");
                    break;
                case 9:
                    System.out.println(WHITE_BOLD + "Thank you..... " + RESET);
                    log.info("User back to the main");
                    break;
                default:
                    System.out.println(YELLOW + "Enter the correct Option \n" + RESET);
                    log.warn("Enter the wrong value");
                    break;
            }
        } while (option != 9);
    }
}
