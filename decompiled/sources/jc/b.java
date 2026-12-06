package jc;

import kc.C2177y;
import kc.K;
import kc.L;
import kc.W;
import kc.Z;
import kc.b0;
import kc.c0;
import kc.d0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements p069ec.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f30563d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f30564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lc.e f30565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2177y f30566c;

    public static final class a extends b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
            super(new g(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, null, 65535, null), lc.g.a(), null);
        }
    }

    public /* synthetic */ b(g gVar, lc.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, eVar);
    }

    @Override // p069ec.f
    public lc.e a() {
        return this.f30565b;
    }

    @Override // p069ec.i
    public final String b(p069ec.h serializer, Object obj) {
        kotlin.jvm.internal.q.g(serializer, "serializer");
        L l10 = new L();
        try {
            K.a(this, l10, serializer, obj);
            return l10.toString();
        } finally {
            l10.h();
        }
    }

    public final Object c(p069ec.a deserializer, i element) {
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        kotlin.jvm.internal.q.g(element, "element");
        return b0.a(this, element, deserializer);
    }

    public final Object d(p069ec.a deserializer, String string) {
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        kotlin.jvm.internal.q.g(string, "string");
        Z z10 = new Z(string);
        Object objG = new W(this, d0.OBJ, z10, deserializer.getDescriptor(), null).G(deserializer);
        z10.v();
        return objG;
    }

    public final i e(p069ec.h serializer, Object obj) {
        kotlin.jvm.internal.q.g(serializer, "serializer");
        return c0.c(this, obj, serializer);
    }

    public final g f() {
        return this.f30564a;
    }

    public final C2177y g() {
        return this.f30566c;
    }

    public final i h(String string) {
        kotlin.jvm.internal.q.g(string, "string");
        return (i) d(k.f30605a, string);
    }

    private b(g gVar, lc.e eVar) {
        this.f30564a = gVar;
        this.f30565b = eVar;
        this.f30566c = new C2177y();
    }
}
