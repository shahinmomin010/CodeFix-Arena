public class Attendance {
    public static double percentage(int attended, int total) {
        if (total == 0) {
            return 0.0;
        }
        return ((double) attended / total) * 100.0;
    }

    public static void main(String[] args) {
        System.out.println("Attendance: " + percentage(18, 20) + "%");
        System.out.println("main method end");
    }
}