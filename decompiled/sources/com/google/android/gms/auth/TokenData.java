package com.google.android.gms.auth;

import S5.AbstractC0903o;
import S5.AbstractC0905q;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TokenData extends T5.a implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f20776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f20778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f20780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f20781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20782g;

    TokenData(int i10, String str, Long l10, boolean z10, boolean z11, List list, String str2) {
        this.f20776a = i10;
        this.f20777b = AbstractC0905q.f(str);
        this.f20778c = l10;
        this.f20779d = z10;
        this.f20780e = z11;
        this.f20781f = list;
        this.f20782g = str2;
    }

    public final String d() {
        return this.f20777b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.f20777b, tokenData.f20777b) && AbstractC0903o.a(this.f20778c, tokenData.f20778c) && this.f20779d == tokenData.f20779d && this.f20780e == tokenData.f20780e && AbstractC0903o.a(this.f20781f, tokenData.f20781f) && AbstractC0903o.a(this.f20782g, tokenData.f20782g);
    }

    public final int hashCode() {
        return AbstractC0903o.b(this.f20777b, this.f20778c, Boolean.valueOf(this.f20779d), Boolean.valueOf(this.f20780e), this.f20781f, this.f20782g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.h(parcel, 1, this.f20776a);
        c.m(parcel, 2, this.f20777b, false);
        c.k(parcel, 3, this.f20778c, false);
        c.c(parcel, 4, this.f20779d);
        c.c(parcel, 5, this.f20780e);
        c.n(parcel, 6, this.f20781f, false);
        c.m(parcel, 7, this.f20782g, false);
        c.b(parcel, iA);
    }
}
