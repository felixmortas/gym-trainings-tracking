package V7;

import U7.f;
import com.onesignal.common.modeling.d;
import com.onesignal.common.modeling.e;
import com.onesignal.common.modeling.g;
import com.onesignal.common.modeling.h;
import java.io.Closeable;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements e, com.onesignal.core.internal.startup.a, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f8762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U7.e f8763b;

    public b(d store, U7.e opRepo) {
        q.g(store, "store");
        q.g(opRepo, "opRepo");
        this.f8762a = store;
        this.f8763b = opRepo;
    }

    @Override // com.onesignal.common.modeling.e
    public void M(g model, String tag) {
        f fVarA;
        q.g(model, "model");
        q.g(tag, "tag");
        if (q.b(tag, "NORMAL") && (fVarA = a(model)) != null) {
            U7.e.a.a(this.f8763b, fVarA, false, 2, null);
        }
    }

    public abstract f a(g gVar);

    public abstract f b(g gVar, String str, String str2, Object obj, Object obj2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f8762a.k(this);
    }

    @Override // com.onesignal.common.modeling.e
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        if (q.b(tag, "NORMAL")) {
            g gVarA = args.a();
            q.e(gVarA, "null cannot be cast to non-null type TModel of com.onesignal.core.internal.operations.listeners.SingletonModelStoreListener");
            f fVarB = b(gVarA, args.d(), args.e(), args.c(), args.b());
            if (fVarB != null) {
                U7.e.a.a(this.f8763b, fVarB, false, 2, null);
            }
        }
    }

    @Override // com.onesignal.core.internal.startup.a
    public void i() {
        this.f8762a.B(this);
    }
}
