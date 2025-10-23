package com.project.bukhur;

import com.github.kevinsawicki.http.HttpRequest;

import android.os.Bundle;
import android.os.StrictMode;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

@SuppressLint("NewApi") public class KontrolActivity extends Activity {
public static final String alamatUrl = "http://192.168.180.24/";
public static final String alamatPath2 = "android/servo.php";

@Override
protected void onCreate(Bundle savedInstanceState) {
super.onCreate(savedInstanceState);
setContentView(R.layout.activity_kontrol);
Button pressButton = (Button) findViewById(R.id.button3);
pressButton.setOnClickListener(new View.OnClickListener() {

    @Override
    public void onClick(View arg0) {
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        startActivity(intent);
    }
});

if (android.os.Build.VERSION.SDK_INT > 9) {
    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
    StrictMode.setThreadPolicy(policy);
}

Button button1 = (Button) findViewById(R.id.button1);
Button button2 = (Button) findViewById(R.id.button2);
button1.setOnClickListener(new View.OnClickListener() {
@Override
public void onClick(View arg0) {
// TODO Auto-generated method stub
HttpRequest req = HttpRequest.post(alamatUrl + alamatPath2);
req.part("servo", 1);
req.body();
Toast.makeText(KontrolActivity.this, "Filamen Mati", Toast.LENGTH_LONG).show();
}

});


button2.setOnClickListener(new View.OnClickListener() {
@Override
public void onClick(View arg0) {
// TODO Auto-generated method stub
HttpRequest req = HttpRequest.post(alamatUrl + alamatPath2);
req.part("servo", 0);
req.body();
Toast.makeText(KontrolActivity.this, "Filamen Hidup", Toast.LENGTH_LONG).show();
}
});
}
@Override
public boolean onCreateOptionsMenu(Menu menu) {
	// Inflate the menu; this adds items to the action bar if it is present.
	getMenuInflater().inflate(R.menu.kontrol, menu);
	return true;
}
}