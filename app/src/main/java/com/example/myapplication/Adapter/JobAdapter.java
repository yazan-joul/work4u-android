package com.example.myapplication.Adapter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.ApplyToJobPage;
import com.example.myapplication.MainActivity;
import com.example.myapplication.R;
import com.example.myapplication.model.Job;
import com.example.myapplication.model.User;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class JobAdapter extends RecyclerView.Adapter<JobAdapter.ViewHolder> {
    public Context mContext;
    public List<Job> mJob;
    private FirebaseUser firebaseUser;
    DocumentReference userRef = FirebaseFirestore.getInstance().collection("Users")
            .document(FirebaseAuth.getInstance().getCurrentUser().getUid());

    public JobAdapter(Context mContext, List<Job> mJob) {
        this.mContext = mContext;
        this.mJob = mJob;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.job_item, viewGroup, false);
        return new JobAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        firebaseUser = FirebaseAuth.getInstance().getCurrentUser();
        Job job = mJob.get(i);

        viewHolder.description.setText(job.getDescription().toString());
        viewHolder.company_name.setText(job.getCompanyname().toString());
        viewHolder.job_name.setText(job.getJobname().toString());
        viewHolder.location.setText(job.getLocation().toString());
        viewHolder.hours.setText(job.getHours().toString());
        publisherinfo(job.getPublisherid(), viewHolder.profileimage);


        checksaved(viewHolder.save_pic, job, false);

        viewHolder.apply_pic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mContext, ApplyToJobPage.class);
                intent.putExtra("jobId", job.getId());
                mContext.startActivity(intent);
            }
        });

        viewHolder.save_pic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checksaved(viewHolder.save_pic, job, true);
            }
        });


    }

    @Override
    public int getItemCount() {
        return mJob.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView profileimage, save_pic, apply_pic;
        public TextView job_name, company_name, hours, description, location;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            company_name = itemView.findViewById(R.id.job_company_name);
            job_name = itemView.findViewById(R.id.job_name);
            hours = itemView.findViewById(R.id.job_hours);
            description = itemView.findViewById(R.id.job_description);
            profileimage = itemView.findViewById(R.id.appj_profilepic);
            location = itemView.findViewById(R.id.job_location);
            save_pic = itemView.findViewById(R.id.job_save);
            apply_pic = itemView.findViewById(R.id.job_readmore);

        }
    }

    public void checksaved(final ImageView save_pic, final Job job, boolean change) {
        userRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                ArrayList<String> savedjobsList = (ArrayList<String>) documentSnapshot.get("savedjobs");
                if (savedjobsList.contains(job.getId())) {

                    if (!change) {
                        save_pic.setImageResource(R.drawable.ic_saved);
                    } else {
                        userRef.update("savedjobs", FieldValue.arrayRemove(job.getId()))
                                .addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        Toast.makeText(mContext, "job unsaved", Toast.LENGTH_SHORT).show();
                                        save_pic.setImageResource(R.drawable.ic_save);
                                    }
                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                        Toast.makeText(mContext, "error", Toast.LENGTH_SHORT).show();
                                        Log.d("JobAdapter", e.toString());
                                    }
                                });
                        MainActivity.getCUser();
                    }
                } else {
                    if (!change) {
                        save_pic.setImageResource(R.drawable.ic_save);
                    } else {
                        userRef.update("savedjobs", FieldValue.arrayUnion(job.getId()))
                                .addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        Toast.makeText(mContext, "job saved", Toast.LENGTH_SHORT).show();
                                        save_pic.setImageResource(R.drawable.ic_saved);
                                    }
                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                        Toast.makeText(mContext, "error", Toast.LENGTH_SHORT).show();
                                        Log.d("jobsPage mcontext", e.toString());
                                    }
                                });
                        MainActivity.getCUser();
                    }
                }
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Log.w("JobAdapter", e.toString());
            }
        });    }

    private void publisherinfo(final String userid, final ImageView profileimage) {
        DocumentReference ref = FirebaseFirestore.getInstance().collection("Users").document(userid);
        ref.addSnapshotListener(new EventListener<DocumentSnapshot>() {
            @Override
            public void onEvent(@Nullable DocumentSnapshot value, @Nullable FirebaseFirestoreException error) {
                User user = value.toObject(User.class);
                //  username.setText((user.getName()));
                Picasso.get().load(user.getImageUrl()).into(profileimage);
            }
        });

    }


}
