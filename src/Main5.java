// User defined exception
class CheckArgument extends Exception {
    public CheckArgument(String message) {
        super(message);
    }
}

public class Main5 {

    public static void main(String[] args) {
        try {

            if (args.length < 4) {
                throw new CheckArgument("CheckArgument");
            }

            int sum = 0;

            for (int i = 0; i < 4; i++) {
                int num = Integer.parseInt(args[i]);
                sum += (num * num);   // Adding squares
            }

            System.out.println(sum);

        } catch (CheckArgument e) {
            System.out.println("Exception occurred - " + e.getMessage());
        }
    }
}
