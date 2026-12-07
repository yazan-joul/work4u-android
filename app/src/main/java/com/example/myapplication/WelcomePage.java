package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class WelcomePage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_welcome);
    }



    public void toSignIn(View view){
        Intent intent = new Intent( WelcomePage.this, SignInPage.class );
        startActivity(intent);

    }
    public void toSignUpF(View view){
        Intent intent = new Intent( WelcomePage.this, SignUpPageS.class );
        startActivity(intent);

    }
}