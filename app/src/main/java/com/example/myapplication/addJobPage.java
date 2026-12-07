package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.model.Job;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.squareup.picasso.Picasso;

public class addJobPage extends AppCompatActivity {
    ImageView profileimage;
    EditText ecompanyname, ejobname, elocation, ehours, edescription;
    TextView tusername;

    private FirebaseFirestore db = FirebaseFirestore.getInstance();
    private CollectionReference jobRef = db.collection("Jobs");
    private DocumentReference ref = jobRef.document();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_addjob);

        profileimage = findViewById(R.id.adj_profileimage);
        ecompanyname = findViewById(R.id.adj_companyname);
        ejobname = findViewById(R.id.adj_jobname);
        elocation = findViewById(R.id.adj_location);
        ehours = findViewById(R.id.adj_hours);
        edescription = findViewById(R.id.adj_description);
        tusername = findViewById(R.id.adj_username);
        tusername.setText(homePage.cUser.getName());
        Picasso.get().load(homePage.cUser.getImageUrl()).into(profileimage);

    }


    public void addjob(View view) {

        String companyname = ecompanyname.getText().toString();
        String jobname = ejobname.getText().toString();
        String location = elocation.getText().toString();
        String hours = ehours.getText().toString();
        String description = edescription.getText().toString();

        Job job = new Job(FirebaseAuth.getInstance().getCurrentUser().getUid()
                , companyname, jobname, location, hours, description, ref.getId());
        ref.set(job)
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Toast.makeText(addJobPage.this, "job added", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(addJobPage.this, ProfilePage.class));
                        finish();                       }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(addJobPage.this, "Error", Toast.LENGTH_SHORT).show();
                        Log.d("addJobPage", e.toString());
                    }
                });      }


    public void back(View view) {
        startActivity(new Intent(this, ProfilePage.class));
    }

}