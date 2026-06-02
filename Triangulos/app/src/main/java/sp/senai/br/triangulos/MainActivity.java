package sp.senai.br.triangulos;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtLadoA, txtLadoB, txtLadoC;
    ImageView Imagem;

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

        txtLadoA = findViewById(R.id.txtLadoA);
        txtLadoB = findViewById(R.id.txtLadoB);
        txtLadoC = findViewById(R.id.txtLadoC);

        Imagem = findViewById(R.id.Imagem);

        txtLadoA.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                descobreTriangulo();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        txtLadoB.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                descobreTriangulo();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        txtLadoC.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                descobreTriangulo();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }

    public void descobreTriangulo(){
        int ladoA, ladoB, ladoC;

        if(txtLadoA.getText().toString().isBlank()){
            ladoA = 0;
        } else {
            ladoA = Integer.valueOf(txtLadoA.getText().toString());
        }

        if(txtLadoB.getText().toString().isBlank()){
            ladoB = 0;
        } else {
            ladoB = Integer.valueOf(txtLadoB.getText().toString());
        }

        if(txtLadoC.getText().toString().isBlank()){
            ladoC = 0;
        } else {
            ladoC = Integer.valueOf(txtLadoC.getText().toString());
        }

        if(ladoA > 0 && ladoB > 0 && ladoC > 0){

            if(ladoA == ladoB && ladoB == ladoC){
                Imagem.setImageResource(R.drawable.equilatero);

            } else if (
                    (ladoA == ladoB && ladoA != ladoC) ||
                            (ladoA == ladoC && ladoA != ladoB) ||
                            (ladoB == ladoC && ladoB != ladoA)
            ){
                Imagem.setImageResource(R.drawable.isosceles);

            } else {
                Imagem.setImageResource(R.drawable.escaleno);
            }
        }

    }
}