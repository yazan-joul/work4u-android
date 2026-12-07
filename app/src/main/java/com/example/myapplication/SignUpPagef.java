package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.IdRes;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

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
                        uploadPhoto(Uri.parse(imageview));
                    } else {
                        Toast.makeText(this, task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });            }        }    }

    // Runs after the account is created, so a signed-in user does the upload.
    private void uploadPhoto(Uri photo) {
        String extension = MimeTypeMap.getSingleton()
                .getExtensionFromMimeType(getContentResolver().getType(photo));
        StorageReference file = FirebaseStorage.getInstance().getReference("uploads")
                .child(System.currentTimeMillis() + "." + extension);

        file.putFile(photo)
                .addOnSuccessListener(snapshot -> file.getDownloadUrl()
                        .addOnSuccessListener(url -> saveUser(url.toString()))
                        .addOnFailureListener(this::cancelSignUp))
                .addOnFailureListener(this::cancelSignUp);
    }

    private void saveUser(String imageUrl) {
        User user = new User(id, name, phoneNumber, email, city, cv, imageUrl);

        userRef.document(id).set(user)
                .addOnSuccessListener(unused -> {
                    Log.d("SignUpPagef", "user" + " => " + user.toString());

                    Toast.makeText(this, "sign up successed", Toast.LENGTH_SHORT).show();
                    homePage.cUser = user;
                    Intent intent = new Intent(this, homePage.class);
                    // Flags must be set before startActivity. These remove the
                    // sign-up screens, so Back cannot return to them.
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(this::cancelSignUp);
    }

    // An account with no profile would break the app and keep the email taken,
    // so delete it and let the user try again.
    private void cancelSignUp(Exception e) {
        Log.w("SignUpPagef", "Sign up failed", e);
        Toast.makeText(this, "Sign up failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        auth.getCurrentUser().delete();
    }




    public String get(@IdRes int id) {
        EditText txt = (EditText) findViewById(id);
        return txt.getText().toString().trim();
    }


}



