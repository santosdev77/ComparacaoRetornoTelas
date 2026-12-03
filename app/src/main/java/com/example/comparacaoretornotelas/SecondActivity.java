package com.example.comparacaoretornotelas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView txtSaudacao = findViewById(R.id.txtSaudacaoSecond);
        EditText edtCidade = findViewById(R.id.edtCidade);
        Button btnEnviarCidade = findViewById(R.id.btnEnviarCidade);

        // 1. Receber o nome da Home
        String nome = getIntent().getStringExtra("NOME_USUARIO");
        if (nome == null || nome.trim().isEmpty()) {
            nome = "Visitante";
        }
        txtSaudacao.setText("Olá, " + nome + "! Informe sua cidade:");

        // 2. Devolver a cidade abrindo a Home novamente com startActivity
        final String nomeParaManter = nome;
        btnEnviarCidade.setOnClickListener(v -> {
            String cidade = edtCidade.getText().toString().trim();
            if (cidade.isEmpty()) {
                cidade = "Não informada";
            }

            Intent intent = new Intent(SecondActivity.this, MainActivity.class);
            intent.putExtra("CIDADE_RETORNADA", cidade);
            intent.putExtra("NOME_MANTIDO", nomeParaManter);
            startActivity(intent);
        });
    }
}