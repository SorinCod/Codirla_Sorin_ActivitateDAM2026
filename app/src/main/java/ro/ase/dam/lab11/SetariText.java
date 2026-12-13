package ro.ase.dam.lab11;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.util.TypedValue;
import android.widget.TextView;

public class SetariText {

    public static final String APP_KEY = "setari_lab11";
    private static final String CHEIE_CULOARE = "culoare";
    private static final String CHEIE_DIMENSIUNE = "dimensiune";
    public static final int DIMENSIUNE_IMPLICITA = 18;

    private static final int[] CULORI = {
            Color.BLACK,
            Color.RED,
            Color.BLUE,
            Color.rgb(0, 128, 0),
            Color.MAGENTA
    };

    public static void salveaza(Context context, int indexCuloare, int dimensiune) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(APP_KEY, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(CHEIE_CULOARE, indexCuloare);
        editor.putInt(CHEIE_DIMENSIUNE, dimensiune);
        editor.apply();
    }

    public static int getIndexCuloare(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(APP_KEY, Context.MODE_PRIVATE);
        int index = sharedPreferences.getInt(CHEIE_CULOARE, 0);
        return (index >= 0 && index < CULORI.length) ? index : 0;
    }

    public static int getDimensiune(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(APP_KEY, Context.MODE_PRIVATE);
        return sharedPreferences.getInt(CHEIE_DIMENSIUNE, DIMENSIUNE_IMPLICITA);
    }

    public static int getCuloare(Context context) {
        return CULORI[getIndexCuloare(context)];
    }

    public static void aplica(Context context, TextView... texte) {
        int culoare = getCuloare(context);
        int dimensiune = getDimensiune(context);
        for (TextView text : texte) {
            text.setTextColor(culoare);
            text.setTextSize(TypedValue.COMPLEX_UNIT_SP, dimensiune);
        }
    }
}