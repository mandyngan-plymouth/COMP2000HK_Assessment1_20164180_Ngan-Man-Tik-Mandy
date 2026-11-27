package COMP2000HK_Assessment.s20164180.NganManTikMandy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //Set WindowCompat.setDecorFitsSystemWindows to expand to full screen
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_main);

        //Hide the bottom navigation bar to avoid covering up the button
        hideSystemNavigationBar();

        //Set the button clickable
        Button managerButton = findViewById(R.id.managerButton);
        Button employeeButton = findViewById(R.id.employeeButton);

        managerButton.setOnClickListener(v -> {
            Toast.makeText(this, "Only Employee role can assess during development period.", Toast.LENGTH_SHORT).show();
        });

        employeeButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, LogInActivity.class);
            intent.putExtra("ROLE", "Employee");
            startActivity(intent);
        });
    }

    //Action on hide the navigation bar and expand to full screen
    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideSystemNavigationBar();
        }
    }

    private void hideSystemNavigationBar() {
        WindowInsetsControllerCompat windowInsetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        windowInsetsController.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        );
        windowInsetsController.hide(WindowInsetsCompat.Type.navigationBars());
    }
}
