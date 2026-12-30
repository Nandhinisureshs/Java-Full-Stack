public class Compare implements Comparable<Compare> {
    int points;
    Compare user1;
    @Override
    public int compareTo(Compare user2) {
        // +1 -> user1.points > user2.points
        // 0 -> user1.points == user2.points
        // -1 -> user1.points < user2.points

        if(user1.points > user2.points) {
            return +1;
        } else if(user1.points == user2.points) {
            return 0;
        } return -1;
    }
}