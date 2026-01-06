package Console_Project;

public class Person{
    String name;
    String email;
    String password;
    
    Person(String name,String email,String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public void setEmail(String emailId) {
        this.email = emailId;
    }

    public void setName(String username) {
        this.name = username;
    }


}
