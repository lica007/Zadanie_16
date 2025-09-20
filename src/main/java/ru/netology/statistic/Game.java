package ru.netology.statistic;

import java.util.ArrayList;
import java.util.*;

public class Game {
    private ArrayList<Player> regList;
    private HashSet<String> regListName;

    public Game() {
        regList = new ArrayList<>();
        regListName = new HashSet<>();
    }

    public List<Player> getRegList() {
        return regList;
    }

    public boolean register(Player player) {
        if (regListName.contains(player.getName())) return false;
        regList.add(player);
        regListName.add(player.getName());
        return true;
    }

    public Player findByName(String name) {
        for (Player player : regList) {
            if (player.getName().equals(name)) {
                return player;
            }
        }
        return null;
    }

    public int round(String playerName1, String playerName2) {
        Player player1 = findByName(playerName1);
        Player player2 = findByName(playerName2);
        if (player1 == null) {
            throw new NotRegisteredException("Игрок " + findByName(playerName1) + " не зарегистрирован");
        }
        if (player2 == null) {
            throw new NotRegisteredException("Игрок " + findByName(playerName2) + " не зарегистрирован");
        }

        if (player1.getStrength() < player2.getStrength()) {
            return 2;
        } else if (player1.getStrength() > player2.getStrength()) {
            return 1;
        } else {
            return 0;
        }
    }

}
