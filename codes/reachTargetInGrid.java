public class reachTargetInGrid {
    public static int earliestTime(
        int startX,
        int startY,
        int endX,
        int endY,
        String directions) {

    int x = startX;
    int y = startY;

    for (int i = 0; i < directions.length(); i++) {

        char ch = directions.charAt(i);

        // move only if helpful (takes us closer to the target)

        if (ch == 'E' && x < endX) { // if startX < endX then only we will go to right. otherwise skip 
            x++;
        }

        else if (ch == 'W' && x > endX) {
            x--;
        }

        else if (ch == 'N' && y < endY) {
            y++;
        }

        else if (ch == 'S' && y > endY) {
            y--;
        }

        // reached target
        if (x == endX && y == endY) {
            return i + 1;
        }
    }

    return -1;
}
    public static void main(String[] args) {
        String directions = "WWNNSSE";
        int startX = 1;
        int startY = -1;
        int endX = -1;
        int endY = -1;

        // o/p : 2 (earliest time at which the target can be reached according to the directions string given)
        // you can either go in particualar direction or can skip.  
        // moves :
        // E: move right (x+1, y)

        // S: move down (x, y-1)

        // W: move left (x-1, y)

        // N: move up (x, y+1)

        System.out.println(earliestTime(startX , startY , endX , endY , directions));
     

    }
}
