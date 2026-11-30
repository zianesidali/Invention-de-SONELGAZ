package com.example.sonelgazintervention;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Sonelgaz.db";
    private static final int DATABASE_VERSION = 3;

    public static final String TABLE_USERS = "users";
    public static final String U_LOGIN = "login";
    public static final String U_PWD = "password";
    public static final String U_ROLE = "role"; 

    public static final String TABLE_INTER = "interventions";
    public static final String I_ID = "id";
    public static final String I_NUM = "numero";
    public static final String I_CLIENT = "client";
    public static final String I_TYPE = "type";
    public static final String I_LIEU = "lieu";
    public static final String I_ETAT = "etat"; 
    public static final String I_TECH = "technicien_affecte"; 
    public static final String I_RAPPORT = "rapport";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (login TEXT PRIMARY KEY, password TEXT, role TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_INTER + " (" +
                I_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                I_NUM + " TEXT, " +
                I_CLIENT + " TEXT, " +
                I_TYPE + " TEXT, " +
                I_LIEU + " TEXT, " +
                I_ETAT + " TEXT, " +
                I_TECH + " TEXT, " +
                I_RAPPORT + " TEXT)");

        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('sup', '123', 'superviseur')");
        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('tech1', '123', 'technicien')");
        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('tech2', '1234', 'technicien')");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INTER);
        onCreate(db);
    }

    public String checkUserRole(String login, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT role FROM users WHERE login=? AND password=?", new String[]{login, password});
        if (cursor.moveToFirst()) {
            String role = cursor.getString(0);
            cursor.close();
            return role;
        }
        return null;
    }

    public boolean insertIntervention(String num, String client, String type, String lieu) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(I_NUM, num);
        v.put(I_CLIENT, client);
        v.put(I_TYPE, type);
        v.put(I_LIEU, lieu);
        v.put(I_ETAT, "Reçue");
        return db.insert(TABLE_INTER, null, v) != -1;
    }

    public void affecterTechnicien(int id, String nomTech) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(I_TECH, nomTech);
        v.put(I_ETAT, "Affectée");
        db.update(TABLE_INTER, v, "id=?", new String[]{String.valueOf(id)});
    }

    public Cursor getInterventionsByTech(String nomTech) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM interventions WHERE technicien_affecte=?", new String[]{nomTech});
    }

    public void updateEtat(int id, String nouvelEtat, String rapportTexte) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(I_ETAT, nouvelEtat);
        v.put(I_RAPPORT, rapportTexte);
        int result = db.update(TABLE_INTER, v, I_ID + " = ?", new String[]{String.valueOf(id)});

        if (result > 0) {
            android.util.Log.d("DB_SUCCESS", "Mise à jour réussie pour ID: " + id);
        }
    }
}