package main.java;

import config.ProjectConfig;
import modal.Parrot;
import modal.StereoBeanParrot;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        var context =
                new AnnotationConfigApplicationContext(ProjectConfig.class);
        StereoBeanParrot stereoParrot = context.getBean(StereoBeanParrot.class);
        System.out.println(stereoParrot);
        System.out.println(stereoParrot.getName());

//        Parrot parrot = context.getBean("lila",Parrot.class);
//        System.out.println(parrot.getName());
//
//        String hello = context.getBean(String.class);
//        System.out.println(hello);
//
//        int ten = context.getBean(Integer.class);
//        System.out.println(ten);
    }
}