package p053da;

import p095ga.k;
import p095ga.l;
import p095ga.m;
import p095ga.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i implements p095ga.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p095ga.i f27525a = i(m.a(), k.a(), l.a(), n.a(), false, false);

    public static p095ga.i h(String str, String str2, l lVar, n nVar, boolean z10, boolean z11) {
        return (z11 || (k.c(str2) && m.c(str))) ? i(str, str2, lVar, nVar, z10, true) : i(m.a(), k.a(), lVar, nVar, z10, false);
    }

    private static b i(String str, String str2, l lVar, n nVar, boolean z10, boolean z11) {
        return new b(str, str2, lVar, nVar, z10, z11);
    }

    public abstract boolean j();
}
