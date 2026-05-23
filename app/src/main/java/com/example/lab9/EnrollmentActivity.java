package com.example.lab9;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.lab9.beans.Student;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EnrollmentActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText inputLastName, inputFirstName;
    private Spinner selectCity;
    private RadioButton radioMale, radioFemale;
    private Button btnRegister;
    private RequestQueue networkQueue;

    // Use 10.0.2.2 for Android Emulator to connect to localhost
    private static final String ENDPOINT_URL = "http://10.0.2.2/projet/ws/createEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enrollment);

        initializeComponents();

        networkQueue = Volley.newRequestQueue(this);
        btnRegister.setOnClickListener(this);
    }

    private void initializeComponents() {
        inputLastName = findViewById(R.id.edit_nom);
        inputFirstName = findViewById(R.id.edit_prenom);
        selectCity = findViewById(R.id.spinner_ville);
        radioMale = findViewById(R.id.radio_male);
        radioFemale = findViewById(R.id.radio_female);
        btnRegister = findViewById(R.id.btn_register);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btn_register) {
            pushStudentData();
        }
    }

    private void pushStudentData() {
        StringRequest apiRequest = new StringRequest(Request.Method.POST, ENDPOINT_URL,
                this::handleSuccess,
                error -> Log.e("API_ERROR", "Submission failed: " + error.getMessage())) {

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> data = new HashMap<>();
                data.put("nom", inputLastName.getText().toString());
                data.put("prenom", inputFirstName.getText().toString());
                data.put("ville", selectCity.getSelectedItem().toString());
                data.put("sexe", radioMale.isChecked() ? "homme" : "femme");
                return data;
            }
        };
        networkQueue.add(apiRequest);
    }

    private void handleSuccess(String response) {
        Log.d("SERVER_DATA", response);
        try {
            Gson parser = new Gson();
            Type listType = new TypeToken<Collection<Student>>(){}.getType();
            Collection<Student> studentList = parser.fromJson(response, listType);
            
            for (Student s : studentList) {
                Log.i("RECORD", "Loaded: " + s.getLastName() + " " + s.getFirstName());
            }
            Toast.makeText(this, "Étudiant enregistré avec succès", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Log.e("PARSE_ERROR", "Failed to decode JSON", e);
        }
    }
}
