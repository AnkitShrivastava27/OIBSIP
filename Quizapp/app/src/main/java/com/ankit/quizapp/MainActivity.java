package com.ankit.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView tvQuestion, tvQuestionCounter;
    private RadioGroup rgOptions;
    private Button btnNext;

    private ArrayList<Question> questions;
    private int currentIndex = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvQuestionCounter = findViewById(R.id.tvQuestionCounter);
        rgOptions = findViewById(R.id.rgOptions);
        btnNext = findViewById(R.id.btnNext);

        loadQuestions();
        showQuestion();

        btnNext.setOnClickListener(v -> {
            int selectedId = rgOptions.getCheckedRadioButtonId();
            if (selectedId != -1) {
                int selectedIndex = rgOptions.indexOfChild(findViewById(selectedId));

               //toast
                if (selectedIndex == questions.get(currentIndex).getCorrectAnswerIndex()) {
                    score++;
                    Toast.makeText(MainActivity.this, "✅ Correct!", Toast.LENGTH_SHORT).show();
                } else {
                    String correctAnswer = questions.get(currentIndex)
                            .getOptions()[questions.get(currentIndex).getCorrectAnswerIndex()];
                    Toast.makeText(MainActivity.this, "❌ Wrong! Correct answer: " + correctAnswer,
                            Toast.LENGTH_SHORT).show();
                }

                currentIndex++;
                if (currentIndex < questions.size()) {
                    showQuestion();
                } else {
                    Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                    intent.putExtra("score", score);
                    intent.putExtra("total", questions.size());
                    startActivity(intent);
                    finish();
                }
            } else {
                Toast.makeText(MainActivity.this, "Please select an option", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadQuestions() {
        questions = new ArrayList<>();
        questions.add(new Question("Which planet is known as the Red Planet?",
                new String[]{"Mars", "Jupiter", "Venus", "Earth"}, 0));
        questions.add(new Question("Who wrote 'Romeo and Juliet'?",
                new String[]{"Jane Austen", "Charles Dickens", "William Shakespeare", "Mark Twain"}, 2));
        questions.add(new Question("What is the capital city of Japan?",
                new String[]{"Osaka", "Kyoto", "Tokyo", "Hiroshima"}, 2));
        questions.add(new Question("Which gas do plants absorb for photosynthesis?",
                new String[]{"Carbon Dioxide", "Oxygen", "Nitrogen", "Hydrogen"}, 0));
        questions.add(new Question("Which is the largest continent by area?",
                new String[]{"Europe", "North America", "Africa", "Asia"}, 3));
    }

    private void showQuestion() {
        rgOptions.clearCheck();
        Question q = questions.get(currentIndex);
        tvQuestion.setText(q.getQuestionText());

        
        tvQuestionCounter.setText("Question " + (currentIndex + 1) + " of " + questions.size());

        for (int i = 0; i < rgOptions.getChildCount(); i++) {
            ((RadioButton) rgOptions.getChildAt(i)).setText(q.getOptions()[i]);
        }
    }
}
