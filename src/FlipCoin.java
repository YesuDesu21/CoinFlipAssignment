import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FlipCoin {

    private String[] outcome = {"Head","Tails"};

    public String[] getRandomOutcome(){
        Random rand = new Random();

        String randomOutcome1 = outcome[rand.nextInt(outcome.length)];
        String randomOutcome2 = outcome[rand.nextInt(outcome.length)];
        String randomOutcome3 = outcome[rand.nextInt(outcome.length)];

        return new String[]{randomOutcome1, randomOutcome2, randomOutcome3};
    }

    public List<String> displayOutcomes(){
        List<String> outcomeList = new ArrayList<>();

        for (int i = 0; i<10; i++){
            String[] results = getRandomOutcome();
            int iteration = i + 1;

            String row = String.format("Outcome %d: %s %s %s", iteration, results[0], results[1], results[2]);
            outcomeList.add(row);
        }
        return outcomeList;
    }
}