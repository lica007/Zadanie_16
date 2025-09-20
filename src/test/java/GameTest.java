import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.statistic.Game;
import ru.netology.statistic.NotRegisteredException;
import ru.netology.statistic.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameTest {
    Player play1 = new Player(1, "Asy555", 15);
    Player play2 = new Player(2, "Alisa", 7);
    Player play3 = new Player(3, "Bobr", 5);
    Player play4 = new Player(4, "Kot", 3);
    Player play5 = new Player(5, "FedStrong", 5);

    @Test
    public void listRegPlayer() { // Список зарегестрированных игроков
        Game game = new Game();

        game.register(play1);
        game.register(play2);
        game.register(play3);
        game.register(play4);
        game.register(play5);
        game.register(play3);

        List<Player> expected = Arrays.asList(play1, play2, play3, play4, play5);
        List<Player> actual = game.getRegList();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void regPlayer() { // Регистрация игрока
        Game game = new Game();

        boolean r1 = game.register(play1);
        boolean r2 = game.register(play2);

        Assertions.assertTrue(r1);
        Assertions.assertTrue(r2);
    }

    @Test
    public void alreadyRegPlayer() { // Уже зарегестрированный игрок
        Game game = new Game();

        boolean r1 = game.register(play1);
        boolean r2 = game.register(play2);
        boolean r3 = game.register(play2);

        Assertions.assertFalse(r3);
    }

    @Test
    public void round_shouldBeADraw() { // Ничья
        Game game = new Game();

        game.register(play1);
        game.register(play2);
        game.register(play3);
        game.register(play4);
        game.register(play5);

        int expected = 0;
        int actual = game.round("Bobr", "FedStrong");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void round_shouldFirstPlayerMustWin() { // Выйграл первый игрок
        Game game = new Game();

        game.register(play1);
        game.register(play2);
        game.register(play3);
        game.register(play4);
        game.register(play5);

        int expected = 1;
        int actual = game.round("Asy555", "Alisa");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void round_shouldSecondPlayerMustWin() { // Выйграл второй игрок
        Game game = new Game();

        game.register(play1);
        game.register(play2);
        game.register(play3);
        game.register(play4);
        game.register(play5);

        int expected = 2;
        int actual = game.round("Kot", "Alisa");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void round_FirstPlayerIsNotReg() { // Первый игрок не зарегистрирован
        Game game = new Game();

        game.register(play1);
        game.register(play2);
        game.register(play3);
        game.register(play4);
        game.register(play5);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Biba", "Bobr");
        });
    }

    @Test
    public void round_SecondPlayerIsNotReg() { // Второй игрок не зарегистрирован
        Game game = new Game();

        game.register(play1);
        game.register(play2);
        game.register(play3);
        game.register(play4);
        game.register(play5);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Bobr", "Lisa");
        });
    }

    @Test
    public void shouldDisplayThePlayerId() { // Проверяет id игрока
        Game game = new Game();

        game.register(play1);
        game.register(play2);
        game.register(play3);
        game.register(play4);
        game.register(play5);

        int actual = play3.getId();
        Assertions.assertEquals(3, actual);
    }

    @Test
    public void shouldEqualItself() { // Объект равен сам себе
        Player player = new Player(8, "Lisa", 20);
        Assertions.assertTrue(player.equals(player));
    }

    @Test
    public void shouldNotEqualNull() { // Объект не равен null
        Player player = new Player(8, "Lisa", 20);

        Assertions.assertFalse(player.equals(null));
    }

    @Test
    public void shouldNotEqualDifferentClass() { // Объект не равен объекту другого класса
        Player player = new Player(8, "Lisa", 20);
        Object obj = new Object();

        Assertions.assertFalse(player.equals(obj));
    }

    @Test
    public void shouldEqualAnotherPlayerWithSameFields() { // Симметричность (два разных игрока с одинаковой информацией равны друг другу)
        Player player = new Player(8, "Lisa", 20);
        Player player2 = new Player(8, "Lisa", 20);

        Assertions.assertTrue(player.equals(player2));
        Assertions.assertTrue(player2.equals(player));
    }

    @Test
    public void shouldNotEqualPlayerWithDifferentId() { // Игроки не равны из-за разных id
        Player player = new Player(8, "Lisa", 20);
        Player player2 = new Player(11, "Lisa", 20);

        Assertions.assertFalse(player.equals(player2));
    }

    @Test
    public void shouldNotEqualPlayerWithDifferentName() { // Игроки не равны из-за разных имен
        Player player = new Player(8, "Lisa", 20);
        Player player2 = new Player(8, "Lisa123", 20);

        Assertions.assertFalse(player.equals(player2));
    }

    @Test
    public void shouldNotEqualPlayerWithDifferentStrength() { // Игроки не равны из-за разной силы
        Player player = new Player(8, "Lisa", 20);
        Player player2 = new Player(8, "Lisa", 25);

        Assertions.assertFalse(player.equals(player2));
    }

    @Test
    public void should4() { // Два разных обекта с разной информацией не равны по хэш-коду
        Player player = new Player(8, "Lisa", 20);
        Player player2 = new Player(11, "Lisa123", 25);

        Assertions.assertNotEquals(player.hashCode(), player2.hashCode());
    }

    @Test
    public void shouldHaveSameHashCodeForEqualObjects() { // Два разных обекта с одинаковой информацией равны по хэш-коду
        Player player = new Player(8, "Lisa", 20);
        Player player2 = new Player(8, "Lisa", 20);

        Assertions.assertEquals(player.hashCode(), player2.hashCode());
    }
}
