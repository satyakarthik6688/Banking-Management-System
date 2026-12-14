package model;

public class Customer {

    private int accountNo;
    private String customerName;
    private String accountType;
    private String mobile;
    private String address;
    private double balance;

    public Customer() {
    }

    public Customer(String customerName, String accountType,
                    String mobile, String address, double balance) {

        this.customerName = customerName;
        this.accountType = accountType;
        this.mobile = mobile;
        this.address = address;
        this.balance = balance;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

