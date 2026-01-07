package com.example.mykisah;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView commentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView title = findViewById(R.id.txtTitle);
        TextView story = findViewById(R.id.txtStory);
        ImageView image = findViewById(R.id.imgStory);
        EditText inputComment = findViewById(R.id.edtComment);
        Button btnSend = findViewById(R.id.btnComment);
        commentList = findViewById(R.id.txtComments);

        title.setText(getIntent().getStringExtra("title"));
        story.setText(getIntent().getStringExtra("story"));
        image.setImageResource(getIntent().getIntExtra("image", 0));

        btnSend.setOnClickListener(v -> {
            String comment = inputComment.getText().toString();
            if (!comment.isEmpty()) {
                commentList.append("Anonim: " + comment + "\n\n");
                inputComment.setText("");
            }
        });
    }
}
