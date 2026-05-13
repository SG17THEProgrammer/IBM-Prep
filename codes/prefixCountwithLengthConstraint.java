import java.util.ArrayList;

public class prefixCountwithLengthConstraint {
    public static ArrayList<Integer> solve(String[] names, String[] queries) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            String query = queries[i];
            int cnt = 0;
            for (int j = 0; j < names.length; j++) {
                String name = names[j];

                if (name.startsWith(query) && name.length() > query.length())
                    cnt++;
            }
            list.add(cnt);
        }

        return list;
    }

    public static void main(String[] args) {
        String[] names = { "jackson", "jacques", "jack" };
        String[] query = { "jack" , "jac" };

        // Given a list of names, determine the number of names in that list for which a
        // given query string is a prefix. The prefix must be at least 1 character less
        // than the entire name string.

        // Example
        // names = ['jackson', 'jacques', 'jack'] query = ['jack']
        // The complete query string 'jack' is a prefix of jackson but not of jacques or
        // jack. The prefix cannot contain the entire name string, so 'jack' does not
        // qualify.

        ArrayList<Integer> ans = solve(names, query);
        for (Integer integer : ans) {
            System.out.println(integer);
        }
    }
}
