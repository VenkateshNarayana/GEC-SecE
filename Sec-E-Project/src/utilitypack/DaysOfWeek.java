public class DaysOfWeek {
    public enum Days {
        SUN, MON, TUE, WED, THU, FRI, SAT
    };

    public static void main(String[] args) {
        Days myDay = Days.SAT;
        switch (myDay) {
            case Days.SAT, Days.FRI:
                System.out.println("Hurray! its weekend");
                break;
            default:
                System.out.println("Keep working...its is long week to go");
                break;
        }
    }

}
