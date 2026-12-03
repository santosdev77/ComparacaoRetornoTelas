package com.example.comparacaoretornotelas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        TextView txtSaudacao = findViewById(R.id.txtSaudacaoThird);
        EditText edtCor = findViewById(R.id.edtCor);
        Button btnEnviarCor = findViewById(R.id.btnEnviarCor);

        // 1. Receber o nome da Home
        String nome = getIntent().getStringExtra("NOME_USUARIO");
        if (nome == null || nome.trim().isEmpty()) {
            nome = "Visitante";
        }
        txtSaudacao.setText("Olá, " + nome + "! Qual sua cor favorita?");

        // 2. Devolver a cor usando setResult e finish()
        btnEnviarCor.setOnClickListener(v -> {
            String cor = edtCor.getText().toString().trim();
            if (cor.isEmpty()) {
                cor = "Não informada";
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra("COR_RETORNADA", cor);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}