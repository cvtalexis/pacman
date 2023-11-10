package main.java.model;

import main.java.config.Cell;
import main.java.geometry.IntCoordinates;
import java.util.Timer;
import main.java.geometry.RealCoordinates;
// import misc.Debug;

import java.util.TimerTask;

/**
 * Implements Pac-Man character using singleton pattern. FIXME: check whether singleton is really a good idea.
 */
public final class PacMan implements Critter {
    private Direction direction = Direction.NONE;
    private Direction nextDirection = Direction.NONE;
    private RealCoordinates pos;
    private static boolean energized;
    private static Timer timer = new Timer("timer", true);


    public PacMan() {
    }

    public static PacMan INSTANCE = new PacMan();
    public String name;
    private PacMan(String name){
        this.name=name;
    }
    
    /** 
     * @param name
     * @return PacMan
     */
    public PacMan getInstance(String name){
        INSTANCE=new PacMan(name);
        return INSTANCE;
    }
    
    public String getName(){return INSTANCE.name;}


    @Override
    public RealCoordinates getPos() {
        return pos;
    }

    @Override
    public double getSpeed() {
        return isEnergized() ? 6 : 4;
    }

    @Override
    public Direction getDirection() {
        return direction;
    }

    public Direction getNextDirection() {
        return nextDirection;
    }

    @Override
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    @Override
    // Storing next move
    public void setNextDirection(Direction nextDirection) {
        this.nextDirection = nextDirection;
    }

    @Override
    public void setPos(RealCoordinates pos) {
        this.pos = pos;
    }

    /**
     *
     * @return whether Pac-Man just ate an energizer
     */
    public static boolean isEnergized() {
        // power pellet lasts for 10 seconds 
        return energized;
    }


    // this function is just if you need it, not currently used I believe
    public static void setEnergized(boolean e){
        energized = e;
    }


    public void update(){ 
        var pacPos = INSTANCE.getPos().round();
        if (!MazeState.getGridState()[pacPos.y()][pacPos.x()] && !MazeState.allPointsCollected()) {
            if (MazeState.getConfig().getCell(new IntCoordinates(pacPos.y(), pacPos.x())).initialContent() == Cell.Content.DOT) {
                MazeState.addScore(1);
            }else if (MazeState.getConfig().getCell(pacPos).initialContent() == Cell.Content.ENERGIZER){
                // make the pacman energized -->
                MazeState.addScore(15);
                PacMan.setEnergized();
            }
            MazeState.getGridState()[pacPos.y()][pacPos.x()] = true;
        }
    }
    private static TimerTask pacmanTimer = new TimerTask() {

                @Override
                public void run() {
                    // Debug.out("started timer");
                    try{
                        for (int i = 0; i < 10; i++){
                            Thread.sleep(1);
                        } setEnergized(false);
                    } catch (InterruptedException e) {
                        System.out.println("ERROR --> the timer for the energizer went wrong , got an intrerruptedException error)");
                    }
                }
            };
    public static void setEnergized() {
        if (!energized){
        setEnergized(true);
        
        timer.schedule(pacmanTimer, 10000);
        // timer's second argument is in milliseconds, s 1000 ms = 1s
       } else{ 
        // Pacman has eaten another energizer before the last one wore off, restarting timer.
            pacmanTimer.cancel();
            timer.schedule(pacmanTimer, 10000);
        };
    }

}
