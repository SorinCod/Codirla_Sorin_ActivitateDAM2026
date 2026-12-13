package ro.ase.dam.lab11;

import android.content.Context;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import ro.ase.dam.lab05.AparatFoto;

public class FisierAparate {

    private static final String NUME_FISIER = "aparate_lab11.dat";

    public static boolean salveazaInFisier(Context context, ArrayList<AparatFoto> lista) {
        try {
            FileOutputStream fos = context.openFileOutput(NUME_FISIER, Context.MODE_PRIVATE);
            ObjectOutputStream os = new ObjectOutputStream(fos);
            os.writeObject(lista);
            os.close();
            fos.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<AparatFoto> citesteDinFisier(Context context) {
        ArrayList<AparatFoto> lista = new ArrayList<>();
        try {
            FileInputStream fis = context.openFileInput(NUME_FISIER);
            ObjectInputStream is = new ObjectInputStream(fis);
            lista = (ArrayList<AparatFoto>) is.readObject();
            is.close();
            fis.close();
        } catch (FileNotFoundException | EOFException ignored) {
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static boolean adaugaInFisier(Context context, AparatFoto aparat) {
        ArrayList<AparatFoto> lista = citesteDinFisier(context);
        lista.add(aparat);
        return salveazaInFisier(context, lista);
    }
}