public class TaxDouble {

    public static void main(String[] args) {

        double netPrice = 9.99;
        double vat = 0.23;

        double gross = netPrice * (1 + vat);
        System.out.println("Gross price: " + gross);

        double totalGross = gross * 10000;
        System.out.println("Gross value for 10000 items: " + totalGross);

        double calculatedNet = totalGross / (1 + vat);
        System.out.println("Net value calculated again: " + calculatedNet);
    }
}
