package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Adapter.CJobAdapter;
import com.example.myapplication.Adapter.JobAdapter;
import com.example.myapplication.Adapter.PostAdapter;
import com.example.myapplication.Adapter.ProfileAdapter;
import com.example.myapplication.model.Job;
import com.example.myapplication.model.Post;
import com.example.myapplication.model.User;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class ShowPage extends AppCompatActivity {
    String type;
    TextView title;
    FirebaseFirestore db = FirebaseFirestore.getInstance();
    private RecyclerView recyclerView;
    private JobAdapter jobAdapter;
    private CJobAdapter cJobAdapter;
    private ProfileAdapter profileAdapter;
    private PostAdapter postAdapter;
    private List Lists;
    User user;
    String id, jobId;
    ArrayList<String> appliersId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_show);

        Bundle exrtas = getIntent().getExtras();
        type = String.valueOf(exrtas.get("type"));
        id = String.valueOf(exrtas.get("id"));
        jobId = String.valueOf(exrtas.get("jobId"));
        if (id.equals(homePage.currentUserId()))
            user = homePage.cUser;
        else {
            db.collection("Users").document("id").get()
                    .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                        @Override
                        public void onSuccess(DocumentSnapshot documentSnapshot) {
                            user = documentSnapshot.toObject(User.class);
                        }
                    }).addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Log.w("ShowPage", e.toString());
                        }
                    });
        }
        recyclerView = findViewById((R.id.show_recyclerview));
        title = findViewById((R.id.show_title));
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        Lists = new ArrayList<>();

        title.setText(type);

        switch (type) {
            case "Saved jobs":
                readSavedJobs();
                jobAdapter = new JobAdapter(this, Lists);
                recyclerView.setAdapter(jobAdapter);

                break;
            case "Created jobs":
                readCreatedJobs();
                cJobAdapter = new CJobAdapter(this, Lists);
                recyclerView.setAdapter(cJobAdapter);

                break;
            case "User created jobs":
                readCreatedJobs();
                jobAdapter = new JobAdapter(this, Lists);
                recyclerView.setAdapter(jobAdapter);
                break;
            case "posts":
                readPosts();
                postAdapter = new PostAdapter(this, Lists);
                recyclerView.setAdapter(postAdapter);

                break;
            case "appliers":
                readAppliers();
                profileAdapter = new ProfileAdapter(this, Lists);
                recyclerView.setAdapter(profileAdapter);

                break;
        }


    }


    private void readSavedJobs() {
        db.collection("Jobs").get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            if (user.getSavedjobs().contains(documentSnapshot.getId())) {
                                Job job = documentSnapshot.toObject(Job.class);
                                Lists.add(job);
                            }
                        }
                        jobAdapter.notifyDataSetChanged();

                    }
                });

    }


    private void readCreatedJobs() {
        db.collection("Jobs").get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            Job job = documentSnapshot.toObject(Job.class);
                            if (job.getPublisherid().equals(id)) {
                                Lists.add(job);
                            }
                        }
                        if (type.contains("User"))
                            jobAdapter.notifyDataSetChanged();
                        else
                            cJobAdapter.notifyDataSetChanged();

                    }
                });

    }

    private void readPosts() {
        db.collection("Posts").get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            Post post = documentSnapshot.toObject(Post.class);
                            if (post.getPublisher().equals(id)) {
                                Lists.add(post);
                            }

                        }
                        postAdapter.notifyDataSetChanged();

                    }
                });

    }

    private void readAppliers() {
        db.collection("Jobs").document(jobId).get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        Job job = documentSnapshot.toObject(Job.class);
                        appliersId = job.getAppliers();
                        Log.d("ShowPage", "appliers" + " => " + appliersId.toString());

                        for (String id : appliersId) {
                            db.collection("Users").document(id).get()
                                    .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                                        @Override
                                        public void onSuccess(DocumentSnapshot documentSnapshot) {
                                            User user = documentSnapshot.toObject(User.class);
                                            Log.d("AppliersPage", user.toString());
                                            Lists.add(user);
                                            profileAdapter.notifyDataSetChanged();
                                        }                                    })
                                    .addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@NonNull Exception e) {
                                            Log.d("AppliersPage", e.toString());
                                        }                                    });
                        }                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("AppliersPage", "Error", e);
                    }
                });
    }



}