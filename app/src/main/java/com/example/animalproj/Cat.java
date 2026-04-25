package com.example.animalproj;

import android.content.Context;
import android.widget.Toast;

public class Cat implements Animal{
    @Override
    public String getName() {
        return "Kot";
    }

    @Override
    public void makeSound(Context context) {
        Toast.makeText(context, "Miau miau!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public int getImageResource() {
        return R.drawable.cat;
    }
}
