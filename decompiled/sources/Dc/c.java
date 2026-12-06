package Dc;

import Cc.AbstractC0721l;
import Cc.N;
import java.io.IOException;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import p306wb.C2391h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final void a(AbstractC0721l abstractC0721l, N dir, boolean z10) throws IOException {
        q.g(abstractC0721l, "<this>");
        q.g(dir, "dir");
        C2391h c2391h = new C2391h();
        for (N nK = dir; nK != null && !abstractC0721l.g(nK); nK = nK.k()) {
            c2391h.addFirst(nK);
        }
        if (z10 && c2391h.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = c2391h.iterator();
        while (it.hasNext()) {
            abstractC0721l.c((N) it.next());
        }
    }

    public static final boolean b(AbstractC0721l abstractC0721l, N path) {
        q.g(abstractC0721l, "<this>");
        q.g(path, "path");
        return abstractC0721l.h(path) != null;
    }
}
