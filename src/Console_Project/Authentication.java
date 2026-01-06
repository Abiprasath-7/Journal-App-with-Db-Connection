package Console_Project;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;


public class Authentication {
    Scanner input = new Scanner(System.in);
    Logger log = LogManager.getLogger();

    boolean validation(String mailId, String userPass) {

        if (!(mailId.endsWith(".com") || mailId.endsWith(".in")) || !mailId.contains("@") || mailId.startsWith("@")) {
            System.out.println(JournalApp.RED + " ===== Enter a correct Mail ID ===== " + JournalApp.RESET);
            log.warn("User entered the wrong mailId");
            return false;
        }
        
        if (userPass.length() < 8) {
            System.out.println(JournalApp.RED + " ===== Password must be at least 8 characters ======" + JournalApp.RESET);
            log.warn("User entered the wrong Password");
            return false;
        }

        return true;
    }



    String signup(int option,Scanner sc) {
        try {

            boolean isJournalist = (option == 1);

            try {
                System.out.print("\nEnter the user name: ");
                String userName = input.nextLine();

                System.out.print("Enter the Email id: ");
                String mailId = input.nextLine().trim();
                log.info("User Entered mail "+ mailId);
                System.out.print("Enter the Password: ");
                String userPass = input.nextLine();

                boolean isPremium = false;

                if (!isJournalist) {
                    while(true){
                        System.out.print("you want to be a premium user(y or n): ");
                        char premium = input.next().charAt(0);
                        input.nextLine();
                        if(premium == 'y' || premium == 'Y'){
                            System.out.print("Enter the subscription amount 100: ");
                            int amount = sc.nextInt();
                            if(amount == 100){
                                isPremium = true;
                                break;
                            }
                            else{
                                System.out.println("Enter the correct Amount");
                            }
                        }else{
                            break;
                        }
                    }

                }

                if (!validation(mailId, userPass)){
                    return "";
                }

                int ascii = 0;
                int key = 7;
                String resEncrypt = "";
                for (int i = 0; i < userPass.length(); i++) {
                    ascii = (int) (userPass.charAt(i));
                    resEncrypt += (char) (ascii + key);
                }


                try {
                    System.out.println(
                            JournalApp.GREEN + " ======= Data registered successfully ===== " + JournalApp.RESET);

                    Connections connection = new Connections();

                    connection.insertData(userName,mailId,resEncrypt,isPremium);

                    if(isJournalist){
                        int journalistId = connection.insertJournalistData(mailId);
                        return userName + "," + mailId + "," + resEncrypt + "," + journalistId +","+ 0;
                    }
                    return userName + "," + mailId + "," + resEncrypt + "," + isPremium;
                }
                catch ( Exception e) {
                    e.getMessage();
                    return "";
                }

            }
            catch (Exception e) {
                log.warn("Validation failed");
                return "";
            }


        } catch (Exception e) {
            e.getMessage();
            log.warn("Validation failed");
            return "";
        }
    }

    String signIn(int option) {
        boolean isJournalist = (option == 1);
        String mailId;
        String userPass;


        try {
            System.out.print("\nEnter your Email ID: ");
            mailId = input.nextLine().trim();
            System.out.print("Enter your password: ");
            userPass = input.nextLine().trim();
            if (!validation(mailId, userPass)){
                log.warn("Sign in fails");
                return "";
            }
            int ascii = 0;
            int key = 7;
            String resEncrypt = "";

            for (int i = 0; i < userPass.length(); i++) {
                ascii = (int) (userPass.charAt(i));
                resEncrypt += (char) (ascii + key);
            }
            Connections connection = new Connections();
            if(isJournalist){
                String res = connection.getJournalistData(mailId,resEncrypt);
                return res;
            }

            String res = connection.getData(mailId,resEncrypt);
            return res;

        } catch (Exception e) {

                log.warn("failed to sign in");
                return "";
            }
        }
    }

