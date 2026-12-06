package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final B f22271c = new B(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f22272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f22273b;

    private B(Long l10, TimeZone timeZone) {
        this.f22272a = l10;
        this.f22273b = timeZone;
    }

    static B c() {
        return f22271c;
    }

    Calendar a() {
        return b(this.f22273b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f22272a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
