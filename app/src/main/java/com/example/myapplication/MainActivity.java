package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.model.User;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;


public class MainActivity extends AppCompatActivity {
    public static FirebaseFirestore db = FirebaseFirestore.getInstance();
    public static DocumentReference cuserRef;


    @Override
    protected void onStart() {
        super.onStart();


        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            getCUser();
            startActivity(new Intent(this, homePage.class));
            finish();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    public static void getCUser() {

        cuserRef = db.collection("Users").document
                (FirebaseAuth.getInstance().getCurrentUser().getUid());

        cuserRef.get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        homePage.cUser = documentSnapshot.toObject(User.class);
                        Log.d("homePage", "current user" + " => "
                                + homePage.cUser.toString());

                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.w("homePage", "Error finding current user", e);

                    }
                });


    }


    public void toSignIn(View view) {
        Intent intent = new Intent(MainActivity.this, SignInPage.class);
        startActivity(intent);
    }

    public void toSignUpF(View view) {
        Intent intent = new Intent(MainActivity.this, SignUpPageS.class);
        startActivity(intent);

    }

}

