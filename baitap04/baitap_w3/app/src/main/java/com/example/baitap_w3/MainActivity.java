package com.example.baitap_w3;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DatabaseHandler databaseHandler;
    ListView listView;
    ArrayList<NotesModel> arrayList;
    NotesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listViewNotes);
        arrayList = new ArrayList<>();
        adapter = new NotesAdapter(MainActivity.this, R.layout.row_notes, arrayList);
        listView.setAdapter(adapter);

        databaseHandler = new DatabaseHandler(this);

        loadData();
    }

    private void loadData() {
        arrayList.clear();
        Cursor cursor = databaseHandler.GetData("SELECT * FROM Notes");

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String name = cursor.getString(1);
            arrayList.add(new NotesModel(id, name));
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menuAddNotes) {
            DialogThem();
        }
        return super.onOptionsItemSelected(item);
    }

    private void DialogThem() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_add_notes);

        EditText editText = dialog.findViewById(R.id.editTextName);
        Button buttonAdd = dialog.findViewById(R.id.buttonThem);
        Button buttonHuy = dialog.findViewById(R.id.buttonHuy);

        buttonAdd.setOnClickListener(v -> {
            String name = editText.getText().toString().trim();
            if (name.equals("")) {
                Toast.makeText(MainActivity.this, "Vui lòng nhập tên Notes", Toast.LENGTH_SHORT).show();
            } else {
                databaseHandler.QueryData("INSERT INTO Notes VALUES(null, '" + name + "')");
                Toast.makeText(MainActivity.this, "Đã thêm Notes", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
                loadData();
            }
        });

        buttonHuy.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    public void DialogCapNhatNotes(String name, int id) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_edit_notes);

        EditText editText = dialog.findViewById(R.id.editTextName);
        Button buttonEdit = dialog.findViewById(R.id.buttonEdit);
        Button buttonHuy = dialog.findViewById(R.id.buttonHuy);

        editText.setText(name);

        buttonEdit.setOnClickListener(v -> {
            String newName = editText.getText().toString().trim();

            databaseHandler.QueryData(
                    "UPDATE Notes SET NameNote = '" + newName + "' WHERE Id = " + id
            );

            Toast.makeText(MainActivity.this, "Đã cập nhật Notes thành công", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
            loadData();
        });

        buttonHuy.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    public void DialogDelete(String name, int id) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Bạn có muốn xóa Notes \"" + name + "\" ?");

        builder.setPositiveButton("Có", (dialog, which) -> {
            databaseHandler.QueryData("DELETE FROM Notes WHERE Id = " + id);
            Toast.makeText(MainActivity.this, "Đã xóa " + name, Toast.LENGTH_SHORT).show();
            loadData();
        });

        builder.setNegativeButton("Không", (dialog, which) -> dialog.dismiss());

        builder.show();
    }
}