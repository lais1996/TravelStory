package de.fh_zwickau.mobileanwendungproject.InsideApp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

import java.util.ArrayList;

import de.fh_zwickau.mobileanwendungproject.Adapter.Post_adapter;
import de.fh_zwickau.mobileanwendungproject.Model.Post_model;
import de.fh_zwickau.mobileanwendungproject.R;

public class Feed extends AppCompatActivity {

    ListView feed_list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feed_list);

        feed_list=findViewById(R.id.feed_list);

        ArrayList<Post_model>model=new ArrayList<>();
        model.add(new Post_model(R.drawable.th,"Mohamad","my life is..."));
        model.add(new Post_model(R.drawable.th,"Ammar","my life is..."));
        model.add(new Post_model(R.drawable.th,"Aymen","ya3tik al3sba"));
        model.add(new Post_model(R.drawable.th,"Smir","my life is..."));
        model.add(new Post_model(R.drawable.th,"Sara","my life is..."));


        Post_adapter postAdapter=new Post_adapter(R.layout.activity_feed,model,getApplicationContext());
        feed_list.setAdapter(postAdapter);
    }
}