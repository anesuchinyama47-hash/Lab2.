public class MarsWeight {

    // declare variables at the top
    static float earthWeightYourSurname = 70.5f;
    static float marsGravityYourSurname = 0.38f;
    static float marsWeightYourSurname;

    static double marsWeightDoubleYourSurname;
    static int marsWeightIntYourSurname;
    static char marsWeightCharYourSurname;
    static int charMathResultYourSurname;

    public static void main(String[] args) {

        marsWeightYourSurname = earthWeightYourSurname * marsGravityYourSurname;
        System.out.println("Mars weight calculated using float: " + marsWeightYourSurname);

        marsWeightDoubleYourSurname = marsWeightYourSurname;
        System.out.printf("Converted to double (4 decimal places): %.4f\n", marsWeightDoubleYourSurname);

        marsWeightIntYourSurname = (int) marsWeightDoubleYourSurname;
        System.out.println("Casted to int: " + marsWeightIntYourSurname);

        marsWeightCharYourSurname = (char) marsWeightIntYourSurname;
        System.out.println("Casted to char: " + marsWeightCharYourSurname);

        charMathResultYourSurname = marsWeightCharYourSurname + 5;
        System.out.println("Math operation on char (+5) result as int: " + charMathResultYourSurname);
    }
}
