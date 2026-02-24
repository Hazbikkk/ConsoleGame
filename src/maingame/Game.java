package maingame;

import player.Player;
import game.Menu;

import java.util.Arrays;
import java.util.Scanner;

public class Game {

    public static char player = '@';
    static char vrag = '&';
    static char coin = '*';
    public static char tupik = '■';

    boolean lang = true;

    public static char[][] pole = {
            {player, coin, coin, vrag, coin},
            {coin, coin, coin, coin, coin},
            {coin, coin, coin, tupik, coin},
            {coin, coin, tupik, coin, coin},
            {coin, coin, coin, coin, vrag}
    };

    public Game()
    {
        player = Menu.tempSkin;


        pole = new char[][]{
                {player, coin, coin, vrag, coin},
                {coin, coin, coin, coin, coin},
                {coin, coin, coin, tupik, coin},
                {coin, coin, tupik, coin, coin},
                {coin, coin, coin, coin, vrag}
        };

        renderCurrentPole();
    }

    public static void renderCurrentPole()
    {
        System.out.println(Arrays.toString(pole[0]) + "\n" + Arrays.toString(pole[1]) + "\n" + Arrays.toString(pole[2]) + "\n" + Arrays.toString(pole[3]) + "\n" + Arrays.toString(pole[4]) + "\n");
    }

    public void editLang(boolean trueOrFalse)
    {
        lang = trueOrFalse;
    }


    public static boolean i = true;

        public static void main (String[]args)
        {
            while(Game.i)
            {
            Menu start = new Menu();
            }
        }
}
