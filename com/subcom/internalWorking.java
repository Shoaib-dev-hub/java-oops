package com.subcom;

public class internalWorking {
    String name;
    internalWorking(String name){
       this.name=name;
    }

    @Override
    public String toString(){
        return name;
    }

    public static void main(String[] args) {
        // System.out.println("Hello world!");
        internalWorking obj=new internalWorking("Shoaib");
        System.out.println(obj);
    }
}
