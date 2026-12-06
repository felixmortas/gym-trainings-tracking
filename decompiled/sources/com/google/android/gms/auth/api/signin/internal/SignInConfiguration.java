package com.google.android.gms.auth.api.signin.internal;

import L5.b;
import L5.y;
import S5.AbstractC0905q;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class SignInConfiguration extends T5.a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GoogleSignInOptions f20832b;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        this.f20831a = AbstractC0905q.f(str);
        this.f20832b = googleSignInOptions;
    }

    public final GoogleSignInOptions d() {
        return this.f20832b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f20831a.equals(signInConfiguration.f20831a)) {
            GoogleSignInOptions googleSignInOptions = this.f20832b;
            GoogleSignInOptions googleSignInOptions2 = signInConfiguration.f20832b;
            if (googleSignInOptions == null) {
                if (googleSignInOptions2 == null) {
                    return true;
                }
            } else if (googleSignInOptions.equals(googleSignInOptions2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return new b().a(this.f20831a).a(this.f20832b).b();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.m(parcel, 2, this.f20831a, false);
        c.l(parcel, 5, this.f20832b, i10, false);
        c.b(parcel, iA);
    }
}
