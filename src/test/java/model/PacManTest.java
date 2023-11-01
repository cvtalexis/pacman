package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;

public class PacManTest {

    @Test
    @DisplayName("First test")
    void PacManTest1(){
        // code to test wether the methodes in pacmanController are working
        
        System.out.println("Hello Wordl");
        assertEquals(0,0); // should be false, should not pass test.
    }

    @Test
    @DisplayName("Pacman getEnergized() returns correct type")
    void pacmanInit(){
        var result = main.java.model.PacMan.isEnergized();
        assertEquals(false,result);
    }
    
}
