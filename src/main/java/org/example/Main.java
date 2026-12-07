package org.example;


//import org.example.Repo.StudentRepository;
//import org.example.Serv.StudentService;
import org.example.conf.AppConfig;
//import org.example.controller.StudentController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        var context = new AnnotationConfigApplicationContext(AppConfig.class);
//        StudentController studentController = (StudentController) context.getBean("StudentController");
//        StudentRepository studentRepository = (StudentRepository) context.getBean(StudentRepository.class);
        AccountService accountService = context.getBean(AccountService.class);
        accountService.Processing("12345");
        accountService.ProcessingWithCache("12345");
        accountService.getAccountDetails("12345");
        accountService.getAccountDetails("12345");
    }
}
