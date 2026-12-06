package V7;

import U7.e;
import U7.f;
import com.onesignal.common.modeling.c;
import com.onesignal.common.modeling.g;
import com.onesignal.common.modeling.h;
import java.io.Closeable;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements c, com.onesignal.core.internal.startup.a, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.common.modeling.b f8760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f8761b;

    public a(com.onesignal.common.modeling.b store, e opRepo) {
        q.g(store, "store");
        q.g(opRepo, "opRepo");
        this.f8760a = store;
        this.f8761b = opRepo;
    }

    public abstract f a(g gVar);

    public abstract f b(g gVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f8760a.k(this);
    }

    @Override // com.onesignal.common.modeling.c
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        if (q.b(tag, "NORMAL")) {
            g gVarA = args.a();
            q.e(gVarA, "null cannot be cast to non-null type TModel of com.onesignal.core.internal.operations.listeners.ModelStoreListener");
            f fVarK = k(gVarA, args.d(), args.e(), args.c(), args.b());
            if (fVarK != null) {
                e.a.a(this.f8761b, fVarK, false, 2, null);
            }
        }
    }

    @Override // com.onesignal.core.internal.startup.a
    public void i() {
        this.f8760a.B(this);
    }

    @Override // com.onesignal.common.modeling.c
    public void j(g model, String tag) {
        f fVarB;
        q.g(model, "model");
        q.g(tag, "tag");
        if (q.b(tag, "NORMAL") && (fVarB = b(model)) != null) {
            e.a.a(this.f8761b, fVarB, false, 2, null);
        }
    }

    public abstract f k(g gVar, String str, String str2, Object obj, Object obj2);

    @Override // com.onesignal.common.modeling.c
    public void v(g model, String tag) {
        f fVarA;
        q.g(model, "model");
        q.g(tag, "tag");
        if (q.b(tag, "NORMAL") && (fVarA = a(model)) != null) {
            e.a.a(this.f8761b, fVarA, false, 2, null);
        }
    }
}
