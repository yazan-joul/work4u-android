package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Adapter.JobAdapter;
import com.example.myapplication.Adapter.PostAdapter;
import com.example.myapplication.model.Job;
import com.example.myapplication.model.Post;
import com.example.myapplication.model.User;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class UserProfile extends AppCompatActivity {
    Button button1, button2;
    TextView tname, temail, tphonenumber, tcity, tcv;
    ImageView imageView;
    private RecyclerView recyclerView, recyclerView2;
    private JobAdapter JobAdapter;
    private PostAdapter postAdapter;
    private List<Job> jobLists;
    private List<Post> postLists;
    User user;
    String userid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_userprofile);

        imageView = findViewById(R.id.uprf_photo);
        tname = findViewById(R.id.uprf_name);
        temail = findViewById(R.id.uprf_email);
        tphonenumber = findViewById(R.id.uprf_phn);
        tcity = findViewById(R.id.uprf_city);
        tcv = findViewById(R.id.uprf_cv);
        button1 = findViewById(R.id.uprf_b1);
        button2 = findViewById(R.id.uprf_b2);


        Bundle exrtas = getIntent().getExtras();

        userid = String.valueOf(exrtas.get("userId"));


        FirebaseFirestore.getInstance().collection("Users").document(userid)
                .get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        user = documentSnapshot.toObject(User.class);
                        Log.d("UserProfile", "getting user data succeeded" + user.toString());
                        Picasso.get().load(user.getImageUrl()).into(imageView);
                        tname.setText(user.getName());
                        tcity.setText(user.getCity());
                        tcv.setText(user.getCv());
                        tphonenumber.setText(user.getPhone_number());
                        temail.setText(user.getEmail());
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("UserProfile", e.toString());
                    }
                });




        // View view = inflater.inflate(R.layout.page_profile,container,false);
        recyclerView = findViewById((R.id.uprf_recycleview));
        recyclerView2 = findViewById((R.id.uprf_recycleview2));
        recyclerView.setHasFixedSize(true);
        recyclerView2.setHasFixedSize(true);
//       /        linearLayoutManager.setStackFromEnd(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        postLists = new ArrayList<>();
        jobLists = new ArrayList<>();
        readPosts();
        readJobs();
        postAdapter = new PostAdapter(this, postLists);
        JobAdapter = new JobAdapter(this, jobLists);
        recyclerView2.setAdapter(postAdapter);
        recyclerView.setAdapter(JobAdapter);


    }

    private void readPosts() {
        CollectionReference ref = FirebaseFirestore.getInstance().collection("Posts");
        ref.get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            Post post = documentSnapshot.toObject(Post.class);
                            if (post.getPublisher().equals(userid)) {
                                postLists.add(post);
                                break;
                            }
                        }
                        if (postLists.isEmpty())
                            button1.setVisibility(View.INVISIBLE);
                        postAdapter.notifyDataSetChanged();
                    }
                });

    }

    private void readJobs() {
        CollectionReference ref = FirebaseFirestore.getInstance().collection("Jobs");
        ref.get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            Job job = documentSnapshot.toObject(Job.class);
                            if (job.getPublisherid().equals(userid)) {
                                jobLists.add(job);
                                break;
                            }
                        }
                        if (jobLists.isEmpty())
                            button2.setVisibility(View.INVISIBLE);
                        JobAdapter.notifyDataSetChanged();
                    }
                });

    }


    public void showcreatedjobs(View view) {
        Intent intent = new Intent(this, ShowPage.class);
        intent.putExtra("type", "User created jobs");
        intent.putExtra("id", userid);
        startActivity(intent);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        finish();
    }


    public void showposts(View view) {
        Intent intent = new Intent(this, ShowPage.class);
        intent.putExtra("type", "posts");
        intent.putExtra("id", userid);
        startActivity(intent);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        finish();
    }


}