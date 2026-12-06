package com.google.android.gms.common.api;

import P5.C0838b;
import Q5.k;
import S5.AbstractC0903o;
import T5.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class Status extends T5.a implements k, ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PendingIntent f20854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0838b f20855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Status f20844e = new Status(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f20845f = new Status(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Status f20846g = new Status(14);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Status f20847h = new Status(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Status f20848i = new Status(15);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Status f20849j = new Status(16);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Status f20851l = new Status(17);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Status f20850k = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new b();

    Status(int i10, String str, PendingIntent pendingIntent, C0838b c0838b) {
        this.f20852a = i10;
        this.f20853b = str;
        this.f20854c = pendingIntent;
        this.f20855d = c0838b;
    }

    public C0838b d() {
        return this.f20855d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f20852a == status.f20852a && AbstractC0903o.a(this.f20853b, status.f20853b) && AbstractC0903o.a(this.f20854c, status.f20854c) && AbstractC0903o.a(this.f20855d, status.f20855d);
    }

    @Override // Q5.k
    public Status getStatus() {
        return this;
    }

    public int hashCode() {
        return AbstractC0903o.b(Integer.valueOf(this.f20852a), this.f20853b, this.f20854c, this.f20855d);
    }

    public int j() {
        return this.f20852a;
    }

    public String o() {
        return this.f20853b;
    }

    public String toString() {
        AbstractC0903o.a aVarC = AbstractC0903o.c(this);
        aVarC.a("statusCode", y());
        aVarC.a("resolution", this.f20854c);
        return aVarC.toString();
    }

    public boolean v() {
        return this.f20854c != null;
    }

    public boolean w() {
        return this.f20852a == 16;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.h(parcel, 1, j());
        c.m(parcel, 2, o(), false);
        c.l(parcel, 3, this.f20854c, i10, false);
        c.l(parcel, 4, d(), i10, false);
        c.b(parcel, iA);
    }

    public boolean x() {
        return this.f20852a <= 0;
    }

    public final String y() {
        String str = this.f20853b;
        return str != null ? str : Q5.c.a(this.f20852a);
    }

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(C0838b c0838b, String str) {
        this(c0838b, str, 17);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    public Status(C0838b c0838b, String str, int i10) {
        this(i10, str, c0838b.o(), c0838b);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }
}
