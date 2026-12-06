package I0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p152l0.C2212t;
import p152l0.J;
import p166m1.t;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class a implements G0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0076a f3527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b[] f3528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3530h;

    /* JADX INFO: renamed from: I0.a$a, reason: collision with other inner class name */
    public static class C0076a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f3531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f3532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t[] f3533c;

        public C0076a(UUID uuid, byte[] bArr, t[] tVarArr) {
            this.f3531a = uuid;
            this.f3532b = bArr;
            this.f3533c = tVarArr;
        }
    }

    public a(int i10, int i11, long j10, long j11, long j12, int i12, boolean z10, C0076a c0076a, b[] bVarArr) {
        this(i10, i11, j11 == 0 ? -9223372036854775807L : N.h1(j11, 1000000L, j10), j12 != 0 ? N.h1(j12, 1000000L, j10) : -9223372036854775807L, i12, z10, c0076a, bVarArr);
    }

    @Override // G0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            J j10 = (J) arrayList.get(i10);
            b bVar2 = this.f3528f[j10.f31070b];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((C2212t[]) arrayList3.toArray(new C2212t[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f3543j[j10.f31071c]);
            i10++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((C2212t[]) arrayList3.toArray(new C2212t[0])));
        }
        return new a(this.f3523a, this.f3524b, this.f3529g, this.f3530h, this.f3525c, this.f3526d, this.f3527e, (b[]) arrayList2.toArray(new b[0]));
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3537d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3538e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3539f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3540g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f3541h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f3542i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final C2212t[] f3543j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f3544k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f3545l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f3546m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final List f3547n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final long[] f3548o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final long f3549p;

        public b(String str, String str2, int i10, String str3, long j10, String str4, int i11, int i12, int i13, int i14, String str5, C2212t[] c2212tArr, List list, long j11) {
            this(str, str2, i10, str3, j10, str4, i11, i12, i13, i14, str5, c2212tArr, list, N.i1(list, 1000000L, j10), N.h1(j11, 1000000L, j10));
        }

        public Uri a(int i10, int i11) {
            AbstractC2240a.g(this.f3543j != null);
            AbstractC2240a.g(this.f3547n != null);
            AbstractC2240a.g(i11 < this.f3547n.size());
            String string = Integer.toString(this.f3543j[i10].f31415i);
            String string2 = ((Long) this.f3547n.get(i11)).toString();
            return p191o0.J.f(this.f3545l, this.f3546m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        public b b(C2212t[] c2212tArr) {
            return new b(this.f3545l, this.f3546m, this.f3534a, this.f3535b, this.f3536c, this.f3537d, this.f3538e, this.f3539f, this.f3540g, this.f3541h, this.f3542i, c2212tArr, this.f3547n, this.f3548o, this.f3549p);
        }

        public long c(int i10) {
            if (i10 == this.f3544k - 1) {
                return this.f3549p;
            }
            long[] jArr = this.f3548o;
            return jArr[i10 + 1] - jArr[i10];
        }

        public int d(long j10) {
            return N.h(this.f3548o, j10, true, true);
        }

        public long e(int i10) {
            return this.f3548o[i10];
        }

        private b(String str, String str2, int i10, String str3, long j10, String str4, int i11, int i12, int i13, int i14, String str5, C2212t[] c2212tArr, List list, long[] jArr, long j11) {
            this.f3545l = str;
            this.f3546m = str2;
            this.f3534a = i10;
            this.f3535b = str3;
            this.f3536c = j10;
            this.f3537d = str4;
            this.f3538e = i11;
            this.f3539f = i12;
            this.f3540g = i13;
            this.f3541h = i14;
            this.f3542i = str5;
            this.f3543j = c2212tArr;
            this.f3547n = list;
            this.f3548o = jArr;
            this.f3549p = j11;
            this.f3544k = list.size();
        }
    }

    private a(int i10, int i11, long j10, long j11, int i12, boolean z10, C0076a c0076a, b[] bVarArr) {
        this.f3523a = i10;
        this.f3524b = i11;
        this.f3529g = j10;
        this.f3530h = j11;
        this.f3525c = i12;
        this.f3526d = z10;
        this.f3527e = c0076a;
        this.f3528f = bVarArr;
    }
}
