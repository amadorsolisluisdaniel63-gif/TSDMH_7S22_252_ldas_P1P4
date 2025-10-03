package com.ldas.tsdmh_7s22_252_ldas_p1p4;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RestaOActivity extends AppCompatActivity {
    TextView lblresultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_division);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lblresultado = findViewById(R.id.txtResultadoDivision);
        Bundle datosR = getIntent().getExtras();
        Bundle datos2R = getIntent().getExtras();
        lblresultado.setText("El resultado de la resta es "+datosR.getString("num1r")+ "+" + datos2R.getString("num2r") + ", es" + (Integer.parseInt(datosR.getString("num1r")) - Integer.parseInt(datos2R.getString("num2r"))));



    }
}