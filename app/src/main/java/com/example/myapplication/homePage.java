package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.Adapter.PostAdapter;
import com.example.myapplication.model.Post;
import com.example.myapplication.model.User;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;


public class homePage extends AppCompatActivity {
    private RecyclerView recyclerView;
    private PostAdapter postdapter;
    private List<Post> postLists;
    private BottomNavigationView bottomNavigationView;

    public static User cUser = new User("null", "null", "null", "null", "null", "null", "null");

    // Ask Firebase every time. A static field is set only once, so after signing
    // out and in with another account it would still hold the previous user's id.
    static String currentUserId() {
        return FirebaseAuth.getInstance().getCurrentUser().getUid();
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_home);

        setContentView(R.layout.page_home);
        recyclerView = findViewById((R.id.hom_recyclerView));
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        postLists = new ArrayList<>();
        readPosts();
        postdapter = new PostAdapter(this, postLists);
        recyclerView.setAdapter(postdapter);

        bottomNavigationView = findViewById(R.id.bottom_navigation);


        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_home:
                        Intent intent1 = new Intent(getApplicationContext(), homePage.class);
                        startActivity(intent1);
                        intent1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        finish();
                        break;
                    case R.id.action_profile:
                        Intent intent = new Intent(getApplicationContext(), ProfilePage.class);
                        startActivity(intent);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        finish();
                        break;
                    case R.id.action_job:
                        Intent intent2 = new Intent(getApplicationContext(), JobsPage.class);
                        startActivity(intent2);
                        intent2.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        finish();
                        break;
                }
                return true;
            }
        });

    }


    private void readPosts() {
        CollectionReference ref = FirebaseFirestore.getInstance().collection("Posts");
        ref.get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        String id = FirebaseAuth.getInstance().getCurrentUser().getUid();
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            Post post = documentSnapshot.toObject(Post.class);
                            postLists.add(post);
                        }
                        postdapter.notifyDataSetChanged();
                    }
                });

    }



    public void toaddpost(View view) {
        Intent intent = new Intent(this, AddPostPage.class);
        // intent.putExtra(User, currentUser);
        startActivity(intent);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);


    }

}


