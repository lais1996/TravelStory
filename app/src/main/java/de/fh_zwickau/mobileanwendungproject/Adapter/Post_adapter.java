package de.fh_zwickau.mobileanwendungproject.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

import de.fh_zwickau.mobileanwendungproject.Model.Post_model;
import de.fh_zwickau.mobileanwendungproject.R;

public class Post_adapter extends BaseAdapter {
    int ressource;
    ArrayList<Post_model> model;
    Context context;

    public Post_adapter(int ressource, ArrayList<Post_model> model, Context context) {
        this.ressource = ressource;
        this.model = model;
        this.context = context;
    }

    @Override
    public int getCount() {
        return model.size();
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v=convertView;
        if(v==null){
            v= LayoutInflater.from(context).inflate(ressource,null,false);
        }
        ImageView admin_img=v.findViewById(R.id.image);
        TextView admin_name=v.findViewById(R.id.admin_name);
        TextView post_descreption=v.findViewById(R.id.post_descreption);
        admin_img.setImageResource(model.get(position).getAdmin_img());
        admin_name.setText(model.get(position).getAdmin_name());
        post_descreption.setText(model.get(position).getPost_descreption());
        return v;
    }
}
