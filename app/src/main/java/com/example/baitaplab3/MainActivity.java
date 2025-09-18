package com.example.baitaplab3;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    DatabaseHandler db;
    ListView listView;
    ArrayAdapter<Contact> adapter;
    List<Contact> contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listViewContacts);
        db = new DatabaseHandler(this);

        // Thêm vài contact mẫu
        db.addContact(new Contact("Ravi", "9100000000"));
        db.addContact(new Contact("Srinivas", "9199999999"));
        db.addContact(new Contact("Tommy", "9522222222"));
        db.addContact(new Contact("Karthik", "9533333333"));

        loadContacts();

        // Xóa contact khi long click
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Contact contact = contactList.get(position);
            db.deleteContact(contact);
            Toast.makeText(this, "Đã xóa: " + contact.getName(), Toast.LENGTH_SHORT).show();
            loadContacts(); // cập nhật lại list sau khi xóa
            return true;
        });
    }

    private void loadContacts() {
        contactList = db.getAllContacts();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactList);
        listView.setAdapter(adapter);
    }
}
