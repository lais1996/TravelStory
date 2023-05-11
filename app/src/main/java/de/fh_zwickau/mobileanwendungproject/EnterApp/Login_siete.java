package de.fh_zwickau.mobileanwendungproject.EnterApp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import de.fh_zwickau.mobileanwendungproject.EnterApp.Email_singUp;
import de.fh_zwickau.mobileanwendungproject.R;


public class Login_siete extends AppCompatActivity {

    TextView creat;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_siete);


        creat=findViewById(R.id.Create);

        creat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                intent=new Intent(getApplicationContext(), Email_singUp.class);
                startActivity(intent);
            }
        });
    }
}