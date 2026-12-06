package Q5;

import R5.AbstractServiceConnectionC0855h;
import R5.C0848a;
import R5.C0849b;
import R5.G;
import R5.InterfaceC0860m;
import R5.w;
import S5.AbstractC0891c;
import S5.AbstractC0905q;
import S5.C0893e;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.AbstractC1514b;
import com.google.android.gms.common.api.internal.AbstractC1518f;
import com.google.android.gms.common.api.internal.C1515c;
import com.google.android.gms.common.api.internal.C1523k;
import com.google.android.gms.common.api.internal.M;
import java.util.Collections;
import p197o6.AbstractC2263i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Q5.a f6160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Q5.a.d f6161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0849b f6162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Looper f6163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f6164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f6165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0860m f6166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final C1515c f6167j;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f6168c = new C0134a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC0860m f6169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f6170b;

        /* JADX INFO: renamed from: Q5.e$a$a, reason: collision with other inner class name */
        public static class C0134a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private InterfaceC0860m f6171a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f6172b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.f6171a == null) {
                    this.f6171a = new C0848a();
                }
                if (this.f6172b == null) {
                    this.f6172b = Looper.getMainLooper();
                }
                return new a(this.f6171a, this.f6172b);
            }

            public C0134a b(Looper looper) {
                AbstractC0905q.m(looper, "Looper must not be null.");
                this.f6172b = looper;
                return this;
            }

            public C0134a c(InterfaceC0860m interfaceC0860m) {
                AbstractC0905q.m(interfaceC0860m, "StatusExceptionMapper must not be null.");
                this.f6171a = interfaceC0860m;
                return this;
            }
        }

        private a(InterfaceC0860m interfaceC0860m, Account account, Looper looper) {
            this.f6169a = interfaceC0860m;
            this.f6170b = looper;
        }
    }

    public e(Activity activity, Q5.a aVar, Q5.a.d dVar, a aVar2) {
        this(activity, activity, aVar, dVar, aVar2);
    }

    private final AbstractC1514b w(int i10, AbstractC1514b abstractC1514b) {
        abstractC1514b.l();
        this.f6167j.A(this, i10, abstractC1514b);
        return abstractC1514b;
    }

    private final AbstractC2263i x(int i10, AbstractC1518f abstractC1518f) {
        p197o6.j jVar = new p197o6.j();
        this.f6167j.B(this, i10, abstractC1518f, jVar, this.f6166i);
        return jVar.a();
    }

    public f g() {
        return this.f6165h;
    }

    protected C0893e.a h() {
        C0893e.a aVar = new C0893e.a();
        aVar.d(null);
        aVar.c(Collections.EMPTY_SET);
        aVar.e(this.f6158a.getClass().getName());
        aVar.b(this.f6158a.getPackageName());
        return aVar;
    }

    public AbstractC2263i i(AbstractC1518f abstractC1518f) {
        return x(2, abstractC1518f);
    }

    public AbstractC1514b j(AbstractC1514b abstractC1514b) {
        w(0, abstractC1514b);
        return abstractC1514b;
    }

    public AbstractC2263i k(AbstractC1518f abstractC1518f) {
        return x(0, abstractC1518f);
    }

    public AbstractC1514b l(AbstractC1514b abstractC1514b) {
        w(1, abstractC1514b);
        return abstractC1514b;
    }

    public AbstractC2263i m(AbstractC1518f abstractC1518f) {
        return x(1, abstractC1518f);
    }

    protected String n(Context context) {
        return null;
    }

    public final C0849b o() {
        return this.f6162e;
    }

    public Q5.a.d p() {
        return this.f6161d;
    }

    public Context q() {
        return this.f6158a;
    }

    protected String r() {
        return this.f6159b;
    }

    public Looper s() {
        return this.f6163f;
    }

    public final int t() {
        return this.f6164g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Q5.a.f u(Looper looper, M m10) {
        C0893e c0893eA = h().a();
        Q5.a.f fVarC = ((Q5.a.AbstractC0132a) AbstractC0905q.l(this.f6160c.a())).c(this.f6158a, looper, c0893eA, this.f6161d, m10, m10);
        String strR = r();
        if (strR != null && (fVarC instanceof AbstractC0891c)) {
            ((AbstractC0891c) fVarC).R(strR);
        }
        if (strR == null || !(fVarC instanceof AbstractServiceConnectionC0855h)) {
            return fVarC;
        }
        android.support.v4.media.session.b.a(fVarC);
        throw null;
    }

    public final G v(Context context, Handler handler) {
        return new G(context, handler, h().a());
    }

    public e(Activity activity, Q5.a aVar, Q5.a.d dVar, InterfaceC0860m interfaceC0860m) {
        a.C0134a c0134a = new a.C0134a();
        c0134a.c(interfaceC0860m);
        c0134a.b(activity.getMainLooper());
        this(activity, aVar, dVar, c0134a.a());
    }

    private e(Context context, Activity activity, Q5.a aVar, Q5.a.d dVar, a aVar2) {
        String strN;
        AbstractC0905q.m(context, "Null context is not permitted.");
        AbstractC0905q.m(aVar, "Api must not be null.");
        AbstractC0905q.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) AbstractC0905q.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f6158a = context2;
        if (Build.VERSION.SDK_INT >= 30) {
            strN = context.getAttributionTag();
        } else {
            strN = n(context);
        }
        this.f6159b = strN;
        this.f6160c = aVar;
        this.f6161d = dVar;
        this.f6163f = aVar2.f6170b;
        C0849b c0849bA = C0849b.a(aVar, dVar, strN);
        this.f6162e = c0849bA;
        this.f6165h = new w(this);
        C1515c c1515cU = C1515c.u(context2);
        this.f6167j = c1515cU;
        this.f6164g = c1515cU.l();
        this.f6166i = aVar2.f6169a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C1523k.u(activity, c1515cU, c0849bA);
        }
        c1515cU.F(this);
    }

    public e(Context context, Q5.a aVar, Q5.a.d dVar, a aVar2) {
        this(context, null, aVar, dVar, aVar2);
    }
}
