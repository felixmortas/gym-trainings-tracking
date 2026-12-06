package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class T implements Parcelable.Creator {
    static void c(S s10, Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.d(parcel, 2, s10.f23450a, false);
        T5.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public S createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            if (T5.b.j(iM) != 2) {
                T5.b.s(parcel, iM);
            } else {
                bundleA = T5.b.a(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new S(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public S[] newArray(int i10) {
        return new S[i10];
    }
}
