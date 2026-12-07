package com.example.myapplication;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.model.Job;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.squareup.picasso.Picasso;

public class editJobPage extends AppCompatActivity {
    String id;
    EditText ecompanyname, ejobname, elocation, ehours, edescription;
    Job cjob;
ImageView profileimage;
    CollectionReference collectionReference = FirebaseFirestore.getInstance().collection("Jobs");
    DocumentReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_editjob);

        Bundle exrtas = getIntent().getExtras();


        ecompanyname = findViewById(R.id.edj_companyname);
        ejobname = findViewById(R.id.edj_jobname);
        elocation = findViewById(R.id.edj_location);
        ehours = findViewById(R.id.edj_hours);
        edescription = findViewById(R.id.edj_description);
        profileimage = findViewById(R.id.edj_photo);

        ProgressDialog progressBar = new ProgressDialog(editJobPage.this);
        progressBar.setMessage("loading ...");
        progressBar.show();

        id = String.valueOf(exrtas.get("jobId"));
        ref = collectionReference.document(id);

        ref.get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        cjob = documentSnapshot.toObject(Job.class);
                        Log.d("editJobPage", "current job" + " => " + cjob.toString());
                        ecompanyname.setText(cjob.getCompanyname());
                        ejobname.setText(cjob.getJobname());
                        elocation.setText(cjob.getLocation());
                        ehours.setText(cjob.getHours());
                        edescription.setText(cjob.getDescription());
                        Picasso.get().load(homePage.cUser.getImageUrl()).into(profileimage);
                        progressBar.dismiss();
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("editJobPage", "Error finding current job", e);
                    }
                });

    }

    public void updatejob(View view) {

        cjob.setCompanyname(ecompanyname.getText().toString());
        cjob.setJobname(ejobname.getText().toString());
        cjob.setLocation(elocation.getText().toString());
        cjob.setHours(ehours.getText().toString());
        cjob.setDescription(edescription.getText().toString());

        ref.set(cjob)
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Toast.makeText(editJobPage.this, "job updated", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(editJobPage.this, ProfilePage.class));
                        finish();
                    }                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(editJobPage.this, "Error", Toast.LENGTH_SHORT).show();
                        Log.d("editJobPage", e.toString());
                    }
                });    }

    public void back(View view) {
        startActivity(new Intent(this, ProfilePage.class));
    }

}