package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.model.User;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class SignUpPagef extends AppCompatActivity {
    FirebaseAuth auth;
    public FirebaseFirestore db = FirebaseFirestore.getInstance();
    public CollectionReference userRef = db.collection("Users");
    String id, name, phoneNumber, cv, city, email, password, password2, imageview;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_signupf);

    }


    public void SignUp(View view) {
        auth = FirebaseAuth.getInstance();
        Bundle exrtas = getIntent().getExtras();

        name = String.valueOf(exrtas.get("name"));
        phoneNumber = String.valueOf(exrtas.get("phoneNumber"));
        cv = String.valueOf(exrtas.get("cv"));
        city = String.valueOf(exrtas.get("city"));
        imageview = String.valueOf(exrtas.get("imageUri"));
        email = get(R.id.SiuF_E);
        password = get(R.id.Siuf_P);
        password2 = get(R.id.Siuf_PR);

        if (email.isEmpty() || password.isEmpty() || password2.isEmpty()) {
            Toast.makeText(this, "Empty Fields!", Toast.LENGTH_SHORT).show();
        } else {
            if (!password.equals(password2))
                Toast.makeText(this, "Passwords don't match!", Toast.LENGTH_SHORT).show();
            else {
                auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(this, (task) -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "user generated", Toast.LENGTH_LONG).show();
                        id = FirebaseAuth.getInstance().getCurrentUser().getUid();
                        Log.d("SignUpPagef=", name + " ," + phoneNumber + " ," + city + " ," + cv);
                        User user = new User(id, name,phoneNumber, email, city, cv, imageview);

                        userRef.document(id).set(user)
                                .addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        Log.d("SignUpPagef", "user" + " => " + user.toString());

                                        Toast.makeText(SignUpPagef.this, "sign up successed", Toast.LENGTH_SHORT).show();
                                        homePage.cUser = user;
                                        Intent intent = new Intent(SignUpPagef.this, homePage.class);
                                        startActivity(intent);
                                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                        finish();
                                      }                                })
                                .addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                        Toast.makeText(SignUpPagef.this, "Error", Toast.LENGTH_SHORT).show();
                                        Log.w("SignUpPagef", "Error adding user.", task.getException());
                                    }                                });
                    } else {
                        Toast.makeText(this, task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });            }        }    }





    public String get(@IdRes int id) {
        EditText txt = (EditText) findViewById(id);
        return txt.getText().toString().trim();
    }


}



