package com.google.android.gms.auth.api.signin;

import S5.AbstractC0905q;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes2.dex */
public class SignInAccount extends T5.a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f20826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GoogleSignInAccount f20827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f20828c;

    SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f20827b = googleSignInAccount;
        this.f20826a = AbstractC0905q.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.f20828c = AbstractC0905q.g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final GoogleSignInAccount d() {
        return this.f20827b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.m(parcel, 4, this.f20826a, false);
        T5.c.l(parcel, 7, this.f20827b, i10, false);
        T5.c.m(parcel, 8, this.f20828c, false);
        T5.c.b(parcel, iA);
    }
}
