package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: S5.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0902n extends T5.a {
    public static final Parcelable.Creator<C0902n> CREATOR = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f7195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f7196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f7200i;

    public C0902n(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f7192a = i10;
        this.f7193b = i11;
        this.f7194c = i12;
        this.f7195d = j10;
        this.f7196e = j11;
        this.f7197f = str;
        this.f7198g = str2;
        this.f7199h = i13;
        this.f7200i = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7192a;
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, i11);
        T5.c.h(parcel, 2, this.f7193b);
        T5.c.h(parcel, 3, this.f7194c);
        T5.c.j(parcel, 4, this.f7195d);
        T5.c.j(parcel, 5, this.f7196e);
        T5.c.m(parcel, 6, this.f7197f, false);
        T5.c.m(parcel, 7, this.f7198g, false);
        T5.c.h(parcel, 8, this.f7199h);
        T5.c.h(parcel, 9, this.f7200i);
        T5.c.b(parcel, iA);
    }
}
