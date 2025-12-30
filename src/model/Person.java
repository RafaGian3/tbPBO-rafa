package model;

public abstract class Person { 
    protected String nama;
    protected String telp;

    //Poin a: penerapan construktor untuk class person
    public Person(String nama, String telp) {
        this.nama = nama;
        this.telp = telp;
    }

    public abstract void displayInfo1();
    public abstract void displayInfo2();

    public boolean validate() {
        return !nama.trim().isEmpty() && !telp.trim().isEmpty();
    }

    public String getNama() {
        return nama;
    }

    public String getTelp() {
        return telp;
    }
}
