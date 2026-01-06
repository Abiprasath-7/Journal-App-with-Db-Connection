package Console_Project;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class User extends Person {
    boolean isPremium;
    ArrayList<Journal> favJournals = new ArrayList<>();
    ArrayList<Journal> likedJournals = new ArrayList<>();
    int userId;
    Connections connection;
    Logger log=LogManager.getLogger();


    ArrayList<User> users = new ArrayList<>();

    User(String name, String email, String password, int userId, boolean isPremium) {
        super(name, email, password);
         this.userId =userId;
        this.isPremium = isPremium;
        connection = new Connections();
    }


    void viewAvailableJournal() {
        System.out.println(JournalApp.BLUE + "===== Available journals =====" + JournalApp.RESET);
        if (Journalist.journals.isEmpty()) {
            System.out.println("No Journals Available!!");
            return;
        }
            for (Journal j : Journalist.journals) {
                if (!j.premium || this.isPremium) {
                    j.displayJournal();
                }
            }
    }

    void upgradeToPremium(){
        this.setIsPremium();
        connection.upgradeToPremium(this);
    }

    public void setIsPremium() {
        this.isPremium = true;
    }
    public boolean getIsPremium() {
        return this.isPremium ;
    }

    void viewJournalDetails(){
        if (Journalist.journals.isEmpty()) {
            System.out.println("No Journals Available!!");
            return;
        }
        for (Journal j : Journalist.journals) {
            if ( !j.premium || this.isPremium) {
                j.viewJournal();
            }
        }
    }

    void addFavourites(int id) {
        int userID = this.userId;
        for(Journal j : Journalist.journals){
            if(j.journalId == id) favJournals.add(j);
        }
        connection.addSaveJournals(userID,id);

        log.info("Add favourites");
    }

    void likeJournal(int id, User user) {
        int userID = user.userId;
        for(Journal j : Journalist.journals){
            if(j.journalId == id) likedJournals.add(j);
        }
        connection.addLikeJournals(userID,id);
        log.info("Add likes");

    }

    void searchJournal(String searchWord) {
        boolean found = false;
        for (Journal j : Journalist.journals) {
            if (j.title.toLowerCase().contains(searchWord.toLowerCase()) || j.content.toLowerCase().contains(searchWord.toLowerCase()) || j.author.name.toLowerCase().contains(searchWord.toLowerCase())) {
                j.displayJournal();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No journals found matching: " + searchWord);
        }
        log.info("Search journals");
    }

    void viewFavourite() {
        System.out.println(JournalApp.BLUE + "===== Favourites Journals =====" + JournalApp.RESET);
        List<Journal> favJournals = connection.loadFavJournals(this.userId);
        if (favJournals.isEmpty()) {
            System.out.println("No favourites added, please add the favourite Journal");
            return;
        }
        for (Journal j : favJournals) {
            j.displayJournal();
        }
        log.info("View journals");
    }
    void viewLikedJournal() {
        System.out.println(JournalApp.BLUE + "===== Liked Journals =====" + JournalApp.RESET);
        List<Journal> likedJournal = connection.loadLikedJournals(this.userId);
        if (likedJournal.isEmpty()) {
            System.out.println("No liked journals");
            return;
        }
        for (Journal j : likedJournal) {
            j.displayJournal();
        }
        log.info("View  liked journals");

    }

    boolean checkJournalId(int journalId){
        boolean isFound = false;
        for(Journal j : Journalist.journals){
            if(j.journalId == journalId){
                isFound = true;
            }
        }
        return isFound;
    }

    void commentOnJournal(int journalId, String comment) {
        int userID = this.userId;
        connection.commentedJournal(userID,journalId,comment);
        System.out.println("Enter the correct Journal Id");
    }

}
