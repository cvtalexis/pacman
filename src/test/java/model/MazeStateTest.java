package model;

import org.junit.jupiter.api.Test;

import main.java.model.MazeState;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import main.java.config.MazeConfig;

public class MazeStateTest{
    MazeState state;
    @BeforeEach
    void startState(){
        state = new MazeState(MazeConfig.originalMaze("maze2"));
    }


    @Test
    void scoreAndLivesUpdates(){
        state.setLives(3);
        assertEquals(MazeState.getLives(), 3);
        assertEquals(state.getScore(), 0);
        state.addScore(5);
        assertEquals(state.getScore(), 5);
    }

    
}
