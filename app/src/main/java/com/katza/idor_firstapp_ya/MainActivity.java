package com.katza.idor_firstapp_ya;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText etGuess;
    private Button btnCheck, btnNewGame;
    private TextView tvFeedback, tvCounter;

    private int secretNumber;
    private int counter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // קישור המשתנים לרכיבים ב-XML לפי ה-ID שלהם
        etGuess = findViewById(R.id.etGuess);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);
        tvFeedback = findViewById(R.id.tvFeedback);
        tvCounter = findViewById(R.id.tvCounter);

        // אתחול המשחק בפעם הראשונה עם פתיחת האפליקציה
        startNewGame();

        // מאזין ללחיצה על כפתור "בדוק ניחוש"
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkGuess();
            }
        });


        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startNewGame();
            }
        });
    }

    // פעולה שאחראית לאתחל משחק חדש
    private void startNewGame() {
        Random r = new Random();
        secretNumber = r.nextInt(100)+1;

        counter = 0;
        tvCounter.setText("ניסיונות: " + counter);

        tvFeedback.setText("נחש את המספר שהוגרל");
        etGuess.setText("");
        tvFeedback.setTextColor(Color.BLACK); // חזרה לצבע רגיל

        btnCheck.setEnabled(true);
    }

    private void checkGuess() {
        // קליטת הטקסט והמרתו למספר שלם
        String guessText = etGuess.getText().toString();
        int guess = Integer.parseInt(guessText);

        counter++;
        tvCounter.setText("ניסיונות: " + counter);

        // חישוב מרחק בין מספר מוגרל לניחוש
        int distance = Math.abs(secretNumber - guess);

        if (guess > secretNumber) {
            tvFeedback.setTextColor(Color.RED);
            tvFeedback.setText("המספר גדול מדי");
        }
        else if (guess < secretNumber) {
            tvFeedback.setTextColor(Color.RED);
            tvFeedback.setText("המספר קטן מדי");
        }
        else if (counter > 10) {
            tvFeedback.setText("הפסדת המספר שהוגרל הוא: " + secretNumber);
            tvFeedback.setTextColor(Color.RED); // צבע אדום
            btnCheck.setEnabled(false); // עצירת המשחק
        }
        else {
            tvFeedback.setTextColor(Color.parseColor("#008000")); // צבע ירוק
            tvFeedback.setText("ניחשת את המספר ב " + counter + " ניסיונות!");
            btnCheck.setEnabled(false);
        }
        String hotCold = "";
        if(distance>=1 && distance<=5) {
            hotCold="רותח";
        } else if (distance>=6 && distance<=10) {
            hotCold = "חם";
        } else if (distance>=11 && distance<=20) {
            hotCold="קר";
        } else if (distance<20) {
            hotCold="קפוא";
        }
    }
}