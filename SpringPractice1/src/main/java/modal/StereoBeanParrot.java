package modal;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class StereoBeanParrot {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @PostConstruct
    public void init() {
        this.name = "Kiki";
    }

}
