package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class h implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f22997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f22998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f22999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f23000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f23001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f23002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f23003g;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i10) {
            return new h[i10];
        }
    }

    public h() {
        this(0);
    }

    public static String d(Resources resources, CharSequence charSequence) {
        return j(resources, charSequence, "%02d");
    }

    public static String j(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int y(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    public void A(int i10) {
        this.f23003g = y(i10);
        this.f23000d = i10;
    }

    public void B(int i10) {
        this.f23001e = i10 % 60;
    }

    public void C(int i10) {
        if (i10 != this.f23003g) {
            this.f23003g = i10;
            int i11 = this.f23000d;
            if (i11 < 12 && i10 == 1) {
                this.f23000d = i11 + 12;
            } else {
                if (i11 < 12 || i10 != 0) {
                    return;
                }
                this.f23000d = i11 - 12;
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f23000d == hVar.f23000d && this.f23001e == hVar.f23001e && this.f22999c == hVar.f22999c && this.f23002f == hVar.f23002f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22999c), Integer.valueOf(this.f23000d), Integer.valueOf(this.f23001e), Integer.valueOf(this.f23002f)});
    }

    public int o() {
        return this.f22999c == 1 ? p210p6.h.f34081h : p210p6.h.f34083j;
    }

    public int v() {
        if (this.f22999c == 1) {
            return this.f23000d % 24;
        }
        int i10 = this.f23000d;
        if (i10 % 12 == 0) {
            return 12;
        }
        return this.f23003g == 1 ? i10 - 12 : i10;
    }

    public e w() {
        return this.f22998b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f23000d);
        parcel.writeInt(this.f23001e);
        parcel.writeInt(this.f23002f);
        parcel.writeInt(this.f22999c);
    }

    public e x() {
        return this.f22997a;
    }

    public void z(int i10) {
        if (this.f22999c == 1) {
            this.f23000d = i10;
        } else {
            this.f23000d = (i10 % 12) + (this.f23003g != 1 ? 0 : 12);
        }
    }

    public h(int i10) {
        this(0, 0, 10, i10);
    }

    public h(int i10, int i11, int i12, int i13) {
        this.f23000d = i10;
        this.f23001e = i11;
        this.f23002f = i12;
        this.f22999c = i13;
        this.f23003g = y(i10);
        this.f22997a = new e(59);
        this.f22998b = new e(i13 == 1 ? 23 : 12);
    }

    protected h(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
