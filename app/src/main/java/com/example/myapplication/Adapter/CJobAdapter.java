package com.example.myapplication.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.ShowPage;
import com.example.myapplication.editJobPage;
import com.example.myapplication.model.Job;
import com.example.myapplication.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.squareup.picasso.Picasso;

import java.util.List;

public class CJobAdapter extends RecyclerView.Adapter<CJobAdapter.ViewHolder> {
    public Context mContext;
    public List<Job> mCJob;

    public CJobAdapter(Context mContext, List<Job> mCJob) {
        this.mContext = mContext;
        this.mCJob = mCJob;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.createdjob_item, viewGroup, false);
        return new CJobAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        Job job = mCJob.get(i);

        viewHolder.description.setText(job.getDescription());
        viewHolder.company_name.setText(job.getCompanyname());
        viewHolder.job_name.setText(job.getJobname());
        viewHolder.location.setText(job.getLocation());
        viewHolder.hours.setText(job.getHours());
        publisherinfo(job.getPublisherid(), viewHolder.profileimage);

        viewHolder.edit_pic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mContext, editJobPage.class);
                intent.putExtra("jobId", job.getId());
                mContext.startActivity(intent);
            }        });

        viewHolder.appliers_pic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mContext, ShowPage.class);
                intent.putExtra("jobId", job.getId());
                intent.putExtra("type", "appliers");
                mContext.startActivity(intent);
            }        });
    }

    @Override
    public int getItemCount() {
        return mCJob.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView profileimage, edit_pic, appliers_pic;
        public TextView job_name, company_name, hours, description, location;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            appliers_pic = itemView.findViewById(R.id.cjob_appliers);
            edit_pic = itemView.findViewById(R.id.cjob_edit);
            company_name = itemView.findViewById(R.id.cjob_company_name);
            job_name = itemView.findViewById(R.id.cjob_name);
            hours = itemView.findViewById(R.id.cjob_hours);
            description = itemView.findViewById(R.id.cjob_description);
            profileimage = itemView.findViewById(R.id.cjob_profilepic);
            location = itemView.findViewById(R.id.cjob_location);
        }
    }

    private void publisherinfo(final String userid, final ImageView profileimage) {
        DocumentReference ref = FirebaseFirestore.getInstance().collection("Users").document(userid);
        ref.addSnapshotListener(new EventListener<DocumentSnapshot>() {
            @Override
            public void onEvent(@Nullable DocumentSnapshot value, @Nullable FirebaseFirestoreException error) {
                User user = value.toObject(User.class);
                Picasso.get().load(user.getImageUrl()).into(profileimage);
            }
        });        }

}
