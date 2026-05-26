package br.com.senacrs.appagenda;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText edNome;
    private EditText edCpf;
    private EditText edTelefone;
    private Button btSalvar;
    private PessoaDAO dao;
    private Pessoa pessoa = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edNome = findViewById(R.id.edNome);
        edCpf = findViewById(R.id.edCpf);
        edTelefone = findViewById(R.id.edTelefone);
        btSalvar = findViewById(R.id.btSalvar);
        dao = new PessoaDAO(this);

        Intent it = getIntent();
        if (it.hasExtra("pessoa")) {
            pessoa = (Pessoa) it.getSerializableExtra("pessoa");
            edNome.setText(pessoa.getNome());
            edCpf.setText(pessoa.getCpf());
            edTelefone.setText(pessoa.getTelefone());
            btSalvar.setText("Atualizar");
        }
    }

    public void salvar(View view) {
        if (pessoa == null) {
            Pessoa novaPessoa = new Pessoa();
            novaPessoa.setNome(edNome.getText().toString());
            novaPessoa.setCpf(edCpf.getText().toString());
            novaPessoa.setTelefone(edTelefone.getText().toString());

            long id = dao.inserir(novaPessoa);
            Toast.makeText(this, "Pessoa inserida no ID de numero: " + id, Toast.LENGTH_LONG).show();
        } else {
            pessoa.setNome(edNome.getText().toString());
            pessoa.setCpf(edCpf.getText().toString());
            pessoa.setTelefone(edTelefone.getText().toString());

            dao.atualizar(pessoa);
            Toast.makeText(this, pessoa.getNome() + ", atualizado com sucesso!", Toast.LENGTH_LONG).show();
        }

        finish();
    }

    @Override
    protected void onDestroy() {
        dao.fechar();
        super.onDestroy();
    }
}
