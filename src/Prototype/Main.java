package Prototype;

interface EmailTemplate extends Cloneable{
    Main clone() ; // this is deep copy
    void setContent(String content) ;
    void send(String to) ;
}

public class Main {
    public static void main(String [] args){

    }
}
