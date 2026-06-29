package com.deom;
//import java.lang.module.Configuration;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
public class TestCFG {

public static void main(String[] args) {

Configuration cfg = new Configuration();

cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();

System.out.println(sf);
}
}