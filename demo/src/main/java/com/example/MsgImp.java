package com.example;

public class MsgImp implements Messagable {

    @Override
    public void msg1() {
        System.out.println("implements 1");
    }

    @Override
    public void msg2() {
       System.out.println("implements 2");
    }
    @Override
    public void msg3() {
        System.out.println("Overridden msg3");
    }
    public static void main(String[] args) {
        Messagable m = new MsgImp();
        m.msg1();
        m.msg2();
        m.msg3();
    }
    
}
