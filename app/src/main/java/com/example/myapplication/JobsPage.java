package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Adapter.JobAdapter;
import com.example.myapplication.model.Job;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class JobsPage extends AppCompatActivity {
    private BottomNavigationView bottomNavigationView;

    private RecyclerView recyclerView;
    private JobAdapter JobAdapter;
    private List<Job> jobLists;
    private EditText search;
    private ImageView searchB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_jobs);

        search = findViewById(R.id.jobs_search);
        searchB = findViewById(R.id.jobs_searchB);
        recyclerView = findViewById((R.id.jobs_recyclerview));
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        jobLists = new ArrayList<>();
        readJobs();
        JobAdapter = new JobAdapter(this, jobLists);
        recyclerView.setAdapter(JobAdapter);


        searchB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                readJobs();
            }
        });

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

    private void readJobs() {
        jobLists.clear();
        CollectionReference ref = FirebaseFirestore.getInstance().collection("Jobs");
        ref.get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            Job job = documentSnapshot.toObject(Job.class);
                            // if(!search.getText().toString().isEmpty())
                            if (job.getJobname().contains(search.getText().toString().trim()))
                                jobLists.add(job);
                        }
                        JobAdapter.notifyDataSetChanged();
                    }                });
    }

}