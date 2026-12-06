package com.example.tp6_rihab_tarchi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;


public class DetailProduit extends AppCompatActivity {
    EditText nom,prix;
    Button modi,sup;
    int id;
    Helper h=new Helper(this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_detail_produit);
        nom=findViewById(R.id.nom);
        prix=findViewById(R.id.prix);
        modi=findViewById(R.id.modi);
        sup=findViewById(R.id.sup);
        id = getIntent().getIntExtra("id", -1);

        if (id == -1) {
            finish();
            return;
        }
        //Recupérer le produit souhaité par son id
        Produit p=h.getOneProduct(id);
        nom.setText(p.getNom());
        prix.setText(String.valueOf(p.getPrix()));
        modi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Créer le produit avec les nouvelles valeurs
                Produit pr=new Produit(id,nom.getText().toString(),Double.parseDouble(prix.getText().toString()));
                h.updateProduct(pr);
                Intent i=new Intent(DetailProduit.this,ListeProduit.class);
                startActivity(i);
            }
        });
        sup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                h.deleteProduct(id);
                Intent i=new Intent(DetailProduit.this,ListeProduit.class);
                startActivity(i);
            }
        });
    }
}