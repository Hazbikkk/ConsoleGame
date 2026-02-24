package game;

import maingame.Game;
import player.Player;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Menu
{

    public static char tempSkin = '@';

    public Menu()
    {

        System.out.println("Выберите один из разделов:\n1) Играть\n2) Настройки\n3) О нас");

        var scanner = new Scanner(System.in);

        var num = scanner.nextLine();

        // 1 - ИГРА ЗАПУЩЕНА
        if(num.equals("1")) {
            var i = false;
            if (Player.getLang()) {
                System.out.println("Привет, ты в игре. Главная задача: собрать все монеты - *\nНе попадаться монстрам - &\nТупик - ■\nКак управлять:\n1 - влево\n2 - вправо\n3 - вверх\n4 - вниз");
            } else {
                System.out.println("Hi, you're in the game. The main goal is to collect all the coins - *\n" +
                        "Avoid the monsters - &\n" +
                        "Dead End - ■\n" +
                        "Controls:\n" +
                        "1 - Left\n" +
                        "2 - Right\n" +
                        "3 - Up\n4 - down");
            }
            Game game = new Game();
            //  НАЧАЛО ЦИКЛА ГДЕ ИГРОК ХОДИТ В РАЗНЫЕ СТОРОНЫ
            var identificatorGame = true;

            var tempFirst = 0;
            var tempSecond = 0;

            var coins = 0;

            while (identificatorGame) {
                //Ввод пользователем цифры
                var scanner2 = new Scanner(System.in);
                var whatAreYouDoing = scanner2.nextLine();
                // Рендер игрока
                var player = new Player();
                //Логика движения игрока
                    if (whatAreYouDoing.equals("2")) // 1 - влево 2 - вправо 3 - вверх 4 - вниз
                    {
                        player.wherePlayerSecond = tempSecond;
                        player.wherePlayerFirst = tempFirst;

                        if(player.wherePlayerSecond + 1 > 4)
                        {
                            Game.renderCurrentPole();
                            System.out.println("Там пустота");
                        }
                        else{

                        if(Game.pole[player.wherePlayerFirst][player.wherePlayerSecond + 1] == '*')
                        {
                            coins += 1;

                            Game.pole[player.wherePlayerFirst][player.wherePlayerSecond + 1] = Game.pole[player.wherePlayerFirst][player.wherePlayerSecond];
                            Game.pole[player.wherePlayerFirst][player.wherePlayerSecond] = '.';
                            tempSecond = player.wherePlayerSecond + 1;
                            Game.renderCurrentPole();
                        }
                        else if(Game.pole[player.wherePlayerFirst][player.wherePlayerSecond + 1] == '.')
                        {
                            Game.pole[player.wherePlayerFirst][player.wherePlayerSecond + 1] = Game.pole[player.wherePlayerFirst][player.wherePlayerSecond];
                            Game.pole[player.wherePlayerFirst][player.wherePlayerSecond] = '.';
                            tempSecond = player.wherePlayerSecond + 1;
                            Game.renderCurrentPole();
                        }
                        else if(Game.pole[player.wherePlayerFirst][player.wherePlayerSecond + 1] == Game.tupik)
                        {
                            Game.renderCurrentPole();
                        }
                        if(Game.pole[player.wherePlayerFirst][player.wherePlayerSecond + 1] == '&')
                        {
                            System.out.println("Извините но вы попались монстру! Игра закончена");
                            Game.renderCurrentPole();
                            Game.i = false;
                            identificatorGame = false;
                        }
                            }
                    } else if (whatAreYouDoing.equals("1")) {
                        player.wherePlayerSecond = tempSecond;
                        player.wherePlayerFirst = tempFirst;

                        if(player.wherePlayerSecond - 1 < 0)
                        {
                            Game.renderCurrentPole();
                            System.out.println("Там пустота");
                        }
                        else {

                            if (Game.pole[player.wherePlayerFirst][player.wherePlayerSecond - 1] == '*') {
                                coins += 1;

                                Game.pole[player.wherePlayerFirst][player.wherePlayerSecond - 1] = Game.pole[player.wherePlayerFirst][player.wherePlayerSecond];
                                Game.pole[player.wherePlayerFirst][player.wherePlayerSecond] = '.';
                                tempSecond -= 1;
                                Game.renderCurrentPole();
                            } else if (Game.pole[player.wherePlayerFirst][player.wherePlayerSecond - 1] == '.') {
                                Game.pole[player.wherePlayerFirst][player.wherePlayerSecond - 1] = Game.pole[player.wherePlayerFirst][player.wherePlayerSecond];
                                Game.pole[player.wherePlayerFirst][player.wherePlayerSecond] = '.';
                                tempSecond -= 1;
                                Game.renderCurrentPole();
                            } else if (Game.pole[player.wherePlayerFirst][player.wherePlayerSecond - 1] == Game.tupik) {
                                Game.renderCurrentPole();
                            }
                            if (Game.pole[player.wherePlayerFirst][player.wherePlayerSecond - 1] == '&') {
                                System.out.println("Извините но вы попались монстру! Игра закончена");
                                Game.renderCurrentPole();
                                Game.i = false;
                                identificatorGame = false;
                            }
                        }
                    } else if (whatAreYouDoing.equals("3")) {
                        player.wherePlayerSecond = tempSecond;
                        player.wherePlayerFirst = tempFirst;

                        if(player.wherePlayerFirst - 1 < 0)
                        {
                            Game.renderCurrentPole();
                            System.out.println("Там пустота");
                        }
                        else {

                            if (Game.pole[player.wherePlayerFirst - 1][player.wherePlayerSecond] == '*') {
                                coins += 1;

                                Game.pole[player.wherePlayerFirst - 1][player.wherePlayerSecond] = Game.pole[player.wherePlayerFirst][player.wherePlayerSecond];
                                Game.pole[player.wherePlayerFirst][player.wherePlayerSecond] = '.';
                                tempFirst -= 1;
                                Game.renderCurrentPole();
                            } else if (Game.pole[player.wherePlayerFirst - 1][player.wherePlayerSecond] == '.') {
                                Game.pole[player.wherePlayerFirst - 1][player.wherePlayerSecond] = Game.pole[player.wherePlayerFirst][player.wherePlayerSecond];
                                Game.pole[player.wherePlayerFirst][player.wherePlayerSecond] = '.';
                                tempFirst -= 1;
                                Game.renderCurrentPole();
                            } else if (Game.pole[player.wherePlayerFirst - 1][player.wherePlayerSecond] == Game.tupik) {
                                Game.renderCurrentPole();
                            }
                            if (Game.pole[player.wherePlayerFirst - 1][player.wherePlayerSecond] == '&') {
                                System.out.println("Извините но вы попались монстру! Игра закончена");
                                Game.renderCurrentPole();
                                Game.i = false;
                                identificatorGame = false;
                                Game.renderCurrentPole();
                            }
                        }
                    } else if (whatAreYouDoing.equals("4")) {
                        player.wherePlayerSecond = tempSecond;
                        player.wherePlayerFirst = tempFirst;

                        if (player.wherePlayerFirst + 1 > 4) {
                            Game.renderCurrentPole();
                            System.out.println("Там пустота");
                        } else {

                            if (Game.pole[player.wherePlayerFirst + 1][player.wherePlayerSecond] == '&') {
                                System.out.println("Извините но вы попались монстру! Игра закончена");
                                Game.renderCurrentPole();
                                Game.i = false;
                                identificatorGame = false;
                            }
                            if (Game.pole[player.wherePlayerFirst + 1][player.wherePlayerSecond] == '*') {
                                coins += 1;

                                Game.pole[player.wherePlayerFirst + 1][player.wherePlayerSecond] = Game.pole[player.wherePlayerFirst][player.wherePlayerSecond];
                                Game.pole[player.wherePlayerFirst][player.wherePlayerSecond] = '.';
                                tempFirst += 1;
                                Game.renderCurrentPole();
                            } else if (Game.pole[player.wherePlayerFirst + 1][player.wherePlayerSecond] == '.') {
                                Game.pole[player.wherePlayerFirst + 1][player.wherePlayerSecond] = Game.pole[player.wherePlayerFirst][player.wherePlayerSecond];
                                Game.pole[player.wherePlayerFirst][player.wherePlayerSecond] = '.';
                                tempFirst += 1;
                                Game.renderCurrentPole();
                            } else if (Game.pole[player.wherePlayerFirst + 1][player.wherePlayerSecond] == Game.tupik) {
                                Game.renderCurrentPole();
                            }
                        }

                        // КОНЕЦ ИГРЫ
                        if (coins == 20) {
                            System.out.println("Ура вы выиграли! Вы молодец!");
                            identificatorGame = false;
                            Game.i = false;
                        }
                    }
            }
        }
        else if(num.equals("2"))
        {
            System.out.println("<НАСТРОЙКИ>\n1) Поменять язык\n2) Сменить скин\n3) Пожаловаться\n4) Вернуться на главное меню");
            var scanner3 = new Scanner(System.in);
            var edit = scanner3.nextLine();
            if(edit.equals("1"))
            {
                System.out.println("Доступные языки:\n1) Русский;\n2) Английский");
                var scanner4 = new Scanner(System.in);
                var lang = scanner4.nextLine();
                if(Player.getLang() && lang.equals("2"))
                {
                    Player.setLang(false);
                    Menu menu2 = new Menu();
                }
                else if(Player.getLang() && lang.equals("1"))
                {
                    System.out.println("Вы и так используете русский язык.");
                }
                else if(Player.getLang() == false && lang.equals("2"))
                {
                    System.out.println("Вы и так используете английский язык.");
                }
                else if(lang.equals("1"))
                {
                    Player.setLang(true);
                }
            }
            else if(edit.equals("2"))
            {
                System.out.println("Хорошо укажите любой символ кроме: \".\", \",\", \"&\" и \"" + Game.tupik  + "\"");

                Scanner skin = new Scanner(System.in);
                var newSkin = skin.nextLine();
                if(newSkin.charAt(0) == '.' || newSkin.charAt(0) == ',' || newSkin.charAt(0) == '&' || newSkin.charAt(0) == Game.tupik)
                {
                    System.out.println("Извините но ваши данные не валидны");
                }
                else
                {
                    try {
                        FileWriter writer = new FileWriter("skin.txt");
                        writer.write(String.valueOf(newSkin.charAt(0)));
                        writer.close();

                        tempSkin = newSkin.charAt(0);

                        System.out.println("Скин изменён!");
                    } catch (IOException e) {
                        System.out.println("Ошибка сохранения файла");
                    }
                }
            }
            else if(edit.equals("3"))
            {
                System.out.println("Иди нахуй чёрт");
            }
        }
        else if(num.equals("3"))
        {
            System.out.println("Игра \"Собери монеты или сдохни\" - все права защищены.");
        }

    }


}