package com.google.android.gms.common.api;

import S5.AbstractC0905q;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class Scope extends T5.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f20842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20843b;

    Scope(int i10, String str) {
        AbstractC0905q.g(str, "scopeUri must not be null or empty");
        this.f20842a = i10;
        this.f20843b = str;
    }

    public String d() {
        return this.f20843b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f20843b.equals(((Scope) obj).f20843b);
        }
        return false;
    }

    public int hashCode() {
        return this.f20843b.hashCode();
    }

    public String toString() {
        return this.f20843b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f20842a;
        int iA = c.a(parcel);
        c.h(parcel, 1, i11);
        c.m(parcel, 2, d(), false);
        c.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
