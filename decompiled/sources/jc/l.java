package jc;

import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.K;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    public static final class a implements p097gc.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lazy f30613a;

        a(Function0 function0) {
            this.f30613a = p293vb.k.a(function0);
        }

        private final p097gc.e a() {
            return (p097gc.e) this.f30613a.getValue();
        }

        @Override // p097gc.e
        public boolean b() {
            return gc.e.a.c(this);
        }

        @Override // p097gc.e
        public int c(String name) {
            kotlin.jvm.internal.q.g(name, "name");
            return a().c(name);
        }

        @Override // p097gc.e
        public p097gc.i d() {
            return a().d();
        }

        @Override // p097gc.e
        public int e() {
            return a().e();
        }

        @Override // p097gc.e
        public String f(int i10) {
            return a().f(i10);
        }

        @Override // p097gc.e
        public List g(int i10) {
            return a().g(i10);
        }

        @Override // p097gc.e
        public List getAnnotations() {
            return gc.e.a.a(this);
        }

        @Override // p097gc.e
        public p097gc.e h(int i10) {
            return a().h(i10);
        }

        @Override // p097gc.e
        public String i() {
            return a().i();
        }

        @Override // p097gc.e
        public boolean isInline() {
            return gc.e.a.b(this);
        }

        @Override // p097gc.e
        public boolean j(int i10) {
            return a().j(i10);
        }
    }

    public static final h d(p111hc.e eVar) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        h hVar = eVar instanceof h ? (h) eVar : null;
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + K.b(eVar.getClass()));
    }

    public static final m e(p111hc.f fVar) {
        kotlin.jvm.internal.q.g(fVar, "<this>");
        m mVar = fVar instanceof m ? (m) fVar : null;
        if (mVar != null) {
            return mVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + K.b(fVar.getClass()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p097gc.e f(Function0 function0) {
        return new a(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(p111hc.e eVar) {
        d(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(p111hc.f fVar) {
        e(fVar);
    }
}
