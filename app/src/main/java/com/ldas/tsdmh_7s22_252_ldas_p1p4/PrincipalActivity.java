package com.ldas.tsdmh_7s22_252_ldas_p1p4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PrincipalActivity extends AppCompatActivity {
    EditText txtnombre;
    EditText txtnumero1;
    EditText txtnumero2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtnombre = findViewById(R.id.txtnombre);
        txtnumero1 = findViewById(R.id.txtnumero1);
        txtnumero2 = findViewById(R.id.txtnumero2);
    }

    public void onclick_saluda(View v){
        Intent intent = new Intent(this, SaludoActivity.class);
        intent.putExtra("nombre", txtnombre.getText().toString());
        startActivity(intent);

    }

    public void clickbtnSuma(View v){
        Intent intent = new Intent(this, OperacionesActivity.class);
        intent.putExtra("num1", txtnumero1.getText().toString());
        intent.putExtra("num2", txtnumero2.getText().toString());
        startActivity(intent);
    }


    public void clickbtnResta(View v){
        Intent intent = new Intent(this, RestaOActivity.class);
        intent.putExtra("num1r", txtnumero1.getText().toString());
        intent.putExtra("num2r", txtnumero2.getText().toString());
        startActivity(intent);
    }


    public void clickbtnDivision(View v){
        Intent intent = new Intent(this, DivisionActivity.class);
        intent.putExtra("num1d", txtnumero1.getText().toString());
        intent.putExtra("num2d", txtnumero2.getText().toString());
        startActivity(intent);
    }

    public void clickbtnMultiplicacion(View v){
        Intent intent = new Intent(this, MultitplicacionActivity.class);
        intent.putExtra("num1m", txtnumero1.getText().toString());
        intent.putExtra("num2m", txtnumero2.getText().toString());
        startActivity(intent);
    }

    public void clickbtnRaiz(View v){
        Intent intent = new Intent(this, RaizActivity.class);
        intent.putExtra("num1R", txtnumero1.getText().toString());
        startActivity(intent);
    }

    public void clickbtnExponente(View v){
        Intent intent = new Intent(this, ExponenteActivity.class);
        intent.putExtra("num1e", txtnumero1.getText().toString());
        intent.putExtra("num2e", txtnumero2.getText().toString());
        startActivity(intent);
    }


}

