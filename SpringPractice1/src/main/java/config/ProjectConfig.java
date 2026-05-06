package config;

import modal.Parrot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "modal")
public class ProjectConfig {
    @Bean
    Parrot parrot1() {
        var p = new Parrot();
        p.setName("Shila");
        return p;
    }

    @Bean(name = "lila ")
    Parrot parrot2() {
        var p = new Parrot();
        p.setName("Lila");
        return p;
    }

    @Bean
    Parrot parrot3() {
        var p = new Parrot();
        p.setName("Tila");
        return p;
    }

    @Bean
    String Hello(){
        return "Hello";
    }

    @Bean
    int ten(){
        return 10;
    }
}