package Console_Project;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;

class Journal{
    String title;
    String content;
    int likes;
    int numberOfComments;
    Journalist author;
    boolean premium;
    int journalId;
    Connections connection;
    Logger log = LogManager.getLogger();

    {
        connection = new Connections();
    }

    Journal(String title,String content,Journalist author,boolean premium) {
        this.title = title;
        this.content = content;
        this.premium = premium;
        this.author = author;
    }

    Journal(){

    }

    public boolean isPremium() { return premium; }
    public Journalist getAuthor() { return author; }
    String getTitle(){
        return title;
    }

    public void setJournalId(int journalId){
        this.journalId = journalId;
    }
    public int getJournalId(){
        return journalId;
    }

    String getContent(){
        return content;
    }

    void setContent(String content){
        this.content = content;
    }

    void setTitle(String title){
        this.title = title;
    }

    void displayJournal() {
        log.info("Display journals");
        System.out.println(JournalApp.YELLOW +
                "\nJournal Id: " + journalId +
                "\nJournal Title: " + title +
                "\nJournal Content: " + content +
                "\nAuthor: " + author.name +
                "\nLikes: " + likes + JournalApp.RESET
        );

        ArrayList<String> comments = connection.getCommentsForJournal(journalId);

        if (!comments.isEmpty()) {
            System.out.println(JournalApp.YELLOW + "Comments:" + JournalApp.RESET);
            for (String c : comments) {
                System.out.println(c);
            }
        } else {
            System.out.println(JournalApp.YELLOW + "No comments yet" + JournalApp.RESET);
        }
    }

    public void viewJournal(){
        System.out.println(JournalApp.YELLOW +
                "Journal Id: " + journalId +
                " | Journal Title: " + title +
                " | Journal Content: " + content +
                " | Author: " + author.name +
                " | Likes: " + likes + JournalApp.RESET
        );
    }


    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    public void setNumberOfLikes(int numberOfLikes) {
        this.likes = numberOfLikes;
    }

    public void setNumberOfComments(int numberOfComments) {
        this.numberOfComments = numberOfComments;
    }

    public void setAuthor(Journalist journalist) {
        this.author = journalist;
    }
}
