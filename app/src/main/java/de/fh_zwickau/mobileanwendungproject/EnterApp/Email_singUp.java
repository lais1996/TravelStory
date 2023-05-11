package de.fh_zwickau.mobileanwendungproject.EnterApp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import de.fh_zwickau.mobileanwendungproject.InsideApp.Feed;
import de.fh_zwickau.mobileanwendungproject.R;

public class Email_singUp extends AppCompatActivity {

    Button create_btn;
    Intent intent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email_sing_up);

        create_btn=findViewById(R.id.create_btn);

        create_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              intent=new Intent(getApplicationContext(), Feed.class) ;
              startActivity(intent);
            }
        });

    }
}