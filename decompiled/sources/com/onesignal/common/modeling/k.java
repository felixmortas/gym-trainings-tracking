package com.onesignal.common.modeling;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public class k implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f23715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.common.events.b f23716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f23718d;

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f23719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23720b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, String str) {
            super(1);
            this.f23719a = hVar;
            this.f23720b = str;
        }

        public final void a(e it) {
            q.g(it, "it");
            it.d(this.f23719a, this.f23720b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((e) obj);
            return H.f36859a;
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f23721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23722b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar, String str) {
            super(1);
            this.f23721a = gVar;
            this.f23722b = str;
        }

        public final void a(e it) {
            q.g(it, "it");
            it.M(this.f23721a, this.f23722b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((e) obj);
            return H.f36859a;
        }
    }

    public k(i store) {
        q.g(store, "store");
        this.f23715a = store;
        this.f23716b = new com.onesignal.common.events.b();
        this.f23717c = "-singleton-";
        this.f23718d = new Object();
        store.B(this);
    }

    public g a() {
        synchronized (this) {
            g gVarI = this.f23715a.i(this.f23717c);
            if (gVarI != null) {
                return gVarI;
            }
            g gVarD = com.onesignal.common.modeling.b.a.d(this.f23715a, null, 1, null);
            if (gVarD != null) {
                gVarD.v0(this.f23717c);
                com.onesignal.common.modeling.b.a.b(this.f23715a, gVarD, null, 2, null);
                return gVarD;
            }
            throw new Exception("Unable to initialize model from store " + this.f23715a);
        }
    }

    @Override // com.onesignal.common.modeling.c
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        this.f23716b.d(new a(args, tag));
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void B(e handler) {
        q.g(handler, "handler");
        this.f23716b.B(handler);
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void k(e handler) {
        q.g(handler, "handler");
        this.f23716b.k(handler);
    }

    @Override // com.onesignal.common.modeling.c
    public void j(g model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
    }

    @Override // com.onesignal.common.modeling.d
    public void m(g model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        synchronized (this.f23718d) {
            g gVarA = a();
            gVarA.n0(this.f23717c, model);
            this.f23715a.v();
            this.f23716b.d(new b(gVarA, tag));
            H h10 = H.f36859a;
        }
    }

    @Override // com.onesignal.common.modeling.c
    public void v(g model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
    }
}
