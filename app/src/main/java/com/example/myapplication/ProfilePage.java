package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Adapter.CJobAdapter;
import com.example.myapplication.Adapter.JobAdapter;
import com.example.myapplication.Adapter.PostAdapter;
import com.example.myapplication.model.Job;
import com.example.myapplication.model.Post;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class ProfilePage extends AppCompatActivity {
    Button button1, button2,button3;
    TextView tname, temail, tphonenumber, tcity, tcv, tposts,tcjobs,tsjobs;
    ImageView imageView;
    BottomNavigationView bottomNavigationView;
    private RecyclerView recyclerView,recyclerView2,recyclerView3;
    private CJobAdapter cJobAdapter;
    private JobAdapter JobAdapter;
    private PostAdapter postAdapter;
    private List<Job> cjobLists, jobLists;
    private List<Post> postLists;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_profile);

        imageView = findViewById(R.id.prf_photo);
        tname = findViewById(R.id.prf_name);
        temail = findViewById(R.id.prf_email);
        tphonenumber = findViewById(R.id.prf_phn);
        tcity = findViewById(R.id.prf_city);
        tcv = findViewById(R.id.prf_cv);
        button1 = findViewById(R.id.prf_b1);
        button2 = findViewById(R.id.prf_b2);
        button3 = findViewById(R.id.prf_b3);
        tcjobs = findViewById(R.id.prf_cjobs);
        tsjobs = findViewById(R.id.prf_sjobs);
        tposts = findViewById(R.id.prf_posts);

        Picasso.get().load(homePage.cUser.getImageUrl()).into(imageView);
        tname.setText(homePage.cUser.getName());
        tcity.setText(homePage.cUser.getCity());
        tcv.setText(homePage.cUser.getCv());
        tphonenumber.setText(homePage.cUser.getPhone_number());
        temail.setText(homePage.cUser.getEmail());

        recyclerView = findViewById((R.id.prf_recycleview));
        recyclerView2 = findViewById((R.id.prf_recycleview2));
        recyclerView3 = findViewById((R.id.prf_recycleview3));
        recyclerView.setHasFixedSize(true);
        recyclerView2.setHasFixedSize(true);
        recyclerView3.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        recyclerView3.setLayoutManager(new LinearLayoutManager(this));
        cjobLists = new ArrayList<>();
        jobLists = new ArrayList<>();
        postLists = new ArrayList<>();
        readCJobs();
        readSavedJobs();
        readPosts();
        cJobAdapter = new CJobAdapter(this, cjobLists);
        JobAdapter = new JobAdapter(this, jobLists);
        postAdapter = new PostAdapter(this, postLists);
        recyclerView.setAdapter(cJobAdapter);
        recyclerView2.setAdapter(JobAdapter);
        recyclerView3.setAdapter(postAdapter);

        bottomNavigationView = findViewById(R.id.bottom_navigation);


        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_home:
                        Intent intent1 = new Intent(getApplicationContext(), homePage.class);
                        startActivity(intent1);
                        intent1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        finish();
                        break;
                    case R.id.action_profile:
                        ;
                        Intent intent = new Intent(getApplicationContext(), ProfilePage.class);
                        startActivity(intent);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        finish();
                        break;
                    case R.id.action_job:
                        Intent intent2 = new Intent(getApplicationContext(), JobsPage.class);
                        startActivity(intent2);
                        intent2.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        finish();
                        break;
                }
                return true;
            }
        });


    }

    private void readCJobs() {
        CollectionReference ref = FirebaseFirestore.getInstance().collection("Jobs");
        ref.get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        String id = FirebaseAuth.getInstance().getCurrentUser().getUid();
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            Job job = documentSnapshot.toObject(Job.class);
                            if (job.getPublisherid().equals(id)) {
                                cjobLists.add(job);
                                break;
                            }                        }
                        if (cjobLists.isEmpty()){
                            button1.setVisibility(View.INVISIBLE);
                        recyclerView.setVisibility(View.INVISIBLE);
                        }
                        cJobAdapter.notifyDataSetChanged();
                    }
                });    }

    private void readSavedJobs() {
        Log.d("USER", homePage.cUser.toString());
        CollectionReference ref = FirebaseFirestore.getInstance().collection("Jobs");
        ref.get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            if (homePage.cUser.getSavedjobs().contains(documentSnapshot.getId())) {
                                Job job = documentSnapshot.toObject(Job.class);
                                jobLists.add(job);
                                break;
                            }                        }
                        if (jobLists.isEmpty()){
                            button2.setVisibility(View.INVISIBLE);
                        recyclerView2.setVisibility(View.INVISIBLE);
                        tsjobs.setVisibility(View.INVISIBLE);}
                        JobAdapter.notifyDataSetChanged();
                    }
                });    }


    public void toeditprofile(View view) {
        Intent intent = new Intent(this, ProfilePageEdit.class);
        startActivity(intent);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

    }
    public void signout(View view) {
        FirebaseAuth.getInstance().signOut();
        Intent intent = new Intent(this, MainActivity.class);
        // Flags must be set before startActivity. These remove every signed-in
        // screen, so Back cannot return to them after signing out.
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
        Toast.makeText(ProfilePage.this, "log out successfully"
                , Toast.LENGTH_SHORT).show();    }


    public void toaddjob(View view) {
        Intent intent = new Intent(this, addJobPage.class);
        startActivity(intent);

    }

    public void showcreatedjobs(View view) {
        Intent intent = new Intent(this, ShowPage.class);
        intent.putExtra("type", "Created jobs");
        intent.putExtra("id", homePage.currentUserId());
        startActivity(intent);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        finish();
    }
    public void showposts(View view) {
        Intent intent = new Intent(this, ShowPage.class);
        intent.putExtra("type", "posts");
        intent.putExtra("id", homePage.currentUserId());
        startActivity(intent);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        finish();
    }

    public void showsavedjobs(View view) {
        Intent intent = new Intent(this, ShowPage.class);
        intent.putExtra("type", "Saved jobs");
        intent.putExtra("id", homePage.currentUserId());
        startActivity(intent);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        finish();
    }


    private void readPosts() {
        FirebaseFirestore.getInstance().collection("Posts").get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            Post post = documentSnapshot.toObject(Post.class);
                            if (post.getPublisher().equals(homePage.currentUserId())) {
                                postLists.add(post);
                                break;
                            }                        }
                        if (postLists.isEmpty()){
                            button3.setVisibility(View.INVISIBLE);
                            recyclerView3.setVisibility(View.INVISIBLE);
                            tposts.setVisibility(View.INVISIBLE);}
                        postAdapter.notifyDataSetChanged();
                    }                });
    }

}