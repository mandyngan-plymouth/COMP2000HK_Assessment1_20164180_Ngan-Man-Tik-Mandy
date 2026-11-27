package COMP2000HK_Assessment.s20164180.NganManTikMandy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class CancelDoneActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_cancel_done);

        hideSystemNavigationBar();

        Button homeNavButton = findViewById(R.id.homeNavButton);
        Button bookingsNavButton = findViewById(R.id.bookingsNavButton);

        homeNavButton.setOnClickListener(v -> {
            Intent intent = new Intent(CancelDoneActivity.this, HomeActivity.class);
            startActivity(intent);
        });

        bookingsNavButton.setOnClickListener(v -> {
            Intent intent = new Intent(CancelDoneActivity.this, MyBookingsActivity.class);
            startActivity(intent);
        });
    }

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
