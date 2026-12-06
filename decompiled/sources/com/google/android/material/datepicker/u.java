package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes2.dex */
final class u implements Comparable, Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f22431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f22432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f22433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f22434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f22435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f22436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f22437g;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u createFromParcel(Parcel parcel) {
            return u.x(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u[] newArray(int i10) {
            return new u[i10];
        }
    }

    private u(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarE = C.e(calendar);
        this.f22431a = calendarE;
        this.f22432b = calendarE.get(2);
        this.f22433c = calendarE.get(1);
        this.f22434d = calendarE.getMaximum(7);
        this.f22435e = calendarE.getActualMaximum(5);
        this.f22436f = calendarE.getTimeInMillis();
    }

    static u x(int i10, int i11) {
        Calendar calendarM = C.m();
        calendarM.set(1, i10);
        calendarM.set(2, i11);
        return new u(calendarM);
    }

    static u y(long j10) {
        Calendar calendarM = C.m();
        calendarM.setTimeInMillis(j10);
        return new u(calendarM);
    }

    static u z() {
        return new u(C.k());
    }

    int A(int i10) {
        int i11 = this.f22431a.get(7);
        if (i10 <= 0) {
            i10 = this.f22431a.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f22434d : i12;
    }

    long B(int i10) {
        Calendar calendarE = C.e(this.f22431a);
        calendarE.set(5, i10);
        return calendarE.getTimeInMillis();
    }

    int C(long j10) {
        Calendar calendarE = C.e(this.f22431a);
        calendarE.setTimeInMillis(j10);
        return calendarE.get(5);
    }

    String D() {
        if (this.f22437g == null) {
            this.f22437g = k.j(this.f22431a.getTimeInMillis());
        }
        return this.f22437g;
    }

    long E() {
        return this.f22431a.getTimeInMillis();
    }

    u F(int i10) {
        Calendar calendarE = C.e(this.f22431a);
        calendarE.add(2, i10);
        return new u(calendarE);
    }

    int G(u uVar) {
        if (this.f22431a instanceof GregorianCalendar) {
            return ((uVar.f22433c - this.f22433c) * 12) + (uVar.f22432b - this.f22432b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f22432b == uVar.f22432b && this.f22433c == uVar.f22433c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22432b), Integer.valueOf(this.f22433c)});
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int compareTo(u uVar) {
        return this.f22431a.compareTo(uVar.f22431a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f22433c);
        parcel.writeInt(this.f22432b);
    }
}
