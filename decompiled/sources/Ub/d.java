package Ub;

import Ab.g;
import Ob.k;
import Tb.AbstractC0964y0;
import Tb.InterfaceC0917a0;
import Tb.InterfaceC0940m;
import Tb.J0;
import Tb.T;
import Tb.Y;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends e implements T {
    private volatile d _immediate;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f8530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f8531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f8533f;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0940m f8534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f8535b;

        public a(InterfaceC0940m interfaceC0940m, d dVar) {
            this.f8534a = interfaceC0940m;
            this.f8535b = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f8534a.h(this.f8535b, H.f36859a);
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f8537b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable) {
            super(1);
            this.f8537b = runnable;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return H.f36859a;
        }

        public final void invoke(Throwable th) {
            d.this.f8530c.removeCallbacks(this.f8537b);
        }
    }

    private d(Handler handler, String str, boolean z10) {
        super(null);
        this.f8530c = handler;
        this.f8531d = str;
        this.f8532e = z10;
        this._immediate = z10 ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, str, true);
            this._immediate = dVar;
        }
        this.f8533f = dVar;
    }

    private final void w1(g gVar, Runnable runnable) {
        AbstractC0964y0.c(gVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        Y.b().o1(gVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(d dVar, Runnable runnable) {
        dVar.f8530c.removeCallbacks(runnable);
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f8530c == this.f8530c;
    }

    public int hashCode() {
        return System.identityHashCode(this.f8530c);
    }

    @Override // Tb.T
    public InterfaceC0917a0 j(long j10, final Runnable runnable, g gVar) {
        if (this.f8530c.postDelayed(runnable, k.h(j10, 4611686018427387903L))) {
            return new InterfaceC0917a0() { // from class: Ub.c
                @Override // Tb.InterfaceC0917a0
                public final void dispose() {
                    d.y1(this.f8528a, runnable);
                }
            };
        }
        w1(gVar, runnable);
        return J0.f7692a;
    }

    @Override // Tb.G
    public void o1(g gVar, Runnable runnable) {
        if (this.f8530c.post(runnable)) {
            return;
        }
        w1(gVar, runnable);
    }

    @Override // Tb.T
    public void q0(long j10, InterfaceC0940m interfaceC0940m) {
        a aVar = new a(interfaceC0940m, this);
        if (this.f8530c.postDelayed(aVar, k.h(j10, 4611686018427387903L))) {
            interfaceC0940m.f(new b(aVar));
        } else {
            w1(interfaceC0940m.getContext(), aVar);
        }
    }

    @Override // Tb.G
    public boolean q1(g gVar) {
        return (this.f8532e && q.b(Looper.myLooper(), this.f8530c.getLooper())) ? false : true;
    }

    @Override // Tb.G
    public String toString() {
        String strT1 = t1();
        if (strT1 != null) {
            return strT1;
        }
        String string = this.f8531d;
        if (string == null) {
            string = this.f8530c.toString();
        }
        if (!this.f8532e) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // Tb.G0
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public d s1() {
        return this.f8533f;
    }

    public /* synthetic */ d(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }
}
