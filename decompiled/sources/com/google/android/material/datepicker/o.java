package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class o extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f22330d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f22331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22333c;

    static {
        f22330d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public o() {
        Calendar calendarM = C.m();
        this.f22331a = calendarM;
        this.f22332b = calendarM.getMaximum(7);
        this.f22333c = calendarM.getFirstDayOfWeek();
    }

    private int b(int i10) {
        int i11 = i10 + this.f22333c;
        int i12 = this.f22332b;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f22332b) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f22332b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p210p6.g.f34048m, viewGroup, false);
        }
        this.f22331a.set(7, b(i10));
        textView.setText(this.f22331a.getDisplayName(7, f22330d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(p210p6.h.f34099z), this.f22331a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public o(int i10) {
        Calendar calendarM = C.m();
        this.f22331a = calendarM;
        this.f22332b = calendarM.getMaximum(7);
        this.f22333c = i10;
    }
}
