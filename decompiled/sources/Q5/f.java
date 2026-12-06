package Q5;

import P5.C0838b;
import R5.C0853f;
import R5.I;
import R5.InterfaceC0851d;
import R5.InterfaceC0856i;
import R5.InterfaceC0859l;
import S5.AbstractC0905q;
import S5.C0893e;
import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.common.api.internal.AbstractC1514b;
import com.google.android.gms.common.api.internal.D;
import com.google.android.gms.common.api.internal.d0;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f6173a = Collections.newSetFromMap(new WeakHashMap());

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f6174a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f6178e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f6179f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f6180g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Context f6182i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private C0853f f6184k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private c f6186m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Looper f6187n;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f6175b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f6176c = new HashSet();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map f6181h = new p242s.a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Map f6183j = new p242s.a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f6185l = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private P5.h f6188o = P5.h.p();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Q5.a.AbstractC0132a f6189p = p158l6.d.f31827c;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ArrayList f6190q = new ArrayList();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final ArrayList f6191r = new ArrayList();

        public a(Context context) {
            this.f6182i = context;
            this.f6187n = context.getMainLooper();
            this.f6179f = context.getPackageName();
            this.f6180g = context.getClass().getName();
        }

        public a a(Q5.a aVar) {
            AbstractC0905q.m(aVar, "Api must not be null");
            this.f6183j.put(aVar, null);
            List listA = ((Q5.a.e) AbstractC0905q.m(aVar.c(), "Base client builder must not be null")).a(null);
            this.f6176c.addAll(listA);
            this.f6175b.addAll(listA);
            return this;
        }

        public a b(b bVar) {
            AbstractC0905q.m(bVar, "Listener must not be null");
            this.f6190q.add(bVar);
            return this;
        }

        public a c(c cVar) {
            AbstractC0905q.m(cVar, "Listener must not be null");
            this.f6191r.add(cVar);
            return this;
        }

        public f d() {
            AbstractC0905q.b(!this.f6183j.isEmpty(), "must call addApi() to add at least one API");
            C0893e c0893eF = f();
            Map mapK = c0893eF.k();
            p242s.a aVar = new p242s.a();
            p242s.a aVar2 = new p242s.a();
            ArrayList arrayList = new ArrayList();
            Q5.a aVar3 = null;
            boolean z10 = false;
            for (Q5.a aVar4 : this.f6183j.keySet()) {
                Object obj = this.f6183j.get(aVar4);
                boolean z11 = mapK.get(aVar4) != null;
                aVar.put(aVar4, Boolean.valueOf(z11));
                I i10 = new I(aVar4, z11);
                arrayList.add(i10);
                Q5.a.AbstractC0132a abstractC0132a = (Q5.a.AbstractC0132a) AbstractC0905q.l(aVar4.a());
                Q5.a.f fVarC = abstractC0132a.c(this.f6182i, this.f6187n, c0893eF, obj, i10, i10);
                aVar2.put(aVar4.b(), fVarC);
                if (abstractC0132a.b() == 1) {
                    z10 = obj != null;
                }
                if (fVarC.b()) {
                    if (aVar3 != null) {
                        throw new IllegalStateException(aVar4.d() + " cannot be used with " + aVar3.d());
                    }
                    aVar3 = aVar4;
                }
            }
            if (aVar3 != null) {
                if (z10) {
                    throw new IllegalStateException("With using " + aVar3.d() + ", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                }
                AbstractC0905q.p(this.f6174a == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", aVar3.d());
                AbstractC0905q.p(this.f6175b.equals(this.f6176c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", aVar3.d());
            }
            D d10 = new D(this.f6182i, new ReentrantLock(), this.f6187n, c0893eF, this.f6188o, this.f6189p, aVar, this.f6190q, this.f6191r, aVar2, this.f6185l, D.q(aVar2.values(), true), arrayList);
            synchronized (f.f6173a) {
                f.f6173a.add(d10);
            }
            if (this.f6185l >= 0) {
                d0.t(this.f6184k).u(this.f6185l, d10, this.f6186m);
            }
            return d10;
        }

        public a e(Handler handler) {
            AbstractC0905q.m(handler, "Handler must not be null");
            this.f6187n = handler.getLooper();
            return this;
        }

        public final C0893e f() {
            p158l6.a aVar = p158l6.a.f31815j;
            Map map = this.f6183j;
            Q5.a aVar2 = p158l6.d.f31831g;
            if (map.containsKey(aVar2)) {
                aVar = (p158l6.a) this.f6183j.get(aVar2);
            }
            return new C0893e(this.f6174a, this.f6175b, this.f6181h, this.f6177d, this.f6178e, this.f6179f, this.f6180g, aVar, false);
        }
    }

    public interface b extends InterfaceC0851d {
    }

    public interface c extends InterfaceC0856i {
    }

    public static Set g() {
        Set set = f6173a;
        synchronized (set) {
        }
        return set;
    }

    @ResultIgnorabilityUnspecified
    public abstract C0838b blockingConnect();

    public abstract void connect();

    public abstract void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract void disconnect();

    public abstract AbstractC1514b e(AbstractC1514b abstractC1514b);

    public abstract AbstractC1514b f(AbstractC1514b abstractC1514b);

    public Q5.a.f h(Q5.a.c cVar) {
        throw new UnsupportedOperationException();
    }

    public abstract Context i();

    public abstract Looper j();

    public abstract boolean k();

    public boolean l(InterfaceC0859l interfaceC0859l) {
        throw new UnsupportedOperationException();
    }

    public void m() {
        throw new UnsupportedOperationException();
    }

    public abstract void n(c cVar);

    public abstract void o(c cVar);
}
