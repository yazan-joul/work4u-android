package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.IdRes;
import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

public class SignUpPageS extends AppCompatActivity {
    EditText ename, ecity, ephoneNumber, ecv;
    private Uri mImageUri;
    private final int PICK_IMAGE_REQUEST = 1;
    private ImageView imageView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_signups);

        ename = findViewById(R.id.SiuS_name);
        ephoneNumber = findViewById(R.id.SiuS_PhN);
        ecity = findViewById(R.id.SiuS_city);
        ecv = findViewById(R.id.SiuS_cv);
        imageView = findViewById(R.id.SiuS_photo);

    }


    public void SelectImage(View view) {

        // Defining Implicit Intent to mobile gallery
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent
                , "Select Image from here..."), PICK_IMAGE_REQUEST);
    }

    // Override onActivityResult method
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        // checking request code and result code
        // if request code is PICK_IMAGE_REQUEST and
        // resultCode is RESULT_OK
        // then set image in the image view
        if (requestCode == PICK_IMAGE_REQUEST
                && resultCode == RESULT_OK
                && data != null
                && data.getData() != null) {

            // Get the Uri of data
            mImageUri = data.getData();
            ///// the is no parameter after get
            Picasso.get().load(mImageUri).into(imageView);

        }
    }


    // Only passes the chosen photo on. It is uploaded after the account exists.
    public void continueSignUp(View view) {
        if (mImageUri != null) {
            toSignUpF(mImageUri.toString());
        } else {
            Toast.makeText(this, "No file selected", Toast.LENGTH_SHORT).show();
        }    }


    public void toSignUpF(String imageUri) {

        String name = ename.getText().toString().trim();
        String phoneNumber = ephoneNumber.getText().toString().trim();
        String city = ecity.getText().toString().trim();
        String cv = ecv.getText().toString().trim();

        Log.d("SignUpPageS", name + " ," + phoneNumber + " ," + city + " ," + cv);

        Intent intent = new Intent(this, SignUpPagef.class);
        intent.putExtra("name", name);
        intent.putExtra("phoneNumber", phoneNumber);
        intent.putExtra("city", city);
        intent.putExtra("cv", cv);
        intent.putExtra("imageUri", imageUri);
        startActivity(intent);


    }

    public String get(@IdRes int id) {
        EditText txt = (EditText) findViewById(id);
        return txt.getText().toString().trim();
    }


}