package com.example.ksiazkaadresowa;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper dbHelper;
    EditText imieInput, telefonInput;
    TextView listaKontaktow;
    Button dodajKontakt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        imieInput = findViewById(R.id.imieInput);
        telefonInput = findViewById(R.id.telefonInput);
        listaKontaktow = findViewById(R.id.listaKontaktow);
        dodajKontakt = findViewById(R.id.dodajKontakt);

        dodajKontakt.setOnClickListener(v -> dodajKontakt());
        wyswietlKontakty();
    }

    private void dodajKontakt() {
        String imie = imieInput.getText().toString();
        String telefon = telefonInput.getText().toString();
        if (imie.isEmpty() || telefon.isEmpty()) return;

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_NAME, imie);
        values.put(DatabaseHelper.COLUMN_PHONE, telefon);
        db.insert(DatabaseHelper.TABLE_CONTACTS, null, values);
        db.close();

        imieInput.setText("");
        telefonInput.setText("");
        wyswietlKontakty();
    }

    private void wyswietlKontakty() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_CONTACTS, null, null, null, null, null, null);
        StringBuilder sb = new StringBuilder();
        while (cursor.moveToNext()) {
            sb.append(cursor.getInt(0)).append(". ")
                    .append(cursor.getString(1)).append(" - ")
                    .append(cursor.getString(2)).append("\n");
        }
        listaKontaktow.setText(sb.toString());
        cursor.close();
        db.close();
    }
}