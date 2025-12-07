package OOPProjectsv2;

public class AddressBookEntry {

    //personal attributes
    private String name;
    private String address;
    private String sex;
    private int age;

    //personal attributes(2)
    private String birthDate;
    private String civilStatus;
    private String emailAddress;
    private String phoneNo;

    //attributes related to school
    private String course;
    private String block;
    private String idNo;
    private String parentCPNo;

    //empty Contructor
    AddressBookEntry(){

    }

    //Constructor with ony Personal attributes
    AddressBookEntry(String name, String address, String sex, int age){
        this.name = name;
        this.address = address;
        this.sex = sex;
        this.age = age;

    }

    //Constructor with ony Personal attributes 1 and 2
    AddressBookEntry(String name, String address, String sex, int age,
                     String birthDate, String civilStatus, String emailAddress, String phoneNo){
        this.name = name;
        this.address = address;
        this.sex = sex;
        this.age = age;
        this.birthDate = birthDate;
        this.civilStatus = civilStatus;
        this.emailAddress = emailAddress;
        this.phoneNo = phoneNo;

    }


    //Constructor with ony Personal attributes 1,2, and school
    AddressBookEntry(String name, String address, String sex, int age,
                     String birthDate, String civilStatus, String emailAddress, String phoneNo,
                     String course,  String block,  String idNo,  String parentCPNo){
        this.name = name;
        this.address = address;
        this.sex = sex;
        this.age = age;
        this.birthDate = birthDate;
        this.civilStatus = civilStatus;
        this.emailAddress = emailAddress;
        this.phoneNo = phoneNo;
        this.course = course;
        this.block = block;
        this.idNo = idNo;
        this.parentCPNo = parentCPNo;

    }

    //mutators/setters

    void setName(String name){
        this.name = name;
    }
    void setAddress(String address){
        this.address = address;
    }
    void setSex(String sex){
        this.sex = sex;
    }
    void setAge(int age){
        this.age = age;
    }
    void setBirthDate(String birthDate){
        this.birthDate = birthDate;
    }
    void setCivilStatus(String civilStatus){
        this.civilStatus = civilStatus;
    }
    void setEmailAddress(String emailAddress){
        this.emailAddress = emailAddress;
    }
    void setPhoneNo(String phoneNo){
        this.phoneNo = phoneNo;
    }
    void setCourse(String course){
        this.course = course;
    }
    void setBlock(String block){
        this.block = block;
    }
    void setIdNo(String idNo){
        this.idNo = idNo;
    }
    void setParentCPNo(String parentCPNo){
        this.parentCPNo = parentCPNo;
    }

    //accessors/getters

    String getName(){
        return name;
    }
    String getAddress(){
        return address;
    }
    String getSex(){
        return sex;
    }
    int getAge(){
        return age;
    }
    String getBirthDate(){
        return birthDate;
    }
    String getCivilStatus(){
        return civilStatus;
    }
    String getEmailAddress(){
        return emailAddress;
    }
    String getPhoneNo(){
        return phoneNo;
    }
    String getCourse(){
        return course;
    }
    String getBlock(){
        return block;
    }
    String getIdNo(){
        return idNo;
    }
    String getParentCPNo(){
        return parentCPNo;
    }



}
