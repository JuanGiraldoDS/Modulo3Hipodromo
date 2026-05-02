import java.util.List;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws Exception {
        List<Horse> horses = List.of(
                new Horse("italo", 2.4),
                new Horse("roma", 2.5),
                new Horse("pisa", 2.6),
                new Horse("ferrari", 2.7),
                new Horse("tomy", 2.8),
                new Horse("Pegazo", 2.9),
                new Horse("Stuart", 3)
        );
        Hippodrome hippodrome = new Hippodrome(horses);

        for (int i = 0; i < 100; i++) {
            hippodrome.move();
            watch(hippodrome);
            TimeUnit.MILLISECONDS.sleep(150);
        }

        String winnerName = hippodrome.getWinner().getName();
        System.out.println("The winner is " + winnerName + "!");
    }

    private static void watch(Hippodrome hippodrome) throws Exception {
        hippodrome.getHorses().stream()
                .map(horse -> ".".repeat((int) horse.getDistance()) + horse.getName())
                .forEach(System.out::println);
        System.out.println("\n".repeat(6));
    }
}
