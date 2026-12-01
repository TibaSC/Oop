import java.util.Random;
public class AgeDistributionTest {
    public static void main(String[] args){
        Random random = new Random();
        final int NUMBER_OF_AGES = 1000;

        int[][] ageDistribution = {
                {16, 20},
                {34, 21},
                {52, 22},
                {68, 23},
                {82, 24},
                {89, 25},
                {94, 26},
                {96, 28},
                {98, 30},
                {100, 35}
        };

        for (int run= 1; run <= 5; run++){
            int[] ageList = new int[36];

            for (int i= 0; i < NUMBER_OF_AGES; i++){
                int randNum = random.nextInt(100)+1;
                int j = 0;

                while( randNum > ageDistribution[j][0]){
                    j++;
                }
                int age = ageDistribution[j][1];
                ageList[age]++;
            }

            System.out.println("Age\tCount\tPercentage");
            for (int age=0; age< ageList.length; age++){
                if(ageList[age]> 0){
                    double percentage= (double) ageList[age]/ NUMBER_OF_AGES*100;

                    System.out.printf("%d\t%d\t%.2f%%\n", age, ageList[age], percentage);
                }
            }
        }
    }

}
