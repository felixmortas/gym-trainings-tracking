package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public interface j extends Parcelable {
    static /* synthetic */ void c(EditText[] editTextArr, View view, boolean z10) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        com.google.android.material.internal.n.g(view, false);
    }

    static void m(final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.google.android.material.datepicker.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                j.c(editTextArr, view, z10);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        final EditText editText2 = editTextArr[0];
        editText2.postDelayed(new Runnable() { // from class: com.google.android.material.datepicker.i
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.material.internal.n.k(editText2, false);
            }
        }, 100L);
    }

    int b();

    String e(Context context);

    int f(Context context);

    String i(Context context);

    Collection k();

    void l(Object obj);

    View n(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, C1733a c1733a, x xVar);

    boolean q();

    Collection r();

    Object s();

    void u(long j10);
}
