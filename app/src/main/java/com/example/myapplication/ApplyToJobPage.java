package com.example.myapplication;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.model.Job;
import com.example.myapplication.model.User;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.squareup.picasso.Picasso;

public class ApplyToJobPage extends AppCompatActivity {
    DocumentReference jobRef;
    TextView ecompanyname, ejobname, elocation, ehours, edescription;
    Job job;
    ImageView profileimage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_applytojob);
        Bundle exrtas = getIntent().getExtras();
        jobRef = FirebaseFirestore.getInstance().collection("Jobs").document(String.valueOf(exrtas.get("jobId")));


        ecompanyname = findViewById(R.id.appj_company_name);
        ejobname = findViewById(R.id.appj_jobname);
        elocation = findViewById(R.id.appj_location);
        ehours = findViewById(R.id.appj_hours);
        edescription = findViewById(R.id.appj_description);
        profileimage = findViewById(R.id.appj_profilepic);

        ProgressDialog progressBar = new ProgressDialog(ApplyToJobPage.this);
        progressBar.setMessage("loading ...");
        progressBar.show();

        jobRef.get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        job = documentSnapshot.toObject(Job.class);
                        Log.d("ApplyToJobPage", job.toString());
                        ecompanyname.setText(job.getCompanyname());
                        ejobname.setText(job.getJobname());
                        elocation.setText(job.getLocation());
                        ehours.setText(job.getHours());
                        edescription.setText(job.getDescription());

                        FirebaseFirestore.getInstance().collection("Users")
                                .document(job.getPublisherid()).get()
                                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                                    @Override
                                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                                        Picasso.get().load(documentSnapshot.toObject(User.class).getImageUrl()).into(profileimage);

                                    }
                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                        Log.w("ApllyToJob", e.toString());
                                    }
                                });

                        progressBar.dismiss();

                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.d("ApplyToJobPage", e.toString());

                    }
                });


    }


    public void apply(View view) {
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        jobRef.update("appliers", FieldValue.arrayUnion(userId))
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Toast.makeText(ApplyToJobPage.this, "applied successfuly", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(ApplyToJobPage.this, JobsPage.class);
                        startActivity(intent);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        finish();                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(ApplyToJobPage.this, "error", Toast.LENGTH_SHORT).show();
                        Log.d("ApplyToJobPage", e.toString());
                    }                });

    }

    public void back(View view) {
        startActivity(new Intent(this, JobsPage.class));
    }


}