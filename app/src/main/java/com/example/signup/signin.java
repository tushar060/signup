package com.example.signup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class signin extends AppCompatActivity {

    EditText eusername, epwd;
    Button login;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        eusername = findViewById(R.id.username);
        epwd = findViewById(R.id.password);
        login = findViewById(R.id.login);

        String regemail = getIntent().getStringExtra("email");
        String regpwd = getIntent().getStringExtra("userpwd");

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String newemail = eusername.getText().toString().trim();
                String newpwd = epwd.getText().toString().trim();

                if (regemail != null && regpwd != null &&
                        regemail.trim().equals(newemail) && regpwd.trim().equals(newpwd)) {

                    Toast.makeText(signin.this, "Login Successful",
                            Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(signin.this, welcome.class);
                    startActivity(intent);

                    eusername.setText("");
                    epwd.setText("");
                }
                else {
                    count++;

                    Toast.makeText(signin.this, "Login Failed " + count,
                            Toast.LENGTH_LONG).show();

                    if (count == 3) {
                        login.setEnabled(false);

                        Toast.makeText(signin.this, "Login Disabled",
                                Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }
}
