package com.example.comparacaoretornotelas;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtNome;
    private TextView txtRespostaSecond;
    private TextView txtRespostaThird;

    // Launcher declarado como campo da classe (Requisito da Third)
    private final ActivityResultLauncher<Intent> thirdActivityLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                            String cor = result.getData().getStringExtra("COR_RETORNADA");
                            txtRespostaThird.setText("Cor (Third): " + cor);
                        } else if (result.getResultCode() == Activity.RESULT_CANCELED) {
                            txtRespostaThird.setText("Cor (Third): Nenhuma cor escolhida");
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNome = findViewById(R.id.edtNome);
        Button btnAbrirSecond = findViewById(R.id.btnAbrirSecond);
        Button btnAbrirThird = findViewById(R.id.btnAbrirThird);
        txtRespostaSecond = findViewById(R.id.txtRespostaSecond);
        txtRespostaThird = findViewById(R.id.txtRespostaThird);

        // Verifica se a Home foi aberta pela SecondActivity trazendo a cidade
        Intent intentRecebida = getIntent();
        if (intentRecebida != null && intentRecebida.hasExtra("CIDADE_RETORNADA")) {
            String cidade = intentRecebida.getStringExtra("CIDADE_RETORNADA");
            txtRespostaSecond.setText("Cidade (Second): " + cidade);

            // Restaura o nome digitado anteriormente, se existir
            String nomeMantido = intentRecebida.getStringExtra("NOME_MANTIDO");
            if (nomeMantido != null && !nomeMantido.equals("Visitante")) {
                edtNome.setText(nomeMantido);
            }
        }

        // Botão para abrir a Second (fluxo sem launcher)
        btnAbrirSecond.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("NOME_USUARIO", nome);
            startActivity(intent);
        });

        // Botão para abrir a Third (fluxo com launcher)
        btnAbrirThird.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
            intent.putExtra("NOME_USUARIO", nome);
            thirdActivityLauncher.launch(intent);
        });
    }
}