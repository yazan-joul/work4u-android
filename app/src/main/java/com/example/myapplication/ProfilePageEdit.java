package com.example.myapplication;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.StorageTask;
import com.google.firebase.storage.UploadTask;
import com.squareup.picasso.Picasso;

import java.util.HashMap;
import java.util.Map;

public class ProfilePageEdit extends AppCompatActivity {
    EditText ename, eemail, ephonenumber, ecity, ecv;
    private Uri mImageUri;
    private final int PICK_IMAGE_REQUEST = 1;
    private StorageReference mStorageRef;
    private StorageTask mUploadTask;
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_profile__edit);

        ename = findViewById(R.id.prfEd_name);
        eemail = findViewById(R.id.prfEd_email);
        ephonenumber = findViewById(R.id.prfEd_phn);
        ecity = findViewById(R.id.prfEd_city);
        ecv = findViewById(R.id.prfEd_cv);
        imageView = findViewById(R.id.prfEd_photo);

        ename.setText(homePage.cUser.getName());
        ecity.setText(homePage.cUser.getCity());
        ecv.setText(homePage.cUser.getCv());
        ephonenumber.setText(homePage.cUser.getPhone_number());
        eemail.setText(homePage.cUser.getEmail());
        Picasso.get().load(homePage.cUser.getImageUrl()).into(imageView);


        mStorageRef = FirebaseStorage.getInstance().getReference("uploads");


    }

    public void backtoProfile(View view) {
        Intent intent  =new Intent(this, ProfilePage.class);
        startActivity(intent);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        finish();
    }

    public void editProfile(String imageUri) {
        String id = FirebaseAuth.getInstance().getCurrentUser().getUid();
        ProgressDialog progressBar = new ProgressDialog(ProfilePageEdit.this);
        progressBar.setMessage("loading ...");
        progressBar.show();

        // Update only the fields on this screen. Writing a whole new User would
        // replace the record and erase the saved jobs.
        Map<String, Object> changes = new HashMap<>();
        changes.put("name", ename.getText().toString().trim());
        changes.put("phone_number", ephonenumber.getText().toString().trim());
        changes.put("email", eemail.getText().toString().trim());
        changes.put("city", ecity.getText().toString().trim());
        changes.put("cv", ecv.getText().toString().trim());
        changes.put("imageUrl", imageUri);

        FirebaseFirestore.getInstance().collection("Users").document(homePage.cid).update(changes)
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Toast.makeText(ProfilePageEdit.this, "info updated successfully", Toast.LENGTH_SHORT).show();
                        MainActivity.getCUser();
                        progressBar.dismiss();
                        startActivity(new Intent(ProfilePageEdit.this, ProfilePage.class));
                        finish();

                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(ProfilePageEdit.this, "Error", Toast.LENGTH_SHORT).show();
                        Log.w("ProfilePageEdit", "Error updating info.", e);

                    }
                });

        FirebaseAuth.getInstance().getCurrentUser().updateEmail(eemail.getText().toString());

    }


    public void SelectImage(View view) {

        // Defining Implicit Intent to mobile gallery
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Image from here..."), PICK_IMAGE_REQUEST);
    }

    // Override onActivityResult method
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    if (requestCode == PICK_IMAGE_REQUEST
                && resultCode == RESULT_OK
                && data != null
                && data.getData() != null) {

            // Get the Uri of data
            mImageUri = data.getData();
            Picasso.get().load(mImageUri).into(imageView);
        }
    }


    private String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }

    public void uploadFile(View view) {
        if (mImageUri != null) {
            StorageReference fileReference = mStorageRef.child(System.currentTimeMillis()
                    + "." + getFileExtension(mImageUri));

            mUploadTask = fileReference.putFile(mImageUri)
                    .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {

                            Toast.makeText(ProfilePageEdit.this, "Upload successful", Toast.LENGTH_LONG).show();
                            Task<Uri> urlTask = taskSnapshot.getMetadata().getReference().getDownloadUrl();
                            urlTask.addOnSuccessListener(new OnSuccessListener<Uri>() {
                                @Override
                                public void onSuccess(Uri uri) {
                                    editProfile(uri.toString());

                                }
                            }).addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    Toast.makeText(ProfilePageEdit.this, e.getMessage(), Toast.LENGTH_SHORT).show();

                                }
                            });
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Toast.makeText(ProfilePageEdit.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    })
            ;
        } else {
            editProfile(homePage.cUser.getImageUrl());
        }
    }


}