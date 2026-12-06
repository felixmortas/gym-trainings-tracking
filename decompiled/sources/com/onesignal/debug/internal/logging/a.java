package com.onesignal.debug.internal.logging;

import L7.f;
import Rb.m;
import Tb.AbstractC0932i;
import Tb.J;
import Tb.K;
import Tb.R0;
import Tb.Y;
import android.app.Activity;
import android.app.AlertDialog;
import android.util.Log;
import com.onesignal.otel.n;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.AbstractC2327e;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f24213b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.onesignal.otel.f f24215d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24212a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CopyOnWriteArraySet f24214c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile Function1 f24216e = c.f24226a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final J f24217f = K.a(R0.b(null, 1, null).i0(Y.a()));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Z7.b f24218g = Z7.b.WARN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Z7.b f24219h = Z7.b.NONE;

    /* JADX INFO: renamed from: com.onesignal.debug.internal.logging.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0417a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24220a;

        static {
            int[] iArr = new int[Z7.b.values().length];
            try {
                iArr[Z7.b.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Z7.b.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Z7.b.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Z7.b.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Z7.b.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Z7.b.FATAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f24220a = iArr;
        }
    }

    static final class b extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.onesignal.otel.f f24222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Z7.b f24223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f24224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Throwable f24225e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.onesignal.otel.f fVar, Z7.b bVar, String str, Throwable th, Ab.d dVar) {
            super(2, dVar);
            this.f24222b = fVar;
            this.f24223c = bVar;
            this.f24224d = str;
            this.f24225e = th;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new b(this.f24222b, this.f24223c, this.f24224d, this.f24225e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24221a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    n nVar = n.f25743a;
                    com.onesignal.otel.f fVar = this.f24222b;
                    String strName = this.f24223c.name();
                    String str = this.f24224d;
                    Throwable th = this.f24225e;
                    String name = th != null ? th.getClass().getName() : null;
                    Throwable th2 = this.f24225e;
                    String message = th2 != null ? th2.getMessage() : null;
                    Throwable th3 = this.f24225e;
                    String strB = th3 != null ? AbstractC2327e.b(th3) : null;
                    this.f24221a = 1;
                    if (nVar.a(fVar, strName, str, name, message, strB, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            } catch (Throwable th4) {
                Log.e("OneSignal", "Failed to log to Otel: " + th4.getMessage(), th4);
            }
            return H.f36859a;
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f24226a = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Z7.b it) {
            q.g(it, "it");
            return Boolean.FALSE;
        }
    }

    static final class d extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Z7.b f24228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24229c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Z7.b bVar, String str, Ab.d dVar) {
            super(1, dVar);
            this.f24228b = bVar;
            this.f24229c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new d(this.f24228b, this.f24229c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((d) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24227a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            f fVarI = a.f24212a.i();
            Activity activityB = fVarI != null ? fVarI.b() : null;
            if (activityB != null) {
                new AlertDialog.Builder(activityB).setTitle(this.f24228b.toString()).setMessage(this.f24229c).show();
            }
            return H.f36859a;
        }
    }

    private a() {
    }

    public static final boolean a(Z7.b level) {
        q.g(level, "level");
        return level.compareTo(f24219h) < 1 || level.compareTo(f24218g) < 1;
    }

    private final void b(Z7.b bVar, String str, Throwable th) {
        CopyOnWriteArraySet copyOnWriteArraySet = f24214c;
        if (copyOnWriteArraySet.isEmpty()) {
            return;
        }
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        Iterator it = copyOnWriteArraySet.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            new Z7.c(bVar, str);
            throw null;
        }
    }

    public static final void c(String message, Throwable th) {
        q.g(message, "message");
        m(Z7.b.DEBUG, message, th);
    }

    public static /* synthetic */ void d(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        c(str, th);
    }

    public static final void e(String message, Throwable th) {
        q.g(message, "message");
        m(Z7.b.ERROR, message, th);
    }

    public static /* synthetic */ void f(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        e(str, th);
    }

    public static final void g(String message, Throwable th) {
        q.g(message, "message");
        m(Z7.b.FATAL, message, th);
    }

    public static /* synthetic */ void h(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        g(str, th);
    }

    public static final void j(String message, Throwable th) {
        q.g(message, "message");
        m(Z7.b.INFO, message, th);
    }

    public static /* synthetic */ void k(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        j(str, th);
    }

    public static final void l(Z7.b level, String message) {
        q.g(level, "level");
        q.g(message, "message");
        m(level, message, null);
    }

    public static final void m(Z7.b level, String message, Throwable th) {
        q.g(level, "level");
        q.g(message, "message");
        String str = '[' + Thread.currentThread().getName() + "] " + message;
        a aVar = f24212a;
        aVar.n(level, str, th);
        aVar.t(level, str, th);
        aVar.b(level, str, th);
        aVar.o(level, str, th);
    }

    private final void n(Z7.b bVar, String str, Throwable th) {
        if (bVar.compareTo(f24218g) >= 1) {
            return;
        }
        switch (C0417a.f24220a[bVar.ordinal()]) {
            case 1:
                Log.v("OneSignal", str, th);
                break;
            case 2:
                Log.d("OneSignal", str, th);
                break;
            case 3:
                Log.i("OneSignal", str, th);
                break;
            case 4:
                Log.w("OneSignal", str, th);
                break;
            case 5:
            case 6:
                Log.e("OneSignal", str, th);
                break;
        }
    }

    private final void o(Z7.b bVar, String str, Throwable th) {
        com.onesignal.otel.f fVar = f24215d;
        if (fVar == null || bVar == Z7.b.NONE || !((Boolean) f24216e.invoke(bVar)).booleanValue()) {
            return;
        }
        AbstractC0932i.d(f24217f, null, null, new b(fVar, bVar, str, th, null), 3, null);
    }

    public static final void q(Z7.b bVar) {
        q.g(bVar, "<set-?>");
        f24218g = bVar;
    }

    public static final void s(Z7.b bVar) {
        q.g(bVar, "<set-?>");
        f24219h = bVar;
    }

    private final void t(Z7.b bVar, String str, Throwable th) {
        if (bVar.compareTo(f24219h) >= 1) {
            return;
        }
        try {
            String strF = m.f(str + '\n');
            if (th != null) {
                String str2 = strF + th.getMessage();
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                strF = str2 + stringWriter;
            }
            com.onesignal.common.threading.c.e(new d(bVar, strF, null));
        } catch (Throwable th2) {
            Log.e("OneSignal", "Error showing logging message.", th2);
        }
    }

    public static final void u(String message, Throwable th) {
        q.g(message, "message");
        m(Z7.b.VERBOSE, message, th);
    }

    public static /* synthetic */ void v(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        u(str, th);
    }

    public static final void w(String message, Throwable th) {
        q.g(message, "message");
        m(Z7.b.WARN, message, th);
    }

    public static /* synthetic */ void x(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        w(str, th);
    }

    public final f i() {
        return f24213b;
    }

    public final void p(f fVar) {
        f24213b = fVar;
    }

    public final void r(com.onesignal.otel.f fVar, Function1 shouldSend) {
        q.g(shouldSend, "shouldSend");
        f24215d = fVar;
        f24216e = shouldSend;
    }
}
