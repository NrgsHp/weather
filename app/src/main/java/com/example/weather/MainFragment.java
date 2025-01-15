package com.example.weather;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class MainFragment extends Fragment {

    private ConstraintLayout bottomSheetLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main,container,false);
//        bottomSheetLayout = view.findViewById(R.id.bottomSheet_layout);

//        applyBlurEffect();
        return view;
    }

//    private void applyBlurEffect() {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S){
//            bottomSheetLayout.setRenderEffect(RenderEffect.createBlurEffect(20f,20f, Shader.TileMode.CLAMP));
//
//        }else {
//
//        }
//    }
}