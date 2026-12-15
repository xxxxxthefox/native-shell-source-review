package com.native.client;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class InternalBuildLayout extends LinearLayout {
    InternalBuildLayout(Context context) {
        super(context);
        setGravity(80);
        Spinner spinner = new Spinner(context);
        ArrayList<String> spinnerArray = getServerURLs();
        ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<>(context, android.R.layout.simple_spinner_dropdown_item, spinnerArray);
        spinner.setAdapter((SpinnerAdapter) spinnerArrayAdapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.native.client.InternalBuildLayout.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parent, View view, int position, long i) {
                NativeSettings.setBaseUrlDebug(parent.getItemAtPosition(position).toString());
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        addView(spinner);
    }

    private ArrayList<String> getServerURLs() {
        ArrayList<String> array = new ArrayList<>();
        boolean isTablet = NativeSettings.isTablet();
        String m = isTablet ? "" : "m.";
        String www = isTablet ? "www." : "m.";
        array.add(Utils.format("%snative.com/", www));
        array.add(String.format("%ssitetest1.nativelabs.com/", www));
        array.add(String.format("%ssitetest2.nativelabs.com/", www));
        array.add(String.format("%ssitetest3.nativelabs.com/", www));
        array.add(String.format("%ssitetest4.nativelabs.com/", www));
        array.add(String.format("%sallen.sitetest3.nativelabs.com/", m));
        array.add(String.format("%santhony.sitetest3.nativelabs.com/", m));
        array.add(String.format("%sguru.sitetest3.nativelabs.com/", m));
        array.add(String.format("%smedhora.sitetest3.nativelabs.com/", m));
        array.add(String.format("%srosemary.sitetest3.nativelabs.com/", m));
        array.add(String.format("%ssairam.sitetest3.nativelabs.com/", m));
        array.add(String.format("%sshannon.sitetest3.nativelabs.com/", m));
        array.add(String.format("%svlad.sitetest3.nativelabs.com/", m));
        array.add(String.format("%sgametest5.nativelabs.com/", www));
        array.add(String.format("%sgametest4.nativelabs.com/", www));
        array.add(String.format("%sgametest3.nativelabs.com/", www));
        array.add(String.format("%sgametest2.nativelabs.com/", www));
        array.add(String.format("%sgametest1.nativelabs.com/", www));
        return array;
    }
}
