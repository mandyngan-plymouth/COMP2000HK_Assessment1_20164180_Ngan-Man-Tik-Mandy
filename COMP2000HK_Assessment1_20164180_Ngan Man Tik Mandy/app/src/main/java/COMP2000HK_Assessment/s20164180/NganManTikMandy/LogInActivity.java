package COMP2000HK_Assessment.s20164180.NganManTikMandy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class LogInActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_log_in);

        hideSystemNavigationBar();

        EditText usernameInput = findViewById(R.id.usernameInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        Button forgetPasswordButton = findViewById(R.id.forgetPasswordButton);
        Button logInButton = findViewById(R.id.logInButton);
        ImageView errorMsgPopup = findViewById(R.id.errorMsgPopup);


        logInButton.setOnClickListener(v -> {
                    //Add "trim" to clean any space before or after the username & password
                    String username = usernameInput.getText().toString().trim();
                    String password = passwordInput.getText().toString().trim();

                    //If user does not input either username or password, error message will pop up
                    if (username.isEmpty() || password.isEmpty()) {
                        errorMsgPopup.setVisibility(View.VISIBLE);
                    } else {
                        errorMsgPopup.setVisibility(View.GONE);

                        //Add finish() to avoid user click back button to return to login page
                        Intent intent = new Intent(LogInActivity.this, HomeActivity.class);
                        startActivity(intent);
                        finish();
                    }
                });

        //Click anywhere on the error pop up message, the message will disappear
        errorMsgPopup.setOnClickListener(v -> {
            errorMsgPopup.setVisibility(View.GONE);
        });

        //In this stage, only will pop up the notice
        if (forgetPasswordButton != null) {
            forgetPasswordButton.setOnClickListener(v -> {
                Toast.makeText(this, "Forget Password", Toast.LENGTH_SHORT).show();
            });
        }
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
