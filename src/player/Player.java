package player;

import java.util.Arrays;
import maingame.Game;

public class Player {

    public int wherePlayerFirst = 0;
    public int wherePlayerSecond = 0;

    static boolean lang = true;

    public static char tempSkin = '@';

    public static boolean getLang()
    {
        return lang;
    }
    public static void setLang(boolean someLang)
    {
        lang = someLang;
    }

}
