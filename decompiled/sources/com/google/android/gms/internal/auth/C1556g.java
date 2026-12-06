package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1556g extends T5.a {
    public static final Parcelable.Creator<C1556g> CREATOR = new C1559h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f21219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f21220b;

    public C1556g() {
        this.f21219a = 1;
    }

    public final C1556g d(String str) {
        this.f21220b = str;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, this.f21219a);
        T5.c.m(parcel, 2, this.f21220b, false);
        T5.c.b(parcel, iA);
    }

    C1556g(int i10, String str) {
        this.f21219a = i10;
        this.f21220b = str;
    }
}
