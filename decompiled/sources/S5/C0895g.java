package S5;

import P5.C0840d;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: renamed from: S5.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0895g extends T5.a {
    public static final Parcelable.Creator<C0895g> CREATOR = new q0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Scope[] f7155o = new Scope[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final C0840d[] f7156p = new C0840d[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f7157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f7158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f7159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f7160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    IBinder f7161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Scope[] f7162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bundle f7163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Account f7164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    C0840d[] f7165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    C0840d[] f7166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f7167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f7168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f7169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f7170n;

    C0895g(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C0840d[] c0840dArr, C0840d[] c0840dArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f7155o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        c0840dArr = c0840dArr == null ? f7156p : c0840dArr;
        c0840dArr2 = c0840dArr2 == null ? f7156p : c0840dArr2;
        this.f7157a = i10;
        this.f7158b = i11;
        this.f7159c = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f7160d = "com.google.android.gms";
        } else {
            this.f7160d = str;
        }
        if (i10 < 2) {
            this.f7164h = iBinder != null ? AbstractBinderC0888a.c(InterfaceC0899k.a.b(iBinder)) : null;
        } else {
            this.f7161e = iBinder;
            this.f7164h = account;
        }
        this.f7162f = scopeArr;
        this.f7163g = bundle;
        this.f7165i = c0840dArr;
        this.f7166j = c0840dArr2;
        this.f7167k = z10;
        this.f7168l = i13;
        this.f7169m = z11;
        this.f7170n = str2;
    }

    public final String d() {
        return this.f7170n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        q0.a(this, parcel, i10);
    }
}
