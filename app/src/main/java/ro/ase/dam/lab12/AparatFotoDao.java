package ro.ase.dam.lab12;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface AparatFotoDao {

    // 1. Inserare
    @Insert
    long insert(AparatFoto aparatFoto);

    // 2. Selectarea tuturor
    @Query("SELECT * FROM aparate")
    List<AparatFoto> getAll();

    // 3. Egalitate String
    @Query("SELECT * FROM aparate WHERE denumire = :denumire")
    List<AparatFoto> getByDenumire(String denumire);

    // 4. Interval de intregi
    @Query("SELECT * FROM aparate WHERE rezolutie BETWEEN :min AND :max")
    List<AparatFoto> getByRezolutie(int min, int max);

    // 5. Stergere sub prag (intoarce cate randuri au fost sterse)
    @Query("DELETE FROM aparate WHERE rezolutie < :prag")
    int deleteByRezolutie(int prag);

    // 6. +1 pentru denumirile care incep cu litera
    @Query("UPDATE aparate SET rezolutie = rezolutie + 1 WHERE denumire LIKE :litera || '%'")
    int cresteRezolutie(String litera);

    // pentru datele simulate
    @Query("SELECT COUNT(*) FROM aparate")
    int count();
}