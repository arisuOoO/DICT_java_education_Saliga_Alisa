package CreditCalculator;

public class CreditCalculator {

    public static void main(String[] args) {

        String type = System.getProperty("type");           // annuity / diff
        String principalStr = System.getProperty("principal");
        String periodsStr = System.getProperty("periods");
        String interestStr = System.getProperty("interest");
        String paymentStr = System.getProperty("payment");

        if (type == null || (!type.equals("annuity") && !type.equals("diff"))) {
            System.out.println("Incorrect parameters");
            return;
        }

        double principal = principalStr != null ? Double.parseDouble(principalStr) : -1;
        int periods = periodsStr != null ? Integer.parseInt(periodsStr) : -1;
        double interest = interestStr != null ? Double.parseDouble(interestStr) : -1;
        double payment = paymentStr != null ? Double.parseDouble(paymentStr) : -1;

        if (interest <= 0 || principal < 0 || periods < 0 || payment < 0) {
            System.out.println("Incorrect parameters");
            return;
        }

        double i = interest / (12 * 100); // месячная процентная ставка

        if (type.equals("diff")) {
            if (principal < 0 || periods <= 0 || interest <= 0) {
                System.out.println("Incorrect parameters");
                return;
            }
            int overpayment = 0;
            for (int m = 1; m <= periods; m++) {
                double dm = principal / periods + i * (principal - (principal * (m - 1) / periods));
                int dmRounded = (int) Math.ceil(dm);
                System.out.println("Month " + m + ": payment is " + dmRounded);
                overpayment += dmRounded;
            }
            overpayment -= principal;
            System.out.println("Overpayment = " + overpayment);
        }

        else if (type.equals("annuity")) {
            int unknownCount = 0;
            if (principal < 0) unknownCount++;
            if (payment < 0) unknownCount++;
            if (periods < 0) unknownCount++;
            if (interest <= 0) unknownCount++;

            if (unknownCount != 1) {
                System.out.println("Incorrect parameters");
                return;
            }

            if (principal > 0 && periods > 0 && interest > 0) { // расчет аннуитетного платежа
                double annuityPayment = principal * i * Math.pow(1 + i, periods) / (Math.pow(1 + i, periods) - 1);
                System.out.println("Your annuity payment = " + (int) Math.ceil(annuityPayment) + "!");
            } else if (payment > 0 && periods > 0 && interest > 0) { // расчет principal
                double loanPrincipal = payment / (i * Math.pow(1 + i, periods) / (Math.pow(1 + i, periods) - 1));
                System.out.println("Your loan principal = " + (int) Math.floor(loanPrincipal) + "!");
            } else if (principal > 0 && payment > 0 && interest > 0) { // расчет periods
                double nRaw = Math.log(payment / (payment - i * principal)) / Math.log(1 + i);
                int n = (int) Math.ceil(nRaw);
                int years = n / 12;
                int months = n % 12;
                String result = "It will take ";
                if (years > 0) result += years + (years == 1 ? " year" : " years");
                if (years > 0 && months > 0) result += " and ";
                if (months > 0) result += months + (months == 1 ? " month" : " months");
                result += " to repay this loan!";
                System.out.println(result);
            }
        }
    }
}
