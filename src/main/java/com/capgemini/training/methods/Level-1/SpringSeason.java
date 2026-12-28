
class SpringSeason {

    public boolean checkSpringSeason(int month, int day) {

        boolean isSpring;

        if ((month == 3 && day >= 20) ||
            (month == 4) ||
            (month == 5) ||
            (month == 6 && day <= 20)) {

            isSpring = true;

        } else {
            isSpring = false;
        }

        return isSpring;
    }

    public static void main(String[] args) {

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        SpringSeason season = new SpringSeason();

        boolean result = season.checkSpringSeason(month, day);

        if (result) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
