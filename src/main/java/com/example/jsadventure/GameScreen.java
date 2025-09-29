package com.example.jsadventure;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GameScreen extends AppCompatActivity {

    ImageView image;
    TextView text;
    Button button1, button2, button3, button4;

    Story story = new Story(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        image=(ImageView)findViewById(R.id.gameImageView);
        text=(TextView)findViewById(R.id.gameTextView);
        button1=(Button)findViewById(R.id.choiceButton1);
        button2=(Button)findViewById(R.id.choiceButton2);
        button3=(Button)findViewById(R.id.choiceButton3);
        button4=(Button)findViewById(R.id.choiceButton4);

        story.startingPoint();

    }
    public void button1(View view){
        story.selectPosition(story.nextPosition1);
    }
    public void button2(View view){
        story.selectPosition(story.nextPosition2);
    }
    public void button3(View view){
        story.selectPosition(story.nextPosition3);
    }
    public void button4(View view){
        story.selectPosition(story.nextPosition4);
    }

    public void goTitleScreen(){
        Intent titleScreen = new Intent(this,TitleScreen.class);
        startActivity(titleScreen);
    }
}