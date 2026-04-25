package com.example.animalproj;

import android.content.Context;
import android.widget.Toast;

public class Cow implements Animal{
    @Override
    public String getName() {
        return "Krowa";
    }

    @Override
    public void makeSound(Context context) {
        Toast.makeText(context, "Muuu!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public int getImageResource() {
        return R.drawable.cow;
    }
}
