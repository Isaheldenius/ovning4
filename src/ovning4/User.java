package ovning4;

public class User {
    private String userName, password;
    private String typeOfUser = "normal";
    private int loggedIn;
    private int solidus = 5;
    private String[] email = new String[4];
    int emailIndex = 0;


    public User(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    // Uppgift 3 & 5
    public String getUserName() {
        return userName;
    }

    // Uppgift 6
    public String getPassword() {
        return password;
    }

    // Uppgift 7 & 8
    public void setUserName(String userName) {
        if (userName.length() >= 4)
            this.userName = userName;
    }

    // Uppgift 9
    public boolean check(String userName) {
        if (userName.length() < 4)
            return false;
        this.userName = userName;
        return true;
    }

    // Uppgift 10 & 14
    public void setPassword(String password) {
        if (password.length() >= 7 && password.length() <= 20) {
            boolean specialChar = false;
            boolean lowerChar = false;
            boolean upperChar = false;
            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (password.contains("!") || password.contains("$") ||
                        password.contains("#") || password.contains("&"))
                    specialChar = true;
                if (Character.isLowerCase(c))
                    lowerChar = true;
                if (Character.isUpperCase(c))
                    upperChar = true;
            }
            if (specialChar && lowerChar && upperChar)
                this.password = password;
        }
    }

    // Uppgift 11
    public String getTypeOfUser() {
        return typeOfUser;
    }

    // Uppgift 12, 13 & 16
    public void setTypeOfUser(String typeOfUser) {
        if (typeOfUser.equals("normal") ||
                typeOfUser.equals("admin") ||
                typeOfUser.equals("super") ||
                typeOfUser.equals("gold member"))
            this.typeOfUser = typeOfUser;
    }

    // Uppgift 17
    public void setTimesLoggedIn(int timesLoggedIn) {
        this.loggedIn = timesLoggedIn;
        if (timesLoggedIn >= 20) {
            typeOfUser = "gold member";
            solidus += 20;
        }
    }

    public int getSolidusValue() {
        return solidus;
    }

    public void withdrawalSolidus(int withdraw) {
        if (withdraw <= solidus)
            solidus -= withdraw;
    }

    public void addEmail(String mail) {
        for (int i = 0; i < email.length; i++)
            if (mail.equals(email[i])) return;
        if (mail.contains("@")) {
            email[emailIndex] = mail;
            emailIndex = (emailIndex + 1) % 4;
        }
    }

    public String getEmail(int emailIndex) {
        return email[emailIndex];
    }

    public void removeEmail(String mail) {
        for (int i = 0; i < email.length; i++)
            if (mail.equals(email[i])) email[i] = null;
    }

    public int getNumberEmail() {
        int count = 0;
        for (int i = 0; i < email.length; i++) {
            if (email[i] != null) {
                count++;
            }
        }
        return count;
    }
}
