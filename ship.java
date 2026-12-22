import java.util.*;
/**
 * Class that handles the behavior of the ships.
 * @author Sorena Loghavi.
 */
public class ship {
    /**
     * Hash map to hold the coordinates of each ship and if they have been hit or not.
     */
    private Map<Integer, Map<coordinate, Boolean>> ships = new HashMap<>();
    /**
     * Constructor to setup the Hash Map with each ship as a key.
     */
    public ship(){
        ships.put(2, new HashMap<>());
        ships.put(3, new HashMap<>());
        ships.put(6, new HashMap<>());
        ships.put(4, new HashMap<>());
        ships.put(5, new HashMap<>());
    }
    /**
     * Function that adds a coordinate to a ship.
     * @param key the length of the ship.
     * @param row the row of the coordinate.
     * @param col the column of the coordinate.
     */
    public void addCoordinate(int key, int row, int col){
        coordinate coord = new coordinate(row, col);
        for(int k : ships.keySet()){
            if(k == key){
                ships.get(key).put(coord, false);
            }
        }
    }
    /**
     * Function that changes a coordinate of the ship to being hit.
     * @param key the length of the ship.
     * @param row the row of the coordinate.
     * @param col the column of the coordinate.
     */
    public void shipWasHit(int key, int row, int col){
        coordinate coord = new coordinate(row, col);
        ships.get(key).put(coord, true);
    }
    /**
     * Function that finds the key that holds a coordinate.
     * @param row the row of the coordinate.
     * @param col the column of the coordinate.
     * @return the key that holds the coordinate or -1 if it does not exist.
     */
    public int findKey(int row, int col){
        coordinate coord = new coordinate(row, col);
        for(int k : ships.keySet()){
            if(ships.get(k).containsKey(coord)){
                return k;
            }
        }
        return -1;
    }
    /**
     * Function that returns whether or not every entry in the key is true (ship was sunk) or otherwise.
     * @param key the ship to be checked.
     * @return true or false on whether or not the ship was sunk.
     */
    public boolean wasShipSunk(int key){
        for(Map.Entry<coordinate, Boolean> entry : ships.get(key).entrySet()){
            if(entry.getValue() == false){
                return false;
            }
        }
        return true;
    }
}
