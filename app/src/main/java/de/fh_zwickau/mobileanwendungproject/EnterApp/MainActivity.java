package de.fh_zwickau.mobileanwendungproject.EnterApp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import de.fh_zwickau.mobileanwendungproject.EnterApp.Login_siete;
import de.fh_zwickau.mobileanwendungproject.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        new Handler().postDelayed(new Runnable(){
            @Override
            public void run() {
                Intent intent = new Intent(getApplicationContext(),
                        Login_siete.class);
                startActivity(intent);
                finish();
            }
        },3000);
    }
}