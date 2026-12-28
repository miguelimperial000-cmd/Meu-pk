package com.meu.pk;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    static { System.loadLibrary("meupk"); }
    public native String mensagem();

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        TextView t = new TextView(this);
        t.setText(mensagem());
        t.setTextSize(28);
        t.setGravity(17);
        setContentView(t);
    }
}
