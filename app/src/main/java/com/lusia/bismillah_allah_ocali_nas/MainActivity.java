package com.lusia.bismillah_allah_ocali_nas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Produkt> produkty;
    private RecyclerView recyclerView;
    private ZakupyAdapter zakupyAdapter;
    private Button btnDodaj;
    private EditText nazwa;
    private EditText cena;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        produkty = new ArrayList<>();
        produkty.add(new Produkt("Masno",3));
        produkty.add(new Produkt("Pieprz",5));
        produkty.add(new Produkt("jablko",1.5));
        produkty.add(new Produkt("mleko",3));
        produkty.add(new Produkt("ser",3));
        produkty.add(new Produkt("hleb",3));
        produkty.add(new Produkt("koran",3));
        produkty.add(new Produkt("halal burger",3));
        recyclerView = findViewById(R.id.recykler);
        zakupyAdapter = new ZakupyAdapter(MainActivity.this,produkty);
        recyclerView.setAdapter(zakupyAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        btnDodaj = findViewById(R.id.button);
        nazwa = findViewById(R.id.editTextText);
        cena = findViewById(R.id.editTextText2);
        btnDodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String nazwaproduktu = nazwa.getText().toString();
                        double cenaproduktu = Double.parseDouble(cena.getText().toString());
                        produkty.add(new Produkt(nazwaproduktu,cenaproduktu));
                        nazwa.setText("");
                        cena.setText("");
                        zakupyAdapter.notifyDataSetChanged();
                    }
                }
        );
    }
}