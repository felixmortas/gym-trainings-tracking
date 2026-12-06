package B0;

import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import android.net.Uri;
import android.text.TextUtils;
import com.google.common.collect.AbstractC1768x;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p152l0.A;
import p152l0.B;
import p152l0.C2212t;
import p152l0.r;
import p191o0.AbstractC2240a;
import p191o0.H;
import p205p1.s;
import p295w0.x1;
import p322y1.C2433b;
import p322y1.C2436e;
import p322y1.C2439h;
import p322y1.C2441j;
import p322y1.J;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f653f = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private s.a f655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f657e;

    public c() {
        this(0, true);
    }

    private static void e(int i10, List list) {
        if (com.google.common.primitives.f.i(f653f, i10) == -1 || list.contains(Integer.valueOf(i10))) {
            return;
        }
        list.add(Integer.valueOf(i10));
    }

    private InterfaceC0884p g(int i10, C2212t c2212t, List list, H h10) {
        if (i10 == 0) {
            return new C2433b();
        }
        if (i10 == 1) {
            return new C2436e();
        }
        if (i10 == 2) {
            return new C2439h();
        }
        if (i10 == 7) {
            return new p153l1.f(0, 0L);
        }
        if (i10 == 8) {
            return h(this.f655c, this.f656d, h10, c2212t, list);
        }
        if (i10 == 11) {
            return i(this.f654b, this.f657e, c2212t, list, h10, this.f655c, this.f656d);
        }
        if (i10 != 13) {
            return null;
        }
        return new k(c2212t.f31410d, h10, this.f655c, this.f656d);
    }

    private static p166m1.h h(s.a aVar, boolean z10, H h10, C2212t c2212t, List list) {
        int i10 = k(c2212t) ? 4 : 0;
        if (!z10) {
            aVar = s.a.f33609a;
            i10 |= 32;
        }
        s.a aVar2 = aVar;
        int i11 = i10;
        if (list == null) {
            list = AbstractC1768x.w();
        }
        return new p166m1.h(aVar2, i11, h10, null, list, null);
    }

    private static J i(int i10, boolean z10, C2212t c2212t, List list, H h10, s.a aVar, boolean z11) {
        int i11;
        int i12 = i10 | 16;
        if (list != null) {
            i12 = i10 | 48;
        } else {
            list = z10 ? Collections.singletonList(new C2212t.b().o0("application/cea-608").K()) : Collections.EMPTY_LIST;
        }
        String str = c2212t.f31416j;
        if (!TextUtils.isEmpty(str)) {
            if (!B.b(str, "audio/mp4a-latm")) {
                i12 |= 2;
            }
            if (!B.b(str, "video/avc")) {
                i12 |= 4;
            }
        }
        if (z11) {
            i11 = 0;
        } else {
            aVar = s.a.f33609a;
            i11 = 1;
        }
        return new J(2, i11, aVar, h10, new C2441j(i12, list), 112800);
    }

    private static boolean k(C2212t c2212t) {
        A a10 = c2212t.f31417k;
        if (a10 == null) {
            return false;
        }
        for (int i10 = 0; i10 < a10.w(); i10++) {
            A.b bVarV = a10.v(i10);
            if (bVarV instanceof h) {
                return !((h) bVarV).f662c.isEmpty();
            }
        }
        return false;
    }

    private static boolean m(InterfaceC0884p interfaceC0884p, InterfaceC0885q interfaceC0885q) {
        try {
            return interfaceC0884p.i(interfaceC0885q);
        } catch (EOFException unused) {
            return false;
        } finally {
            interfaceC0885q.e();
        }
    }

    @Override // B0.e
    public C2212t c(C2212t c2212t) {
        String str;
        if (!this.f656d || !this.f655c.a(c2212t)) {
            return c2212t;
        }
        C2212t.b bVarS = c2212t.a().o0("application/x-media3-cues").S(this.f655c.b(c2212t));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c2212t.f31420n);
        if (c2212t.f31416j != null) {
            str = " " + c2212t.f31416j;
        } else {
            str = "";
        }
        sb2.append(str);
        return bVarS.O(sb2.toString()).s0(Long.MAX_VALUE).K();
    }

    @Override // B0.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a d(Uri uri, C2212t c2212t, List list, H h10, Map map, InterfaceC0885q interfaceC0885q, x1 x1Var) {
        int iA = r.a(c2212t.f31420n);
        int iB = r.b(map);
        int iC = r.c(uri);
        int[] iArr = f653f;
        ArrayList arrayList = new ArrayList(iArr.length);
        e(iA, arrayList);
        e(iB, arrayList);
        e(iC, arrayList);
        for (int i10 : iArr) {
            e(i10, arrayList);
        }
        interfaceC0885q.e();
        InterfaceC0884p interfaceC0884p = null;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            int iIntValue = ((Integer) arrayList.get(i11)).intValue();
            InterfaceC0884p interfaceC0884p2 = (InterfaceC0884p) AbstractC2240a.e(g(iIntValue, c2212t, list, h10));
            if (m(interfaceC0884p2, interfaceC0885q)) {
                return new a(interfaceC0884p2, c2212t, h10, this.f655c, this.f656d);
            }
            if (interfaceC0884p == null && (iIntValue == iA || iIntValue == iB || iIntValue == iC || iIntValue == 11)) {
                interfaceC0884p = interfaceC0884p2;
            }
        }
        return new a((InterfaceC0884p) AbstractC2240a.e(interfaceC0884p), c2212t, h10, this.f655c, this.f656d);
    }

    @Override // B0.e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c b(boolean z10) {
        this.f656d = z10;
        return this;
    }

    @Override // B0.e
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public c a(s.a aVar) {
        this.f655c = aVar;
        return this;
    }

    public c(int i10, boolean z10) {
        this.f654b = i10;
        this.f657e = z10;
        this.f655c = new p205p1.h();
    }
}
