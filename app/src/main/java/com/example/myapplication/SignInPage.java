package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignInPage extends AppCompatActivity {

    EditText email, password;
    FirebaseAuth auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_signin);


        email = findViewById(R.id.Sin_E);
        password = findViewById(R.id.Sin_P);
        auth = FirebaseAuth.getInstance();
    }


    public void signin(View view) {
        String str_email = email.getText().toString();
        String str_password = password.getText().toString();
        if (TextUtils.isEmpty(str_email) || TextUtils.isEmpty(str_password)) {
            Toast.makeText(this, "there is an empty fieldس", Toast.LENGTH_SHORT).show();
        } else {
            auth.signInWithEmailAndPassword(str_email, str_password)
                    .addOnCompleteListener(SignInPage.this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                MainActivity.getCUser();
                                Intent intent = new Intent(SignInPage.this, homePage.class);
                                // Remove the sign-in screens, so Back cannot return to them.
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                startActivity(intent);
                            } else {
                                Toast.makeText(SignInPage.this, "sign in failed", Toast.LENGTH_SHORT).show();
                            }                        }
                    });        }    }


}
//                                DatabaseReference reference = FirebaseDatabase.getInstance().getReference().child("Users")
//                                        .child(auth.getCurrentUser().getUid());
//                                reference.addValueEventListener(new ValueEventListener() {
//                                    @Override
//                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                                        Intent intent = new Intent(SignInPage.this, homePage.class);
//                                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//
//                                        startActivity(intent);
//                                        finish();
//
//                                    }
//
//                                    @Override
//                                    public void onCancelled(@NonNull DatabaseError error) {
//                                    }
//                                });
