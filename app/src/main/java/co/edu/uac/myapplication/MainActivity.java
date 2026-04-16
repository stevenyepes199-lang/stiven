package co.edu.uac.myapplication;

import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import android.widget.ArrayAdapter;


public class MainActivity extends AppCompatActivity {

    EditText edtNombre, edtEdad;
    Spinner spinner;
    Button btn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



        edtNombre = findViewById(R.id.edtNombre);
        edtEdad = findViewById(R.id.edtEdad);
        spinner = findViewById(R.id.Opciones);
        btn = findViewById(R.id.btnBoton);



        String[] opciones = {"Cine", "Musica", "Deporte"};

        ArrayAdapter<String>adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                opciones
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nombre = edtNombre.getText().toString();
                String edad = edtEdad.getText().toString();
                String opcion = spinner.getSelectedItem().toString();

                Toast.makeText(MainActivity.this,
                        "Nombre: " + nombre +
                                "Edad: " + edad +
                                "Opción: " + opcion,
                        Toast.LENGTH_LONG).show();
            }
        });




    }
}