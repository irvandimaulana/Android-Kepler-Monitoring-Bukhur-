package com.project.bukhur;

import android.os.Bundle;
import android.os.StrictMode;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import helpers.JSONParser;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class UltraActivity extends Activity {
	private String urlApi = "http://192.168.180.24/android/api-data.php";
	private static final String TAG_KETINGGIANAIR = "sonik";
	private static final String TAG_ID = "id";	
	private static final String TAG_KETINGGIAN = "sonik";
	private static final String TAG_WAKTU = "waktu";	
	private JSONArray sonik = null;	
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_data);
		
        if (android.os.Build.VERSION.SDK_INT > 9) {
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);
        }		
		
        JSONParser jParser = new JSONParser();
        JSONObject json = jParser.getJSONFromUrl(urlApi);		
        try {
        	sonik = json.getJSONArray(TAG_KETINGGIANAIR);        	
        	String[] listViewData = new String[sonik.length()];
        	for (int i = 0; i < sonik.length(); i++) {
        		JSONObject data = sonik.getJSONObject(i);
        		listViewData[i] = "Isi Bukhur : " + data.getString(TAG_KETINGGIAN) + ", Waktu : " + data.getString(TAG_WAKTU);   
        	}
        	        	     	
            ListView lv = (ListView) findViewById(R.id.listView1);            
        	ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, listViewData);                        
            lv.setAdapter(adapter);        	
        } catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        Button pressButton = (Button) findViewById(R.id.button1);
        pressButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View arg0) {
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        });
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.data, menu);
		return true;
	}

}