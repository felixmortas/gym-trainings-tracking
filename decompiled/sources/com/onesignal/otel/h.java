package com.onesignal.otel;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p026bb.u;
import p293vb.H;
import p293vb.r;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements com.onesignal.otel.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f25719e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.otel.attributes.b f25720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.otel.attributes.a f25721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f25722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Xa.a f25723d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25725b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25727d;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25725b = obj;
            this.f25727d |= androidx.customview.widget.a.INVALID_ID;
            return h.d(h.this, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25729b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25731d;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25729b = obj;
            this.f25731d |= androidx.customview.widget.a.INVALID_ID;
            return h.e(h.this, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25733b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25735d;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25733b = obj;
            this.f25735d |= androidx.customview.widget.a.INVALID_ID;
            return h.this.f(this);
        }
    }

    public h(com.onesignal.otel.attributes.b osTopLevelFields, com.onesignal.otel.attributes.a osPerEventFields) {
        q.g(osTopLevelFields, "osTopLevelFields");
        q.g(osPerEventFields, "osPerEventFields");
        this.f25720a = osTopLevelFields;
        this.f25721b = osPerEventFields;
        this.f25722c = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object d(h hVar, Ab.d dVar) throws Throwable {
        b bVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25727d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25727d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = hVar.new b(dVar);
            }
        } else {
            bVar = hVar.new b(dVar);
        }
        Object objF = bVar.f25725b;
        Object objE = Bb.b.e();
        int i11 = bVar.f25727d;
        if (i11 == 0) {
            s.b(objF);
            bVar.f25727d = 1;
            objF = hVar.f(bVar);
            if (objF != objE) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objF);
            return objF;
        }
        s.b(objF);
        u uVarI = ((Xa.a) objF).i();
        bVar.f25724a = uVarI;
        bVar.f25727d = 2;
        Ab.i iVar = new Ab.i(Bb.b.c(bVar));
        r.a aVar = r.f36884b;
        iVar.resumeWith(r.b(uVarI.h().h(10L, TimeUnit.SECONDS)));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(bVar);
        }
        return objA == objE ? objE : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object e(h hVar, Ab.d dVar) {
        c cVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f25731d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f25731d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = hVar.new c(dVar);
            }
        } else {
            cVar = hVar.new c(dVar);
        }
        Object objF = cVar.f25729b;
        Object objE = Bb.b.e();
        int i11 = cVar.f25731d;
        if (i11 == 0) {
            s.b(objF);
            cVar.f25728a = hVar;
            cVar.f25731d = 1;
            objF = hVar.f(cVar);
            if (objF == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (h) cVar.f25728a;
            s.b(objF);
        }
        p067ea.d dVarA = ((Xa.a) objF).i().d("loggerBuilder").a().a();
        q.f(dVarA, "logRecordBuilder(...)");
        return j.a(dVarA, hVar.f25721b.a());
    }

    @Override // com.onesignal.otel.d
    public Object a(Ab.d dVar) {
        return e(this, dVar);
    }

    @Override // com.onesignal.otel.d
    public Object c(Ab.d dVar) {
        return d(this, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    protected final Object f(Ab.d dVar) {
        d dVar2;
        h hVar;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f25735d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f25735d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object objA = dVar2.f25733b;
        Object objE = Bb.b.e();
        int i11 = dVar2.f25735d;
        if (i11 == 0) {
            s.b(objA);
            com.onesignal.otel.attributes.b bVar = this.f25720a;
            dVar2.f25732a = this;
            dVar2.f25735d = 1;
            objA = bVar.a(dVar2);
            if (objA == objE) {
                return objE;
            }
            hVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (h) dVar2.f25732a;
            s.b(objA);
        }
        Map map = (Map) objA;
        synchronized (hVar.f25722c) {
            Xa.a aVar = hVar.f25723d;
            if (aVar != null) {
                return aVar;
            }
            Xa.a aVarG = hVar.g(map);
            hVar.f25723d = aVarG;
            return aVarG;
        }
    }

    protected abstract Xa.a g(Map map);

    @Override // com.onesignal.otel.d
    public void shutdown() {
        synchronized (this.f25722c) {
            try {
                Xa.a aVar = this.f25723d;
                if (aVar != null) {
                    aVar.shutdown();
                }
            } catch (Throwable unused) {
            }
            this.f25723d = null;
            H h10 = H.f36859a;
        }
    }
}
