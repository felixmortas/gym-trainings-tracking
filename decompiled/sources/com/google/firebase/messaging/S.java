package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends T5.a {
    public static final Parcelable.Creator<S> CREATOR = new T();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f23450a;

    public S(Bundle bundle) {
        this.f23450a = bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        T.c(this, parcel, i10);
    }
}
