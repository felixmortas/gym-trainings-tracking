package com.google.android.material.datepicker;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
abstract class k {
    static String a(long j10) {
        return b(j10, null);
    }

    static String b(long j10, SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j10));
        }
        return o(j10) ? d(j10) : k(j10);
    }

    static String c(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String strH = h(j10);
        if (z10) {
            strH = String.format(context.getString(p210p6.h.f34067L), strH);
        }
        if (z11) {
            return String.format(context.getString(p210p6.h.f34063H), strH);
        }
        return z12 ? String.format(context.getString(p210p6.h.f34056A), strH) : strH;
    }

    static String d(long j10) {
        return e(j10, Locale.getDefault());
    }

    static String e(long j10, Locale locale) {
        return C.b(locale).format(new Date(j10));
    }

    static String f(long j10) {
        return g(j10, Locale.getDefault());
    }

    static String g(long j10, Locale locale) {
        return C.h(locale).format(new Date(j10));
    }

    static String h(long j10) {
        return o(j10) ? f(j10) : m(j10);
    }

    static String i(Context context, int i10) {
        return C.k().get(1) == i10 ? String.format(context.getString(p210p6.h.f34060E), Integer.valueOf(i10)) : String.format(context.getString(p210p6.h.f34061F), Integer.valueOf(i10));
    }

    static String j(long j10) {
        return C.p(Locale.getDefault()).format(new Date(j10));
    }

    static String k(long j10) {
        return l(j10, Locale.getDefault());
    }

    static String l(long j10, Locale locale) {
        return C.o(locale).format(new Date(j10));
    }

    static String m(long j10) {
        return n(j10, Locale.getDefault());
    }

    static String n(long j10, Locale locale) {
        return C.q(locale).format(new Date(j10));
    }

    private static boolean o(long j10) {
        Calendar calendarK = C.k();
        Calendar calendarM = C.m();
        calendarM.setTimeInMillis(j10);
        return calendarK.get(1) == calendarM.get(1);
    }
}
