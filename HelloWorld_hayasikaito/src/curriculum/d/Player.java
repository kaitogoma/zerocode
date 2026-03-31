package curriculum.d;

import java.util.Random;

public class Player extends Character {

    public Player(String name) {
        super(name,
              new Random().nextInt(50) + 50,
              new Random().nextInt(10) + 10,
              new Random().nextInt(10) + 5);
    }
}