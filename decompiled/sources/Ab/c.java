package Ab;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements g, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.b f571b;

    private static final class a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0010a f572b = new C0010a(null);
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g[] f573a;

        /* JADX INFO: renamed from: Ab.c$a$a, reason: collision with other inner class name */
        public static final class C0010a {
            public /* synthetic */ C0010a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0010a() {
            }
        }

        public a(g[] elements) {
            q.g(elements, "elements");
            this.f573a = elements;
        }

        private final Object readResolve() {
            g[] gVarArr = this.f573a;
            g gVarI0 = h.f580a;
            for (g gVar : gVarArr) {
                gVarI0 = gVarI0.i0(gVar);
            }
            return gVarI0;
        }
    }

    static final class b extends r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f574a = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String acc, g.b element) {
            q.g(acc, "acc");
            q.g(element, "element");
            if (acc.length() == 0) {
                return element.toString();
            }
            return acc + ", " + element;
        }
    }

    /* JADX INFO: renamed from: Ab.c$c, reason: collision with other inner class name */
    static final class C0011c extends r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g[] f575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ H f576b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0011c(g[] gVarArr, H h10) {
            super(2);
            this.f575a = gVarArr;
            this.f576b = h10;
        }

        public final void a(p293vb.H h10, g.b element) {
            q.g(h10, "<anonymous parameter 0>");
            q.g(element, "element");
            g[] gVarArr = this.f575a;
            H h11 = this.f576b;
            int i10 = h11.f30992a;
            h11.f30992a = i10 + 1;
            gVarArr[i10] = element;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p293vb.H) obj, (g.b) obj2);
            return p293vb.H.f36859a;
        }
    }

    public c(g left, g.b element) {
        q.g(left, "left");
        q.g(element, "element");
        this.f570a = left;
        this.f571b = element;
    }

    private final boolean c(g.b bVar) {
        return q.b(d(bVar.getKey()), bVar);
    }

    private final boolean e(c cVar) {
        while (c(cVar.f571b)) {
            g gVar = cVar.f570a;
            if (!(gVar instanceof c)) {
                q.e(gVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return c((g.b) gVar);
            }
            cVar = (c) gVar;
        }
        return false;
    }

    private final int f() {
        int i10 = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.f570a;
            cVar = gVar instanceof c ? (c) gVar : null;
            if (cVar == null) {
                return i10;
            }
            i10++;
        }
    }

    private final Object writeReplace() {
        int iF = f();
        g[] gVarArr = new g[iF];
        H h10 = new H();
        g1(p293vb.H.f36859a, new C0011c(gVarArr, h10));
        if (h10.f30992a == iF) {
            return new a(gVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // Ab.g
    public g N0(g.c key) {
        q.g(key, "key");
        if (this.f571b.d(key) != null) {
            return this.f570a;
        }
        g gVarN0 = this.f570a.N0(key);
        if (gVarN0 == this.f570a) {
            return this;
        }
        return gVarN0 == h.f580a ? this.f571b : new c(gVarN0, this.f571b);
    }

    @Override // Ab.g
    public g.b d(g.c key) {
        q.g(key, "key");
        c cVar = this;
        while (true) {
            g.b bVarD = cVar.f571b.d(key);
            if (bVarD != null) {
                return bVarD;
            }
            g gVar = cVar.f570a;
            if (!(gVar instanceof c)) {
                return gVar.d(key);
            }
            cVar = (c) gVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f() == f() && cVar.e(this);
    }

    @Override // Ab.g
    public Object g1(Object obj, Function2 operation) {
        q.g(operation, "operation");
        return operation.invoke(this.f570a.g1(obj, operation), this.f571b);
    }

    public int hashCode() {
        return this.f570a.hashCode() + this.f571b.hashCode();
    }

    @Override // Ab.g
    public g i0(g gVar) {
        return g.a.a(this, gVar);
    }

    public String toString() {
        return '[' + ((String) g1("", b.f574a)) + ']';
    }
}
