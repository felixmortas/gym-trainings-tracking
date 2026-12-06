package com.brentvatne.exoplayer;

import com.google.common.collect.C1769y;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1355c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p193o2.d f18899a;

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.c$a */
    public static final class a implements O0.e.b {
        a() {
        }

        @Override // O0.e.b
        public C1769y c() {
            return C1355c.this.d();
        }
    }

    public C1355c(p193o2.d props) {
        kotlin.jvm.internal.q.g(props, "props");
        this.f18899a = props;
    }

    private final void c(C1769y.a aVar, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p293vb.q qVar = (p293vb.q) it.next();
            aVar.f(str, f((String) qVar.a(), qVar.b()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1769y d() {
        C1769y.a aVarU = C1769y.u();
        kotlin.jvm.internal.q.d(aVarU);
        c(aVarU, "CMCD-Object", this.f18899a.a());
        c(aVarU, "CMCD-Request", this.f18899a.b());
        c(aVarU, "CMCD-Session", this.f18899a.c());
        c(aVarU, "CMCD-Status", this.f18899a.d());
        C1769y c1769yE = aVarU.e();
        kotlin.jvm.internal.q.f(c1769yE, "build(...)");
        return c1769yE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final O0.e e(p152l0.x xVar) {
        return new O0.e(UUID.randomUUID().toString(), xVar.f31493a, new a(), g(this.f18899a.e()));
    }

    private final String f(String str, Object obj) {
        if (obj instanceof String) {
            return str + "=\"" + obj + "\"";
        }
        if (obj instanceof Number) {
            return str + com.amazon.a.a.o.b.f.f17905b + obj;
        }
        throw new IllegalArgumentException("Unsupported value type: " + obj.getClass());
    }

    private final int g(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        p219q2.a.b("CMCDConfig", "Unsupported mode: " + i10 + ", fallback on MODE_REQUEST_HEADER");
        return 0;
    }

    public final O0.e.a h() {
        return new O0.e.a() { // from class: com.brentvatne.exoplayer.b
            @Override // O0.e.a
            public final O0.e a(p152l0.x xVar) {
                return this.f18898a.e(xVar);
            }
        };
    }
}
