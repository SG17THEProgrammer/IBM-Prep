import java.util.Arrays;

class maxUniformTeamSize {
    public static void main(String[] args) {
        int skills[] = { 10, 12, 13, 9, 14 };

        // return max team size ; skill gap b/w adjacent member should be either 0
        // or 1
        Arrays.sort(skills);
        int max_size = 1;
        int current_size = 1;
        for (int i = 1; i < skills.length; i++) {
            if (skills[i] - skills[i - 1] <= 1)
                current_size++;
            else
                current_size = 1; // reset the size

        }
        max_size = Math.max(max_size, current_size);

        System.out.println(max_size);

    }
}