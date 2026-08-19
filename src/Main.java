//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");

        float[] inputArray1 = {24000, 53000, 13000, 30000, 18000};
        float[] outputArray1 = new float[4];
        float maxSalary = 0;
        float minSalary = Integer.MAX_VALUE;

        for (float salary : inputArray1) {
            outputArray1[0] += salary;
            if (maxSalary < salary) {
                maxSalary = salary;
            }
            if (minSalary > salary) {
                minSalary = salary;
            }
        }
        outputArray1[1] = minSalary;
        outputArray1[2] = maxSalary;
        outputArray1[3] = outputArray1[0] / inputArray1.length;

        System.out.println("\nINPUT: ");
        for (float salary : inputArray1) {
            System.out.print(salary + " ");
        }

        System.out.println("\nOUTPUT: ");
        for (float e : outputArray1) {
            System.out.print(e + " ");
        }

        System.out.println("\nЗадача 2");

        float[] inputArray2 = {24000, 53000, 13000, 30000, 18000};
        float[] outputArray2 = new float[inputArray2.length];
        int count = 0;

        for (float salary : inputArray2) {
            outputArray2[count] = (float) (salary * 0.13);
            count++;
        }

        System.out.println("\nINPUT: ");
        for (float salary : inputArray2) {
            System.out.print(salary + " ");
        }

        System.out.println("\nOUTPUT: ");
        for (float e : outputArray2) {
            System.out.print(e + " ");
        }

        System.out.println("\nЗадача 3");

        float[] inputArray3 = {3000, 16000, 5000, 500, 8000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int count1 = 0;

        for (float salary : inputArray3) {
            outputArray3[count1] = inputArray3[count1] > 5000;
            count1++;
        }

        System.out.println("\nINPUT: ");
        for (float salary : inputArray3) {
            System.out.print(salary + " ");
        }

        System.out.println("\nOUTPUT: ");
        for (boolean e : outputArray3) {
            System.out.print(e + " ");
        }

        System.out.println("\nЗадача 4");

        float[] inputArray4 = {2000, -1, 18000, 50000, 8100};
        boolean[] outputArray4 = new boolean[1];
        boolean isOverdue = true;

        for (float balance : inputArray4) {
            if (balance < 0) {
                isOverdue = false;
                break;
            }
        }
        outputArray4[0] = isOverdue;

        System.out.println("\nINPUT: ");
        for (float balance : inputArray4) {
            System.out.print(balance + " ");
        }

        System.out.println("\nOUTPUT: ");
        for (boolean e : outputArray4) {
            System.out.println(e + " ");
        }

        System.out.println("\nЗадача 5");

        float[] inputArray5 = {60000, -5000, 20000, -50000, 8200};
        int[] outputArray5 = {0};

        for (float profit : inputArray5) {
            if (profit > 0) {
                outputArray5[0]++;
            }
        }
        System.out.println("\nINPUT: ");
        for (float profit : inputArray5) {
            System.out.print(profit + " ");
        }

        System.out.println("\nOUTPUT: ");
        for (int e : outputArray5) {
            System.out.println(e + " ");
        }
    }
}