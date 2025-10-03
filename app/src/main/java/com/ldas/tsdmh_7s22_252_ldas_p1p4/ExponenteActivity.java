package com.ldas.tsdmh_7s22_252_ldas_p1p4;


import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ExponenteActivity extends AppCompatActivity {
    TextView lblresultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_exponente);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lblresultado = findViewById(R.id.txtResultadoPotencia);
        Bundle datosP = getIntent().getExtras();
        Bundle datos2P = getIntent().getExtras();
        lblresultado.setText("El resultado de la potencia del numero es "+datosP.getString("num1e")+ "^" + datos2P.getString("num2e") + ", es" + Math.pow(Double.parseDouble(datosP.getString("num1e")), Double.parseDouble(datos2P.getString("num2e"))));



    }
}