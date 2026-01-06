
package Console_Project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Connections {

    DataBaseConnection dbconnection = DataBaseConnection.getInstant();
    Connection con= dbconnection.getConnection();
    PreparedStatement ps = null;
    Logger log = LogManager.getLogger();
    public void insertData(String username, String email, String password,boolean isPremiumUser) {
        try {
            ps = con.prepareStatement(Queries.insertUserData);
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setBoolean(4, isPremiumUser);
            ps.executeUpdate();
            log.info("added userData to the DB");

        } catch (SQLException e) {
            log.warn("Failed to insert user data in DB");
        }
    }

    public int insertJournalistData(String mailId) {
        try {
            ps = con.prepareStatement(Queries.getUserEmail);
            ps.setString(1,mailId);
            ResultSet rs = ps.executeQuery();
            log.info("Get email from the userDB");
            int journalistId = 0;
            while (rs.next()){
                int userId = rs.getInt("userId");

                PreparedStatement ps2 = con.prepareStatement(Queries.insertJournalist);
                ps2.setInt(1,0);
                ps2.setInt(2,userId);

                PreparedStatement ps3 =  con.prepareStatement(Queries.getJrId);
                ps3.setInt(1,userId);

                ResultSet rs3 =  ps3.executeQuery();
                if(rs3.next()){
                    journalistId = rs3.getInt("JournalistId");
                }

                log.info("Value added to the Journalist table");
                ps2.close();
                return journalistId;
            }

        } catch (SQLException e) {
            log.warn("Failed to insert the value in journalist table");
        }
        return 0;
    }

    public String getData(String mailId, String password) {
        try {

            ps = con.prepareStatement(Queries.getUser);
            ps.setString(1, mailId);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            log.info("Get user data from the user table");
            while(rs.next()) {
                int userId = rs.getInt("UserId");
                String userName = rs.getString("username");
                String emailId = rs.getString("emailId");
                String userPassword = rs.getString("password");
                boolean isPremiumUser = rs.getBoolean("isPremiumUser");
                return  userName+","+emailId+","+userPassword+","+userId+","+isPremiumUser;
            }
        } catch (SQLException e) {
            log.info("Failed to get user data");
        }
        return "";
    }

    public String getJournalistData(String mailId, String password) {
        try {
            ps = con.prepareStatement(Queries.getUser);
            ps.setString(1, mailId);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            log.info("Get journalist dats from the Journalist db");
            while(rs.next()) {
                int userId = rs.getInt("UserId");
                String userName = rs.getString("username");
                String emailId = rs.getString("emailId");
                String userPassword = rs.getString("password");

                PreparedStatement ps2 = con.prepareStatement(Queries.getJrId);
                ps2.setInt(1,userId);

                ResultSet rs2 = ps2.executeQuery();
                log.info("Get journalist data from the db");
                int journalistId = 0;
                int numberOfJournals =0;
                if (rs2.next()) {
                    journalistId = rs2.getInt("JournalistId");
                    numberOfJournals = rs2.getInt("numberOfJournals");
                    return  userName+","+emailId+","+userPassword+","+journalistId+","+numberOfJournals;
                }
                return "";
            }

        } catch (SQLException e) {
            log.warn("Failed to load data from the journalist");
        }
        return "";
    }

    public int addJournal(Journal journal) {
        int journalId = 0;
        try {
            ps = con.prepareStatement(Queries.addQuery, Statement.RETURN_GENERATED_KEYS);
            String title = journal.getTitle();
            String content = journal.getContent();
            boolean isPremium = journal.isPremium();
            int journalistId = journal.getAuthor().getJournalistId();
            ps.setString(1,title );
            ps.setString(2, content);
            ps.setInt(3, 0);
            ps.setInt(4, 0);
            ps.setBoolean(5, isPremium);
            ps.setInt(6, journalistId);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            while(rs.next()){
                journalId = rs.getInt(1);
            }
            rs.close();

            log.info("add journal to the db");

            PreparedStatement ps2 = con.prepareStatement(Queries.updateNumberOfJournals);
            ps2.setInt(1,journal.getAuthor().getJournalistId());
            ps2.executeUpdate();


        } catch (SQLException e) {
            log.warn("Failed to add journal to the database");
        }
        return journalId;
    }


    public List<Journal> loadAllJournals() {
        List<Journal> journals = new ArrayList<>();
        try {
            ps = con.prepareStatement(Queries.loadJournals);
            ResultSet rs = ps.executeQuery();
            log.info("get data from the journal");
            while (rs.next()) {
                Journal journal = new Journal();
                journal.setJournalId(rs.getInt("journalId"));
                journal.setTitle(rs.getString("title"));
                journal.setContent(rs.getString("description"));
                journal.setPremium(rs.getBoolean("isPremium"));
                journal.setNumberOfLikes(rs.getInt("numberOfLikes"));
                journal.setNumberOfComments(rs.getInt("numberOfComments"));

                Journalist journalist = new Journalist();
                journalist.setJournalistId(rs.getInt("journalistId"));
                journalist.setEmail(rs.getString("emailId"));
                journalist.setName(rs.getString("username"));

                journal.setAuthor(journalist);

                journals.add(journal);
            }
            rs.close();
        } catch (SQLException e) {
            log.warn("Failed to get journal");
        }
        return journals;
    }

    public void editJournal(Journal journal) {
        try {
            ps = con.prepareStatement(Queries.updateQuery);
            ps.setString(1, journal.getTitle());
            ps.setString(2, journal.getContent());
            ps.setInt(3, journal.getJournalId());
            ps.executeUpdate();
            log.info("Update data from the journal");
        } catch (SQLException e) {
            log.warn("failed to update journal");
        }
    }

    public void editTitle(Journal journal){
        try {
            ps = con.prepareStatement(Queries.updateTitle);
            ps.setString(1,journal.getTitle());
            ps.setInt(2,journal.getJournalId());
            ps.executeUpdate();
        } catch (SQLException e) {
            log.warn("Failed to edit journal title");
        }
    }
    public void editContent(Journal journal){
        try {
            ps = con.prepareStatement(Queries.updateContent);
            ps.setString(1,journal.getContent());
            ps.setInt(2,journal.getJournalId());
            ps.executeUpdate();
        } catch (SQLException e) {
            log.warn("Failed to edit journal Content");
        }
    }

    public void deleteJournals(int id)  {
        try {
            ps = con.prepareStatement(Queries.deleteQuery);
            ps.setInt(1,id);
            ps.executeUpdate();
            log.info("delete journal from the db");
        } catch (SQLException e) {
            log.warn("Failed to delete data from the db");
            throw new RuntimeException(e);
        }

    }

    public void addSaveJournals(int userId,int journalId){
        try {
            ps = con.prepareStatement(Queries.checkSavedQuery);
            ps.setInt(1, userId);
            ps.setInt(2, journalId);
            ResultSet rs = ps.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("You Already saved this journal!");
                log.warn("user try to save same journal twice");
                return;
            }

            ps = con.prepareStatement(Queries.saveJournalQuery);
            ps.setInt(1,userId);
            ps.setInt(2,journalId);
            ps.executeUpdate();
            System.out.println("Journal Added to favourites!!");
            log.info("add journal to the saved journal");
        } catch (SQLException e) {
            log.warn("Failed to add the data");

        }
    }

    public List<Journal> loadFavJournals(int userId) {
        List<Journal> favJournal = new ArrayList<>();
        try {
            ps = con.prepareStatement(Queries.favJournalQuery);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            log.info("Get fav Journals");
            while (rs.next()) {
                Journal journal = new Journal();
                journal.setJournalId(rs.getInt("journalId"));
                journal.setTitle(rs.getString("title"));
                journal.setContent(rs.getString("description"));
                journal.setNumberOfLikes(rs.getInt("numberOfLikes"));
                journal.setNumberOfComments(rs.getInt("numberOfComments"));
                journal.setPremium(rs.getBoolean("isPremium"));

                Journalist journalist = new Journalist();
                journalist.setEmail(rs.getString("emailId"));
                journalist.setName(rs.getString("username"));

                journal.setAuthor(journalist);
                favJournal.add(journal);
            }
        } catch (SQLException e) {
            log.warn("Failed to get saved journal");
        }

        return favJournal;
    }

    public void addLikeJournals(int userId,int journalId){
        try {
            ps = con.prepareStatement(Queries.checkLikedQuery);
            ps.setInt(1, userId);
            ps.setInt(2, journalId);
            ResultSet rs = ps.executeQuery();
            log.info("Get liked Journals");

            int userID ;
            if( rs.next()){
                userID = rs.getInt("userId");
                if(userID == userId){
                    System.out.println("you already liked this journal!");
                    log.warn("User tried to like the same journal twice");
                    return;
                }
            }


            ps = con.prepareStatement(Queries.likeJournalQuery);
            ps.setInt(1,userId);
            ps.setInt(2,journalId);

            ps.executeUpdate();
            log.info("insert journal to the liked journal");
            ps = con.prepareStatement(Queries.updateLikesQuery);
            ps.setInt(1, journalId);
            ps.executeUpdate();
            System.out.println("Like added to the journal");

        } catch (SQLException e) {
            log.warn("failed to insert journal to the liked journal");
        }
    }

    public List<Journal> loadLikedJournals(int userId) {
        List<Journal> likedJournal = new ArrayList<>();

        try {
            ps = con.prepareStatement(Queries.getJournalQuery);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            log.info("Get journal from the liked journal");
            while (rs.next()) {
                Journal journal = new Journal();
                journal.setJournalId(rs.getInt("journalId"));
                journal.setTitle(rs.getString("title"));
                journal.setContent(rs.getString("description"));
                journal.setNumberOfLikes(rs.getInt("numberOfLikes"));
                journal.setNumberOfComments(rs.getInt("numberOfComments"));
                journal.setPremium(rs.getBoolean("isPremium"));

                Journalist journalist = new Journalist();
                journalist.setEmail(rs.getString("emailId"));
                journalist.setName(rs.getString("username"));

                journal.setAuthor(journalist);
                likedJournal.add(journal);
            }
        } catch (SQLException e) {
            log.warn("Failed to load the liked journal");
        }

        return likedJournal;
    }

    public void commentedJournal(int userId , int journalId,String comment){
        try {
            ps = con.prepareStatement(Queries.CommentJournalQuery);
            ps.setInt(1,userId);
            ps.setInt(2,journalId);
            ps.setString(3,comment);
            ps.executeUpdate();
            log.info("Add comment to the journal");

            ps = con.prepareStatement(Queries.updateCommentQuery);
            ps.setInt(1,journalId);
            ps.executeQuery();
        } catch (SQLException e) {
            log.warn("Failed to add comments in journals");
        }
    }

    public ArrayList<String> getCommentsForJournal(int journalId) {
        ArrayList<String> comments = new ArrayList<>();
        try {
            ps = con.prepareStatement(Queries.getComment);
            ps.setInt(1, journalId);
            ResultSet rs = ps.executeQuery();
            log.info("Load comments on journals");
            while (rs.next()) {
                String username = rs.getString("Username");
                String comment = rs.getString("Comments");
                comments.add(username + ": " + comment);
            }

        } catch (SQLException e) {
            log.warn("Failed to load journals");
        }

        return comments;
    }

    public void upgradeToPremium(User user) {
        try {
            ps = con.prepareStatement(Queries.updatePremium);
            ps.setBoolean(1,user.getIsPremium());
            ps.setInt(2,user.userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            log.warn("Failed to upgrade premium");
        }
    }
}
