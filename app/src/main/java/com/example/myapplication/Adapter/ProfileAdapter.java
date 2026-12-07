package com.example.myapplication.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.UserProfile;
import com.example.myapplication.model.User;
import com.squareup.picasso.Picasso;

import java.util.List;

public class ProfileAdapter extends RecyclerView.Adapter<ProfileAdapter.ViewHolder> {
    public Context mContext;
    public List<User> mUser;

    public ProfileAdapter(Context mContext, List<User> mUser) {
        this.mContext = mContext;
        this.mUser = mUser;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.profile_item, viewGroup, false);
        return new ProfileAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        User user = mUser.get(i);

        viewHolder.name.setText(user.getName());
        viewHolder.city.setText(user.getCity());
        viewHolder.cv.setText(user.getCv());
        viewHolder.email.setText(user.getEmail());
        viewHolder.phonenumber.setText(user.getPhone_number());
        Picasso.get().load(user.getImageUrl()).into(viewHolder.profileimage);


        viewHolder.toprofile_pic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //******
                Intent intent = new Intent(mContext, UserProfile.class);
                intent.putExtra("userId", user.getId());
                mContext.startActivity(intent);
            }
        });


    }

    @Override
    public int getItemCount() {
        return mUser.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView profileimage, toprofile_pic;
        public TextView name, email, city, phonenumber, cv;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.user_name);
            email = itemView.findViewById(R.id.user_email);
            city = itemView.findViewById(R.id.user_city);
            cv = itemView.findViewById(R.id.user_cv);
            phonenumber = itemView.findViewById(R.id.user_phonenumber);
            profileimage = itemView.findViewById(R.id.user_photo);
            toprofile_pic = itemView.findViewById(R.id.user_profile);

        }
    }


}
