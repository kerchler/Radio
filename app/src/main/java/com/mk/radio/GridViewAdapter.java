package com.mk.radio;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.io.File;
import java.util.ArrayList;

public class GridViewAdapter extends ArrayAdapter<Station> {

    public GridViewAdapter(@NonNull Context context, ArrayList<Station> modelArrayList) {
        super(context, 0, modelArrayList);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View listitemView = convertView;
        if (listitemView == null) {
            // Layout Inflater inflates each item to be displayed in GridView.
            listitemView = LayoutInflater.from(getContext()).inflate(R.layout.card_item, parent, false);
        }
        Station model = getItem(position);
        model.setView(listitemView);
        if (model.isActive()) {
            listitemView.setBackgroundColor(Color.GREEN);
        } else {
            listitemView.setBackgroundColor(Color.BLACK);

        }
        TextView s1TV = listitemView.findViewById(R.id.idTV1);
        TextView s2TV = listitemView.findViewById(R.id.idTV2);
        TextView s3TV = listitemView.findViewById(R.id.idTV3);
        ImageView imageView = listitemView.findViewById(R.id.idImg);
        if (model.imagefilename == null) {
            imageView.setImageResource(model.getImgid());
        } else {
//                Bitmap bmImg = BitmapFactory.decodeFile(model.imagefilename);
            File f = new File(model.imagefilename);
            //               imageView.setImageBitmap(BitmapFactory.decodeFile(f.getAbsolutePath()));
            imageView.setImageURI(Uri.fromFile(f));
        }

        s1TV.setText(model.getS1());
        s2TV.setText(model.getS2());
        s3TV.setText(model.getS3());
        //  imageView.setImageResource(model.getImgid());
        return listitemView;
    }
}