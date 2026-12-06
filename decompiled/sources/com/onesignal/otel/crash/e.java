package com.onesignal.otel.crash;

import Tb.U;
import com.onesignal.otel.f;
import com.onesignal.otel.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f25711d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f25713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.otel.c f25714c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25716b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25718d;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25716b = obj;
            this.f25718d |= androidx.customview.widget.a.INVALID_ID;
            return e.this.b(this);
        }
    }

    public e(f openTelemetryRemote, g platformProvider, com.onesignal.otel.c logger) {
        q.g(openTelemetryRemote, "openTelemetryRemote");
        q.g(platformProvider, "platformProvider");
        q.g(logger, "logger");
        this.f25712a = openTelemetryRemote;
        this.f25713b = platformProvider;
        this.f25714c = logger;
    }

    private final Iterator a() {
        Iterator it = P8.b.f5832a.b(this.f25713b.f(), this.f25713b.v()).iterator();
        q.f(it, "iterator(...)");
        return it;
    }

    private final void c(Iterator it) {
        p068eb.f fVarB = this.f25712a.b();
        boolean z10 = false;
        while (it.hasNext() && !z10) {
            Ya.e eVarD = fVarB.D((Collection) it.next());
            this.f25714c.debug("Sending OneSignal crash report");
            z10 = !eVarD.h(30L, TimeUnit.SECONDS).g();
            this.f25714c.debug("Done OneSignal crash report, failed: " + z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Ab.d dVar) {
        b bVar;
        e eVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25718d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25718d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f25716b;
        Object objE = Bb.b.e();
        int i11 = bVar.f25718d;
        if (i11 == 0) {
            s.b(obj);
            c(a());
            long jV = this.f25713b.v();
            bVar.f25715a = this;
            bVar.f25718d = 1;
            if (U.a(jV, bVar) == objE) {
                return objE;
            }
            eVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (e) bVar.f25715a;
            s.b(obj);
        }
        eVar.c(eVar.a());
        return H.f36859a;
    }

    public final Object d(Ab.d dVar) {
        String strD = this.f25713b.d();
        if (strD != null && !q.b(strD, "NONE")) {
            this.f25714c.b("OtelCrashUploader: starting");
            Object objB = b(dVar);
            return objB == Bb.b.e() ? objB : H.f36859a;
        }
        this.f25714c.b("OtelCrashUploader: remote logging disabled (level: " + strD + ')');
        return H.f36859a;
    }
}
