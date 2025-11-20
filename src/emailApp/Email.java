package emailApp;

import java.util.Scanner;

public class Email {
    //encapsulation
    private String frirstName;
    private String lastName;
    private String password;
    private String department;
    private String email;
    private int mailBoxCapacity = 500;
    private int defaultPasswordLength = 10;
    private String alternateEmail;
    private String companySuffix = "aeroX.com";

    //constructor to receive the first name and lastname
    public Email(String frirstName, String lastName) {
        this.frirstName = frirstName;
        this.lastName = lastName;

        //call e method asking for the department - return the department
        this.department = setDepartment();

        //call a method that returns a random pw
        this.password = randomPW(defaultPasswordLength);
        System.out.println("Your password is: " + this.password);

        //combine element to generate email
        email = frirstName.toLowerCase() +"." + lastName.toLowerCase() + "@" + department + "." + companySuffix;
    }

    //ask for the department
    private String setDepartment(){
        System.out.print("New Worker: " + frirstName + ". Department Codes:\n1 for Sales\n2 for Development\n3 for Accounting\n0 for none\nEnter department code : ");
        Scanner sc = new Scanner(System.in);
        int department = sc.nextInt();
        if(department == 1){
            return "sales";
        }
        else if(department == 2){
            return "dev";
        }
        else if(department == 3){
            return "acc";
        }
        else if (department == 0){
            return "none";
        }
        else {
            System.out.println("Invalid code!");
            System.exit(0);    //stops program immediately
            return "";
        }
    }

    //generate random pw

    private String randomPW(int length){
        String pwSet = "ABCDEFGHIJKLMNOPQRSTUVXYZ123456789!@#$%";
        char [] pw = new char[length];

        for (int i=0;i<length;i++){
            int rand = (int) (Math.random() * pwSet.length());
            pw[i] = pwSet.charAt(rand);
        }
        return new String(pw);
    }

    //set the mailbox capacity
    public void setMailBoxCapacity(int capacity){
        this.mailBoxCapacity = capacity;
    }

    //set the alternate email

    public void setAlternateEmail(String altemail) {
        this.alternateEmail = altemail;
    }

    //change the pw
    public void changePassword(String password) {
        this.password = password;
    }

    public int getMailBoxCapacity() {
        return mailBoxCapacity;
    }

    public String getalternateEmail() {
        return alternateEmail;
    }

    public String getPassword() {
        return password;
    }

    public String showInformation() {
        return "DISPLAY NAME: " + this.frirstName + " " + this.lastName +
                "\nCOMPANY EMAIL: " + email +
                "\nMAILBOX CAPACITY: " + mailBoxCapacity + "mb";
    }

}
