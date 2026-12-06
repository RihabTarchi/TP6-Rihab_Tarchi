package com.example.tp6_rihab_tarchi;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class ListeProduit extends AppCompatActivity {

    ListView listView;
    Helper helper;
    Cursor cursor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_produit);

        listView = findViewById(R.id.lst);
        helper = new Helper(this);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            // "id" = valeur de la colonne _id grâce au SimpleCursorAdapter
            Intent intent = new Intent(ListeProduit.this, com.example.tp6_rihab_tarchi.DetailProduit.class);
            intent.putExtra("id", (int) id);
            startActivity(intent);
        });
    }

    // Rafraîchit la liste au retour de DetailProduit (après modif/suppression)
    @Override
    protected void onResume() {
        super.onResume();
        chargerListe();
    }

    private void chargerListe() {
        cursor = helper.getAllProducts();
        String[] from = {"_id", "nom", "prix"};
        int[] to = {R.id.tvId, R.id.tvNom, R.id.tvPrix};
        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this, R.layout.item_produit, cursor, from, to, 0);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (cursor != null) cursor.close();
    }
}