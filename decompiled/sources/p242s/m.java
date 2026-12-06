package p242s;

import kotlin.jvm.internal.q;
import p255t.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f35447a = new Object();

    public static final Object c(l lVar, int i10) {
        Object obj;
        q.g(lVar, "<this>");
        int iA = a.a(lVar.f35444b, lVar.f35446d, i10);
        if (iA < 0 || (obj = lVar.f35445c[iA]) == f35447a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(l lVar) {
        int i10 = lVar.f35446d;
        int[] iArr = lVar.f35444b;
        Object[] objArr = lVar.f35445c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f35447a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        lVar.f35443a = false;
        lVar.f35446d = i11;
    }
}
