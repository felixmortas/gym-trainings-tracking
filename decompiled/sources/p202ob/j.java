package p202ob;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import p163lb.f;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f33490c = Logger.getLogger(j.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f33491a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f33492b = new HashMap();

    public static /* synthetic */ h a(h hVar, f fVar) {
        return hVar;
    }

    public h b(final h hVar) {
        f fVarB = hVar.b();
        synchronized (this.f33491a) {
            h hVar2 = (h) this.f33492b.computeIfAbsent(fVarB, new Function() { // from class: ob.i
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return j.a(hVar, (f) obj);
                }
            });
            if (hVar == hVar2 && f33490c.isLoggable(Level.WARNING)) {
                for (h hVar3 : new ArrayList(this.f33492b.values())) {
                    if (hVar3 != hVar) {
                        f fVarB2 = hVar3.b();
                        if (fVarB2.d().equalsIgnoreCase(fVarB.d())) {
                            f33490c.log(Level.WARNING, f.a(fVarB2, fVarB));
                            break;
                        }
                    }
                }
                return hVar2;
            }
            return hVar2;
        }
    }
}
