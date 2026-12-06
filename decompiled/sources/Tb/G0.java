package Tb;

import Yb.AbstractC1047n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class G0 extends G {
    @Override // Tb.G
    public G r1(int i10) {
        AbstractC1047n.a(i10);
        return this;
    }

    public abstract G0 s1();

    protected final String t1() {
        G0 g0S1;
        G0 g0C = Y.c();
        if (this == g0C) {
            return "Dispatchers.Main";
        }
        try {
            g0S1 = g0C.s1();
        } catch (UnsupportedOperationException unused) {
            g0S1 = null;
        }
        if (this == g0S1) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
