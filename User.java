package project;

public class User {

    private int userId;
    private String userName;
    private String mobileNumber;
    private String address;

    public User(int userId, String userName,
                String mobileNumber, String address) {

        this.userId = userId;
        this.userName = userName;
        this.mobileNumber = mobileNumber;
        this.address = address;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void displayUser() {

        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Address: " + address);
    }
}