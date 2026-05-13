import java.util.*;

public class EuclideanDistanceWithMode {

    public static ArrayList<Integer> findModeInEuclideanDistances(int[][] coordinates) {
         if (coordinates == null || coordinates.length < 2) {
            return new ArrayList<>(-1);
        }

        // LinkedHashMap preserves the insertion order (the first time a distance is seen)
        Map<Integer, Integer> frequencyMap = new LinkedHashMap<>();
        int maxFreq = 0;

        for (int i = 0; i < coordinates.length - 1; i++) {
            int x1 = coordinates[i][0], y1 = coordinates[i][1];
            int x2 = coordinates[i+1][0], y2 = coordinates[i+1][1];

            int distance = (int) Math.floor(Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)));
            
            int newFreq = frequencyMap.getOrDefault(distance, 0) + 1;
            frequencyMap.put(distance, newFreq);
            
            // Keep track of the highest frequency seen so far
            if (newFreq > maxFreq) {
                maxFreq = newFreq;
            }
        }

        ArrayList<Integer> modes = new ArrayList<>();
        // Now we just pull the keys that hit maxFreq. 
        // They will automatically be in "first-seen" order.
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == maxFreq) {
                modes.add(entry.getKey());
            }
        }

        return modes;
    
    }

    public static void main(String[] args) {
        // int[][] sampleCoords = {{1, 1}, {4, 5}, {7, 8}, {8, 9}};
        int[][] sampleCoords = {{5, 7}, {7, 6}, {8, 5}};

        //find the ED b/w the coordinates and return the mode of all 
        System.out.println(findModeInEuclideanDistances(sampleCoords));


    }
}
