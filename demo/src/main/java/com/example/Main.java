package com.example;


import java.util.HashMap;


public class Main {
    public static void main(String[] args) {
       String[] name = {"Dhanush","Bhavaneesh","Abhishek","Kamalan","Kishoth","Dhanush"};
       Unique(name);
    }
    public static void Unique(String a[])
    {
        HashMap<String,Integer> map = new HashMap<>();
        for(String i:a)
        map.put(i,map.getOrDefault(i, 0) + 1);
        for(String key:map.keySet())
        {
            System.out.println(key+" : "+map.get(key));
        }
    } 
    public static int count(String[] a)
    {
        int cnt = 0;
        for(int i = 0;i< a.length ;i++)
        cnt++;
        return cnt;
    }
}