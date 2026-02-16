package com.klu;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {
public static void main(String[] args) {
   ApplicationContext Context =
                new ClassPathXmlApplicationContext("applicationContext.xml");
  Student student = (Student) Context.getBean("student");
        student.display();
    }
}
