package com.example.baitap_w3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class NotesAdapter extends BaseAdapter {

    private MainActivity context;
    private int layout;
    private List<NotesModel> noteList;

    public NotesAdapter(MainActivity context, int layout, List<NotesModel> noteList) {
        this.context = context;
        this.layout = layout;
        this.noteList = noteList;
    }

    @Override
    public int getCount() {
        return noteList.size();
    }

    @Override
    public Object getItem(int position) {
        return noteList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    private class ViewHolder {
        TextView textViewNote;
        ImageView imageViewEdit, imageViewDelete;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {
            holder = new ViewHolder();

            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(layout, parent, false);

            holder.textViewNote = convertView.findViewById(R.id.textViewNameNote);
            holder.imageViewEdit = convertView.findViewById(R.id.imageViewEdit);
            holder.imageViewDelete = convertView.findViewById(R.id.imageViewDelete);

            convertView.setTag(holder);

        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        NotesModel notes = noteList.get(position);
        holder.textViewNote.setText(notes.getNameNote());

        holder.imageViewEdit.setOnClickListener(v -> {
            context.DialogCapNhatNotes(notes.getNameNote(), notes.getIdNote());
        });

        holder.imageViewDelete.setOnClickListener(v -> {
            context.DialogDelete(notes.getNameNote(), notes.getIdNote());
        });

        return convertView;
    }
}
