package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: androidx.media3.exoplayer.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1221h extends p152l0.D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f14707q = p191o0.N.I0(1001);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f14708r = p191o0.N.I0(1002);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f14709s = p191o0.N.I0(1003);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f14710t = p191o0.N.I0(1004);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f14711u = p191o0.N.I0(1005);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f14712v = p191o0.N.I0(1006);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14713j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f14714k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f14715l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C2212t f14716m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f14717n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final J0.D.b f14718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final boolean f14719p;

    private C1221h(int i10, Throwable th, int i11) {
        this(i10, th, null, i11, null, -1, null, 4, false);
    }

    public static C1221h d(Throwable th, String str, int i10, C2212t c2212t, int i11, boolean z10, int i12) {
        if (c2212t == null) {
            i11 = 4;
        }
        return new C1221h(1, th, null, i12, str, i10, c2212t, i11, z10);
    }

    public static C1221h e(IOException iOException, int i10) {
        return new C1221h(0, iOException, i10);
    }

    public static C1221h f(RuntimeException runtimeException, int i10) {
        return new C1221h(2, runtimeException, i10);
    }

    private static String g(int i10, String str, String str2, int i11, C2212t c2212t, int i12) {
        String str3;
        if (i10 == 0) {
            str3 = "Source error";
        } else if (i10 != 1) {
            str3 = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i11 + ", format=" + c2212t + ", format_supported=" + p191o0.N.f0(i12);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    C1221h c(J0.D.b bVar) {
        return new C1221h((String) p191o0.N.i(getMessage()), getCause(), this.f31034a, this.f14713j, this.f14714k, this.f14715l, this.f14716m, this.f14717n, bVar, this.f31035b, this.f14719p);
    }

    private C1221h(int i10, Throwable th, String str, int i11, String str2, int i12, C2212t c2212t, int i13, boolean z10) {
        this(g(i10, str, str2, i12, c2212t, i13), th, i11, i10, str2, i12, c2212t, i13, null, SystemClock.elapsedRealtime(), z10);
    }

    private C1221h(String str, Throwable th, int i10, int i11, String str2, int i12, C2212t c2212t, int i13, J0.D.b bVar, long j10, boolean z10) {
        super(str, th, i10, Bundle.EMPTY, j10);
        AbstractC2240a.a(!z10 || i11 == 1);
        AbstractC2240a.a(th != null || i11 == 3);
        this.f14713j = i11;
        this.f14714k = str2;
        this.f14715l = i12;
        this.f14716m = c2212t;
        this.f14717n = i13;
        this.f14718o = bVar;
        this.f14719p = z10;
    }
}
