package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1733a implements Parcelable {
    public static final Parcelable.Creator<C1733a> CREATOR = new C0370a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f22282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f22283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f22284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f22285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f22287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f22288g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    class C0370a implements Parcelable.Creator {
        C0370a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1733a createFromParcel(Parcel parcel) {
            return new C1733a((u) parcel.readParcelable(u.class.getClassLoader()), (u) parcel.readParcelable(u.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (u) parcel.readParcelable(u.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1733a[] newArray(int i10) {
            return new C1733a[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    public interface c extends Parcelable {
        boolean g(long j10);
    }

    /* synthetic */ C1733a(u uVar, u uVar2, c cVar, u uVar3, int i10, C0370a c0370a) {
        this(uVar, uVar2, cVar, uVar3, i10);
    }

    int A() {
        return this.f22286e;
    }

    int B() {
        return this.f22288g;
    }

    u C() {
        return this.f22285d;
    }

    u D() {
        return this.f22282a;
    }

    int E() {
        return this.f22287f;
    }

    boolean F(long j10) {
        if (this.f22282a.B(1) > j10) {
            return false;
        }
        u uVar = this.f22283b;
        return j10 <= uVar.B(uVar.f22435e);
    }

    void G(u uVar) {
        this.f22285d = uVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1733a)) {
            return false;
        }
        C1733a c1733a = (C1733a) obj;
        return this.f22282a.equals(c1733a.f22282a) && this.f22283b.equals(c1733a.f22283b) && L.c.a(this.f22285d, c1733a.f22285d) && this.f22286e == c1733a.f22286e && this.f22284c.equals(c1733a.f22284c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22282a, this.f22283b, this.f22285d, Integer.valueOf(this.f22286e), this.f22284c});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f22282a, 0);
        parcel.writeParcelable(this.f22283b, 0);
        parcel.writeParcelable(this.f22285d, 0);
        parcel.writeParcelable(this.f22284c, 0);
        parcel.writeInt(this.f22286e);
    }

    u x(u uVar) {
        if (uVar.compareTo(this.f22282a) < 0) {
            return this.f22282a;
        }
        return uVar.compareTo(this.f22283b) > 0 ? this.f22283b : uVar;
    }

    public c y() {
        return this.f22284c;
    }

    u z() {
        return this.f22283b;
    }

    private C1733a(u uVar, u uVar2, c cVar, u uVar3, int i10) {
        Objects.requireNonNull(uVar, "start cannot be null");
        Objects.requireNonNull(uVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f22282a = uVar;
        this.f22283b = uVar2;
        this.f22285d = uVar3;
        this.f22286e = i10;
        this.f22284c = cVar;
        if (uVar3 != null && uVar.compareTo(uVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (uVar3 != null && uVar3.compareTo(uVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > C.m().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f22288g = uVar.G(uVar2) + 1;
        this.f22287f = (uVar2.f22433c - uVar.f22433c) + 1;
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f22289f = C.a(u.x(1900, 0).f22436f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final long f22290g = C.a(u.x(2100, 11).f22436f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f22291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f22292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f22293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f22294d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f22295e;

        public b() {
            this.f22291a = f22289f;
            this.f22292b = f22290g;
            this.f22295e = m.d(Long.MIN_VALUE);
        }

        public C1733a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f22295e);
            u uVarY = u.y(this.f22291a);
            u uVarY2 = u.y(this.f22292b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f22293c;
            return new C1733a(uVarY, uVarY2, cVar, l10 == null ? null : u.y(l10.longValue()), this.f22294d, null);
        }

        public b b(int i10) {
            this.f22294d = i10;
            return this;
        }

        public b c(long j10) {
            this.f22293c = Long.valueOf(j10);
            return this;
        }

        public b d(c cVar) {
            Objects.requireNonNull(cVar, "validator cannot be null");
            this.f22295e = cVar;
            return this;
        }

        b(C1733a c1733a) {
            this.f22291a = f22289f;
            this.f22292b = f22290g;
            this.f22295e = m.d(Long.MIN_VALUE);
            this.f22291a = c1733a.f22282a.f22436f;
            this.f22292b = c1733a.f22283b.f22436f;
            this.f22293c = Long.valueOf(c1733a.f22285d.f22436f);
            this.f22294d = c1733a.f22286e;
            this.f22295e = c1733a.f22284c;
        }
    }
}
