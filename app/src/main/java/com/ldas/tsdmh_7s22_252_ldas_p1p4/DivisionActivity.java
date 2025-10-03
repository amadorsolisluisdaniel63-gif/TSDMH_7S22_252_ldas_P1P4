package com.ldas.tsdmh_7s22_252_ldas_p1p4;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DivisionActivity extends AppCompatActivity {
    TextView lblresultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resta_oactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lblresultado = findViewById(R.id.txtResultadoDivision);
        Bundle datosD = getIntent().getExtras();
        Bundle datos2D = getIntent().getExtras();
        lblresultado.setText("El resultado de la division es "+datosD.getString("num1d")+ "+" + datos2D.getString("num2d") + ", es" + (Integer.parseInt(datosD.getString("num1d")) / Integer.parseInt(datos2D.getString("num2d"))));



    }
}