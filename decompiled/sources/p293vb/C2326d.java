package p293vb;

import Ab.d;
import Ab.g;
import Bb.b;
import Jb.n;
import kotlin.coroutines.jvm.internal.a;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: vb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2326d extends AbstractC2325c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f36864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f36865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f36866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f36867d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2326d(n block, Object obj) {
        super(null);
        q.g(block, "block");
        this.f36864a = block;
        this.f36865b = obj;
        q.e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f36866c = this;
        this.f36867d = AbstractC2324b.f36863a;
    }

    @Override // p293vb.AbstractC2325c
    public Object a(Object obj, d dVar) {
        q.e(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f36866c = dVar;
        this.f36865b = obj;
        Object objE = b.e();
        if (objE == b.e()) {
            h.c(dVar);
        }
        return objE;
    }

    public final Object c() {
        while (true) {
            Object obj = this.f36867d;
            d dVar = this.f36866c;
            if (dVar == null) {
                s.b(obj);
                return obj;
            }
            if (r.d(AbstractC2324b.f36863a, obj)) {
                try {
                    n nVar = this.f36864a;
                    Object obj2 = this.f36865b;
                    Object objD = !(nVar instanceof a) ? b.d(nVar, this, obj2, dVar) : ((n) O.e(nVar, 3)).invoke(this, obj2, dVar);
                    if (objD != b.e()) {
                        dVar.resumeWith(r.b(objD));
                    }
                } catch (Throwable th) {
                    r.a aVar = r.f36884b;
                    dVar.resumeWith(r.b(s.a(th)));
                }
            } else {
                this.f36867d = AbstractC2324b.f36863a;
                dVar.resumeWith(obj);
            }
        }
    }

    @Override // Ab.d
    public g getContext() {
        return Ab.h.f580a;
    }

    @Override // Ab.d
    public void resumeWith(Object obj) {
        this.f36866c = null;
        this.f36867d = obj;
    }
}
