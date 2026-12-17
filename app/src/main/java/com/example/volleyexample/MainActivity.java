package com.example.volleyexample;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> items = new ArrayList<>();

    private static final String USERS_URL = "https://jsonplaceholder.typicode.com/users";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );
        listView.setAdapter(adapter);

        fetchData();
    }

    private void fetchData() {
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(
                Request.Method.GET,
                USERS_URL,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        items.clear();

                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject user = arr.getJSONObject(i);

                            int id = user.getInt("id");
                            String name = user.getString("name");
                            String username = user.getString("username");
                            String email = user.getString("email");
                            String phone = user.getString("phone");
                            String website = user.getString("website");

                            // العنوان كامل
                            JSONObject address = user.getJSONObject("address");
                            String street = address.getString("street");
                            String suite = address.getString("suite");
                            String city = address.getString("city");
                            String zipcode = address.getString("zipcode");

                            JSONObject geo = address.getJSONObject("geo");
                            String lat = geo.getString("lat");
                            String lng = geo.getString("lng");

                            // الشركة كاملة
                            JSONObject company = user.getJSONObject("company");
                            String companyName = company.getString("name");
                            String catchPhrase = company.getString("catchPhrase");
                            String bs = company.getString("bs");

                            String row = id + ". " + name + " (@" + username + ")\n"
                                    + "Email: " + email + "\n"
                                    + "Phone: " + phone + "\n"
                                    + "Website: " + website + "\n"
                                    + "Street: " + street + "\n"
                                    + "Suite: " + suite + "\n"
                                    + "City: " + city + "\n"
                                    + "Zipcode: " + zipcode + "\n"
                                    + "Geo: " + lat + ", " + lng + "\n"
                                    + "Company: " + companyName + "\n"
                                    + "CatchPhrase: " + catchPhrase + "\n"
                                    + "BS: " + bs;

                            items.add(row);
                        }
                        adapter.notifyDataSetChanged();

                    } catch (Exception e) {
                        Toast.makeText(this, "Parse error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                },
                error -> Toast.makeText(this, "Network error: " + error.getMessage(),
                        Toast.LENGTH_LONG).show()
        );

        queue.add(request);
    }
}