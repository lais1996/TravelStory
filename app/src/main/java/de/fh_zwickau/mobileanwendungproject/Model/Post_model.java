package de.fh_zwickau.mobileanwendungproject.Model;

public class Post_model {

    int admin_img;
    String post_descreption,admin_name;


    public Post_model(int admin_img, String admin_name, String post_descreption){
        this.admin_img=admin_img;
        this.admin_name=admin_name;
        this.post_descreption=post_descreption;
    }


    public int getAdmin_img() {
        return admin_img;
    }

    public void setAdmin_img(int admin_img) {
        this.admin_img = admin_img;
    }

    public String getPost_descreption() {
        return post_descreption;
    }

    public void setPost_descreption(String post_descreption) {
        this.post_descreption = post_descreption;
    }

    public String getAdmin_name() {
        return admin_name;
    }

    public void setAdmin_name(String admin_name) {
        this.admin_name = admin_name;
    }
}
