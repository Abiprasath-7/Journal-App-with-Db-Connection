package Console_Project;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class Journalist extends Person {
    static final Logger log=LogManager.getLogger();
    int totalPosts = 0;
    static List<Journal> journals = new ArrayList<>();

    int journalistId;

    static Connections connection = new Connections();

    static void loadJournalData(){
        try{
            journals = connection.loadAllJournals();
        } catch (Exception e) {
            log.warn("Failed to load journalist data");
        }
    }

    Journalist(String name, String email, String password, int journalistId,int totalPosts) throws SQLException {
        super(name, email, password);
        this.totalPosts = totalPosts;
        this.journalistId = journalistId;
    }

    public Journalist() {
        super("Admin","Admin@gmail.com","Admin@1234");
    }

    public int getJournalistId() {
        return this.journalistId;
    }

    public String getEmail(){
        return email;
    }


    void createJournal(String title, String content, boolean premium) {

        Journal newJournal = new Journal(title, content, this, premium);
        journals.add(newJournal);
        totalPosts++;
        System.out.println("Journal created successfully!!!");
        log.info("Log created");
        int journalId = connection.addJournal(newJournal);
        newJournal.setJournalId(journalId);
    }

    void myJournal(Journalist journalist){
        log.info("User viewed his journal");
        int index =0;
        boolean isAvailable = false;
        for (Journal j : journals) {
            if (j.author.email.equals(journalist.email)){
                journals.get(index).displayJournal();
                isAvailable = true;
            }
            index++;
        }
        if(!isAvailable){
            System.out.println(JournalApp.RED+"You don't write any journal, Write your journal" + JournalApp.RESET);
        }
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

    void editJournal(String title, String content, int id, Journalist journalist) {
        if(journals.isEmpty()){
            journals = connection.loadAllJournals();
        }
        for (Journal j : journals) {
            if (j.getJournalId() == id && j.getAuthor().getEmail().equals(journalist.getEmail())) {
                j.setTitle(title);
                j.setContent(content);
                connection.editJournal(j);
                log.info("Journal edited the journal");
                return;
            }
        }

        System.out.println("Enter the correct journal ID");
    }
    void editTitle(String title, int id, Journalist journalist){
        for (Journal j : journals) {
            if (j.getJournalId() == id && j.getAuthor().getEmail().equals(journalist.getEmail())) {
                j.setTitle(title);
                connection.editTitle(j);
                log.info("Journal edited the journal");
                return;
            }
        }
    }
    void editContent(String content, int id, Journalist journalist){
        for (Journal j : journals) {
            if (j.getJournalId() == id && j.getAuthor().getEmail().equals(journalist.getEmail())) {
                j.setContent(content);
                connection.editContent(j);
                log.info("Journal edited the journal");
                return;
            }
        }
    }



    boolean checkJournalId(int journalId,Journalist journalist){
        boolean isFound = false;
        for(Journal j : Journalist.journals){
            if(j.journalId == journalId && j.author.journalistId == journalist.journalistId) {
                isFound = true;
            }
        }
        return isFound;
    }

    void deleteJournal(int id , Journalist journalist) {
        if(journals.isEmpty()){
            journals = connection.loadAllJournals();
        }
        int index=0;
        for (Journal j : journals) {
            if (j.getJournalId() == id && j.getAuthor().getEmail().equals(journalist.getEmail())) {
                connection.deleteJournals(id);
                journals.remove(index);
                log.info("Enter the correct value");
                return;
            }
            index++;
        }
        System.out.println("Enter the correct journal ID or you don’t have access.");
    }

    void viewAvailableJournal(){
        for(Journal j : journals){
            if(this.journalistId == j.author.journalistId){
                j.viewJournal();
            }
        }
    }



    void displayAllJournal() {
        log.info("DisplayJournal");
        journals = connection.loadAllJournals();
        for (Journal j : journals) {
                j.displayJournal();
        }
    }
    public void setJournalistId(int journalistId) {
        this.journalistId = journalistId;
    }
}
