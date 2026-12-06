package R6;

import I.m;
import S5.AbstractC0903o;
import S5.AbstractC0905q;
import U6.C0994c;
import U6.n;
import U6.w;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.lifecycle.AbstractC1208l;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C1513a;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f6467k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Map f6468l = new p242s.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f6471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f6472d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f6475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p078f7.b f6476h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f6473e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f6474f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f6477i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f6478j = new CopyOnWriteArrayList();

    public interface a {
        void a(boolean z10);
    }

    private static class b implements ComponentCallbacks2C1513a.InterfaceC0367a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference f6479a = new AtomicReference();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (X5.j.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f6479a.get() == null) {
                    b bVar = new b();
                    if (AbstractC1208l.a(f6479a, null, bVar)) {
                        ComponentCallbacks2C1513a.c(application);
                        ComponentCallbacks2C1513a.b().a(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C1513a.InterfaceC0367a
        public void a(boolean z10) {
            synchronized (e.f6467k) {
                try {
                    for (e eVar : new ArrayList(e.f6468l.values())) {
                        if (eVar.f6473e.get()) {
                            eVar.v(z10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference f6480b = new AtomicReference();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6481a;

        public c(Context context) {
            this.f6481a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f6480b.get() == null) {
                c cVar = new c(context);
                if (AbstractC1208l.a(f6480b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f6481a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (e.f6467k) {
                try {
                    Iterator it = e.f6468l.values().iterator();
                    while (it.hasNext()) {
                        ((e) it.next()).o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected e(final Context context, String str, k kVar) {
        this.f6469a = (Context) AbstractC0905q.l(context);
        this.f6470b = AbstractC0905q.f(str);
        this.f6471c = (k) AbstractC0905q.l(kVar);
        l lVarB = FirebaseInitProvider.b();
        p198o7.c.b("Firebase");
        p198o7.c.b("ComponentDiscovery");
        List listB = U6.f.c(context, ComponentDiscoveryService.class).b();
        p198o7.c.a();
        p198o7.c.b("Runtime");
        n.b bVarF = n.k(V6.l.INSTANCE).d(listB).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(C0994c.q(context, Context.class, new Class[0])).b(C0994c.q(this, e.class, new Class[0])).b(C0994c.q(kVar, k.class, new Class[0])).f(new p198o7.b());
        if (m.a(context) && FirebaseInitProvider.c()) {
            bVarF.b(C0994c.q(lVarB, l.class, new Class[0]));
        }
        n nVarE = bVarF.e();
        this.f6472d = nVarE;
        p198o7.c.a();
        this.f6475g = new w(new p078f7.b() { // from class: R6.c
            @Override // p078f7.b
            public final Object get() {
                return e.b(this.f6464a, context);
            }
        });
        this.f6476h = nVarE.g(p050d7.f.class);
        g(new a() { // from class: R6.d
            @Override // R6.e.a
            public final void a(boolean z10) {
                e.a(this.f6466a, z10);
            }
        });
        p198o7.c.a();
    }

    public static /* synthetic */ void a(e eVar, boolean z10) {
        if (z10) {
            eVar.getClass();
        } else {
            ((p050d7.f) eVar.f6476h.get()).h();
        }
    }

    public static /* synthetic */ p146k7.a b(e eVar, Context context) {
        return new p146k7.a(context, eVar.n(), (p036c7.c) eVar.f6472d.a(p036c7.c.class));
    }

    private void h() {
        AbstractC0905q.o(!this.f6474f.get(), "FirebaseApp was deleted");
    }

    public static e k() {
        e eVar;
        synchronized (f6467k) {
            try {
                eVar = (e) f6468l.get("[DEFAULT]");
                if (eVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + X5.l.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((p050d7.f) eVar.f6476h.get()).h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!m.a(this.f6469a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            c.b(this.f6469a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.f6472d.n(t());
        ((p050d7.f) this.f6476h.get()).h();
    }

    public static e p(Context context) {
        synchronized (f6467k) {
            try {
                if (f6468l.containsKey("[DEFAULT]")) {
                    return k();
                }
                k kVarA = k.a(context);
                if (kVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return q(context, kVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static e q(Context context, k kVar) {
        return r(context, kVar, "[DEFAULT]");
    }

    public static e r(Context context, k kVar, String str) {
        e eVar;
        b.c(context);
        String strU = u(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f6467k) {
            Map map = f6468l;
            AbstractC0905q.o(!map.containsKey(strU), "FirebaseApp name " + strU + " already exists!");
            AbstractC0905q.m(context, "Application context cannot be null.");
            eVar = new e(context, strU, kVar);
            map.put(strU, eVar);
        }
        eVar.o();
        return eVar;
    }

    private static String u(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(boolean z10) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f6477i.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(z10);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f6470b.equals(((e) obj).l());
        }
        return false;
    }

    public void g(a aVar) {
        h();
        if (this.f6473e.get() && ComponentCallbacks2C1513a.b().d()) {
            aVar.a(true);
        }
        this.f6477i.add(aVar);
    }

    public int hashCode() {
        return this.f6470b.hashCode();
    }

    public Object i(Class cls) {
        h();
        return this.f6472d.a(cls);
    }

    public Context j() {
        h();
        return this.f6469a;
    }

    public String l() {
        h();
        return this.f6470b;
    }

    public k m() {
        h();
        return this.f6471c;
    }

    public String n() {
        return X5.c.a(l().getBytes(Charset.defaultCharset())) + "+" + X5.c.a(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        h();
        return ((p146k7.a) this.f6475g.get()).b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        return AbstractC0903o.c(this).a("name", this.f6470b).a(RRWebOptionsEvent.EVENT_TAG, this.f6471c).toString();
    }
}
