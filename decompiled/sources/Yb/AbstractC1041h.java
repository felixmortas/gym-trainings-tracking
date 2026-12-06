package Yb;

import java.util.Iterator;
import p293vb.AbstractC2327e;

/* JADX INFO: renamed from: Yb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1041h {
    public static final void a(Ab.g gVar, Throwable th) {
        Iterator it = AbstractC1040g.a().iterator();
        while (it.hasNext()) {
            try {
                ((Tb.H) it.next()).V(gVar, th);
            } catch (Throwable th2) {
                AbstractC1040g.b(Tb.I.b(th, th2));
            }
        }
        try {
            AbstractC2327e.a(th, new C1042i(gVar));
        } catch (Throwable unused) {
        }
        AbstractC1040g.b(th);
    }
}
