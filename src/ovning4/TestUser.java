package ovning4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestUser {


    // Uppgift 3 & 5
    @Test
    public void testGetUserName() {

        //Arrange
        User myUser = new User("IsaHeldenius", "Lösen123");
        String expected = "IsaHeldenius";

        //Act
        String actual = myUser.getUserName();

        //Assert
        assertEquals(expected, actual);
    }

    // Uppgift 6
    @Test
    public void testGetPassword() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        assertEquals("Lösen123", myUser.getPassword());
    }

    // Uppgift 7
    @Test
    public void testChangeUserName() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setUserName("Sofia");
        assertEquals("Sofia", myUser.getUserName());
    }

    // Uppgift 8
    @Test
    public void testChangePasswordLessThan4Character() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setUserName("Isa");
        assertEquals("IsaHeldenius", myUser.getUserName());

    }

    // Uppgift 9
    @Test
    public void testLessThan4Character() {

        //Arrange
        User myUser = new User("Isa", "Lösen123");
        Boolean expected = false;

        //Act
        String userName = myUser.getUserName();
        Boolean actual = myUser.check(userName);

        //Assert
        assertEquals(expected, actual);

    }

    // Uppgift 9
    @Test
    public void testAtLeast4Character() {

        //Arrange
        User myUser = new User("IsaHeldenius", "Lösen123");
        Boolean expected = true;

        //Act
        String userName = myUser.getUserName();
        boolean actual = myUser.check(userName);

        //Assert
        assertEquals(expected, actual);
    }

    // Uppgift 10
    @Test
    public void testChangePasswordLessThan7CharAndMax20Char() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setPassword("Lösenordet!");
        assertEquals("Lösenordet!", myUser.getPassword());
    }

    // Uppgift 10
    @Test
    public void testChangePasswordLessThan7Char() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setPassword("Kort");
        assertEquals("Lösen123", myUser.getPassword());
    }

    // Uppgift 10
    @Test
    public void testChangePasswordMoreThan20Char() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setPassword("Ettväldigtlångtlösenord");
        assertEquals("Lösen123", myUser.getPassword());
    }

    // Uppgift 11
    @Test
    public void testTypeOfUser() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        assertEquals("normal", myUser.getTypeOfUser());
    }

    // Uppgift 12 & 13
    @Test
    public void testChangeTypeOfUserValid() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setTypeOfUser("admin");
        assertEquals("admin", myUser.getTypeOfUser());
        myUser.setTypeOfUser("super");
        assertEquals("super", myUser.getTypeOfUser());
        myUser.setTypeOfUser("normal");
        assertEquals("normal", myUser.getTypeOfUser());
    }

    // Uppgift 13
    @Test
    public void testChangeTypeOfUserInValid() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setTypeOfUser("hund");
        assertEquals("normal", myUser.getTypeOfUser());
    }

    // Uppgift 14
    @Test
    public void testPasswordAtLeast1Special() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setPassword("Lösen1234#");
        assertEquals("Lösen1234#", myUser.getPassword());
    }

    // Uppgift 17
    @Test
    public void testLoggIn20Times() {
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.setTimesLoggedIn(20);
        assertEquals("gold member", myUser.getTypeOfUser());
    }

    // Uppgift 18
    @Test
    public void testWithdrawalValid(){
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.withdrawalSolidus(2);
        assertEquals(3, myUser.getSolidusValue());
    }

    @Test
    public void testWithdrawalInValid(){
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.withdrawalSolidus(6);
        assertEquals(5, myUser.getSolidusValue());
    }

    @Test
    public void testAddOneEmail(){
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.addEmail("isa@hotmail.com");
        assertEquals("isa@hotmail.com", myUser.getEmail(0));
    }

    @Test
    public void testAddTreeEmail(){
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.addEmail("isa@hotmail.com");
        myUser.addEmail("erik@hotmail.com");
        myUser.addEmail("nina@hotmail.com");
        assertEquals("nina@hotmail.com", myUser.getEmail(2));
    }

    @Test
    public void testAddFiveEmail(){
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.addEmail("isa@hotmail.com");
        myUser.addEmail("erik@hotmail.com");
        myUser.addEmail("nina@hotmail.com");
        myUser.addEmail("bo@hotmail.com");
        myUser.addEmail("maya@hotmail.com");
        assertEquals("maya@hotmail.com", myUser.getEmail(0));
    }

    @Test
    public void testAddSameEmail(){
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.addEmail("isa@hotmail.com");
        myUser.addEmail("isa@hotmail.com");
        assertEquals(null, myUser.getEmail(1));
    }

    @Test
    public void testRemoveEmail(){
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.addEmail("isa@hotmail.com");
        myUser.removeEmail("isa@hotmail.com");
        assertEquals(null, myUser.getEmail(0));
    }

    @Test
    public void testGetNumberEmail(){
        User myUser = new User("IsaHeldenius", "Lösen123");
        myUser.addEmail("isa@hotmail.com");
        myUser.addEmail("erik@hotmail.com");
        myUser.addEmail("nina@hotmail.com");
        assertEquals(3,myUser.getNumberEmail());
    }





}
