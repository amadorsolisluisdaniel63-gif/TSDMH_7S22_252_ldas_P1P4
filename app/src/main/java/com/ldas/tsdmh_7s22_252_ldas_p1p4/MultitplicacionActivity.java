package com.ldas.tsdmh_7s22_252_ldas_p1p4;


import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MultitplicacionActivity extends AppCompatActivity {
    TextView lblresultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_multitplicacion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lblresultado = findViewById(R.id.txtResultadoMultiplicacion);
        Bundle datos = getIntent().getExtras();
        Bundle datos2 = getIntent().getExtras();
        lblresultado.setText("El resultado de la multiplicacion es "+datos.getString("num1m")+ "+" + datos2.getString("num2m") + ", es" + (Integer.parseInt(datos.getString("num1m")) + Integer.parseInt(datos2.getString("num2m"))));



    }
}