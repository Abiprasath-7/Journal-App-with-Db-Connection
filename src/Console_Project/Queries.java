package Console_Project;

public class Queries {
//    Queries(){}

    static String  insertUserData= "INSERT INTO User (username, emailId, password,isPremiumUser) VALUES (?, ?, ?,?)";
    static String getUserEmail = "SELECT userId from User where emailId = (?)";
    static String getUser = "SELECT * FROM User WHERE emailId = ? AND password = ?";
    static String getJrId = "SELECT JournalistId, numberOfJournals FROM Journalist WHERE UserId = ?";
    static String insertJournalist = "INSERT INTO Journalist(numberOfJournals,userId) VALUES(?,?)";
    static String addQuery = "INSERT INTO Journals (title, description, numberOfLikes, numberOfComments, isPremium, journalistId) VALUES (?, ?, ?, ?, ?, ?)";
    static String loadJournals = "SELECT j.*, u.emailId, u.username FROM Journals j JOIN Journalist jr ON j.journalistId = jr.JournalistId JOIN User u ON jr.userId = u.userId";
    static String updateQuery = " UPDATE Journals SET title = ?, description =? WHERE journalId = ?";
    static String updateNumberOfJournals = "UPDATE Journalist SET numberOfJournals  = numberOfJournals  + 1 WHERE journalistId = ?";
    static String deleteQuery = "DELETE FROM Journals WHERE journalId = ?";
    static String checkSavedQuery = "SELECT COUNT(*) FROM SavedJournals WHERE userId = ? AND journalId = ?";
    static String saveJournalQuery = "INSERT INTO SavedJournals(UserId,JournalId) values (?,?)";
    static String favJournalQuery = "SELECT j.*, u.emailId, u.username FROM SavedJournals s JOIN Journals j ON s.journalId = j.journalId JOIN Journalist jr ON j.journalistId = jr.JournalistId JOIN User u ON jr.userId = u.UserId WHERE s.userId = ?";
//    static String favJournalQuery = "";
    static String updatePremium = "UPDATE User set isPremiumUser = ? where UserId = ?";
    static String checkLikedQuery = "SELECT userId FROM LikedJournals WHERE userId = ? AND journalId = ?";
    static String likeJournalQuery = "INSERT INTO LikedJournals(UserId,JournalId) values (?,?)";
    static String updateLikesQuery = "UPDATE Journals SET numberOfLikes = numberOfLikes + 1 WHERE journalId = ?";
    static String getJournalQuery = "SELECT j.*, u.emailId, u.username FROM LikedJournals l JOIN Journals j ON l.journalId = j.journalId JOIN Journalist jr ON j.journalistId = jr.JournalistId JOIN User u ON jr.userId = u.UserId WHERE l.userId = ?";
    static String CommentJournalQuery = "INSERT INTO CommentedJournals(UserId,JournalId,Comments) values (?,?,?)";
    static String updateCommentQuery  = "UPDATE Journals SET numberOfComments = numberOfComments + 1 WHERE journalId = ?";
    static String getComment = "SELECT u.Username, c.Comments FROM CommentedJournals c JOIN User u ON c.UserId = u.UserId WHERE c.JournalId = ?";
    static String updateTitle = "UPDATE Journals SET title = ? WHERE journalId = ? ";
    static String updateContent = "UPDATE Journals SET description = ? WHERE journalId = ? ";
}