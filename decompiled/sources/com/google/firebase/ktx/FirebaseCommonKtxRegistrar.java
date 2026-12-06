package com.google.firebase.ktx;

import Tb.AbstractC0941m0;
import Tb.G;
import U6.C0994c;
import U6.D;
import U6.InterfaceC0995d;
import U6.g;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23397a = new a();

        @Override // U6.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final G a(InterfaceC0995d interfaceC0995d) {
            Object objF = interfaceC0995d.f(D.a(T6.a.class, Executor.class));
            q.f(objF, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return AbstractC0941m0.a((Executor) objF);
        }
    }

    public static final class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23398a = new b();

        @Override // U6.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final G a(InterfaceC0995d interfaceC0995d) {
            Object objF = interfaceC0995d.f(D.a(T6.c.class, Executor.class));
            q.f(objF, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return AbstractC0941m0.a((Executor) objF);
        }
    }

    public static final class c implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f23399a = new c();

        @Override // U6.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final G a(InterfaceC0995d interfaceC0995d) {
            Object objF = interfaceC0995d.f(D.a(T6.b.class, Executor.class));
            q.f(objF, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return AbstractC0941m0.a((Executor) objF);
        }
    }

    public static final class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f23400a = new d();

        @Override // U6.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final G a(InterfaceC0995d interfaceC0995d) {
            Object objF = interfaceC0995d.f(D.a(T6.d.class, Executor.class));
            q.f(objF, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return AbstractC0941m0.a((Executor) objF);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0994c> getComponents() {
        C0994c c0994cD = C0994c.c(D.a(T6.a.class, G.class)).b(U6.q.j(D.a(T6.a.class, Executor.class))).e(a.f23397a).d();
        q.f(c0994cD, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C0994c c0994cD2 = C0994c.c(D.a(T6.c.class, G.class)).b(U6.q.j(D.a(T6.c.class, Executor.class))).e(b.f23398a).d();
        q.f(c0994cD2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C0994c c0994cD3 = C0994c.c(D.a(T6.b.class, G.class)).b(U6.q.j(D.a(T6.b.class, Executor.class))).e(c.f23399a).d();
        q.f(c0994cD3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C0994c c0994cD4 = C0994c.c(D.a(T6.d.class, G.class)).b(U6.q.j(D.a(T6.d.class, Executor.class))).e(d.f23400a).d();
        q.f(c0994cD4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return AbstractC2399p.n(c0994cD, c0994cD2, c0994cD3, c0994cD4);
    }
}
