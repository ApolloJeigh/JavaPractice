public class Part8 {
    public static void main(String[] args) {
        boolean isFiveLessThanTen = 5 < 10;
        System.out.println(isFiveLessThanTen); // true

        boolean isTenEqualToTen = 10 == 10;
        System.out.println(isTenEqualToTen); // true

        boolean isTenNotEqualToEight = 10 != 8;
        System.out.println(isTenNotEqualToEight); // true

        boolean isThreeLessThanOrEqualToTwo = 3 <= 2;
        System.out.println(isThreeLessThanOrEqualToTwo); // false

        boolean isJerryEqualToJerry = "Jerry".equals("Jerry");
        System.out.println(isJerryEqualToJerry); // true

        isJerryEqualToJerry = "Jerry".equals("jerry");
        System.out.println(isJerryEqualToJerry); // false

        isJerryEqualToJerry = "Jerry".equalsIgnoreCase("jerry");
        System.out.println(isJerryEqualToJerry); // true

        boolean isJerryNotEqualToTom = !"Jerry".equals("Tom");
        System.out.println(isJerryNotEqualToTom); // true
    }
}
