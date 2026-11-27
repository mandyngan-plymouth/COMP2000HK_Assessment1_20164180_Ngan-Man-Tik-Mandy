package COMP2000HK_Assessment.s20164180.NganManTikMandy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class HomeActivity extends AppCompatActivity {

    //Suppose the room has not yet chosen at the beginning when user login
    //Private -> only this activity needs to check
    private boolean isMeetingRoomSelected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_home);

        hideSystemNavigationBar();

        Button meetingRoomButton = findViewById(R.id.meetingRoomButton);
        Button reserveButton = findViewById(R.id.reserveButton);
        Button bookingsNavButton = findViewById(R.id.bookingsNavButton);

        //Use "!=" cause it allows the border will disappear again when the user click the button once again
        meetingRoomButton.setOnClickListener(v -> {
            isMeetingRoomSelected = !isMeetingRoomSelected;
            if (isMeetingRoomSelected) {
                meetingRoomButton.setBackgroundResource(R.drawable.selected_border);
            } else {
                meetingRoomButton.setBackgroundResource(android.R.color.transparent);
            }
        });

        //If no room selected, will not go to next page even click Reserve Button
        reserveButton.setOnClickListener(v -> {
            if (isMeetingRoomSelected) {
                Intent intent = new Intent (HomeActivity.this, BookingActivity.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "No Room Selected.", Toast.LENGTH_SHORT).show();
            }
        });
        //need to change to mybookings
        bookingsNavButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MyBookingsActivity.class);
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
