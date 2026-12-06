package androidx.work.impl.foreground;

import T1.f;
import T1.k;
import V1.c;
import V1.d;
import V1.e;
import Y1.m;
import Y1.u;
import Y1.x;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.E;
import androidx.work.impl.InterfaceC1273e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class b implements c, InterfaceC1273e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f16662k = k.i("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f16663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E f16664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p003a2.b f16665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f16666d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    m f16667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map f16668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map f16669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Set f16670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final d f16671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private InterfaceC0293b f16672j;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f16673a;

        a(String str) {
            this.f16673a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            u uVarH = b.this.f16664b.s().h(this.f16673a);
            if (uVarH == null || !uVarH.h()) {
                return;
            }
            synchronized (b.this.f16666d) {
                b.this.f16669g.put(x.a(uVarH), uVarH);
                b.this.f16670h.add(uVarH);
                b bVar = b.this;
                bVar.f16671i.a(bVar.f16670h);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.b$b, reason: collision with other inner class name */
    interface InterfaceC0293b {
        void a(int i10, Notification notification);

        void c(int i10, int i11, Notification notification);

        void d(int i10);

        void stop();
    }

    b(Context context) {
        this.f16663a = context;
        E eQ = E.q(context);
        this.f16664b = eQ;
        this.f16665c = eQ.w();
        this.f16667e = null;
        this.f16668f = new LinkedHashMap();
        this.f16670h = new HashSet();
        this.f16669g = new HashMap();
        this.f16671i = new e(this.f16664b.u(), this);
        this.f16664b.s().g(this);
    }

    public static Intent c(Context context, m mVar, f fVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", fVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fVar.a());
        intent.putExtra("KEY_NOTIFICATION", fVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", mVar.b());
        intent.putExtra("KEY_GENERATION", mVar.a());
        return intent;
    }

    public static Intent f(Context context, m mVar, f fVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", mVar.b());
        intent.putExtra("KEY_GENERATION", mVar.a());
        intent.putExtra("KEY_NOTIFICATION_ID", fVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fVar.a());
        intent.putExtra("KEY_NOTIFICATION", fVar.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        k.e().f(f16662k, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f16664b.k(UUID.fromString(stringExtra));
    }

    private void i(Intent intent) {
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        m mVar = new m(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        k.e().a(f16662k, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.f16672j == null) {
            return;
        }
        this.f16668f.put(mVar, new f(intExtra, notification, intExtra2));
        if (this.f16667e == null) {
            this.f16667e = mVar;
            this.f16672j.c(intExtra, intExtra2, notification);
            return;
        }
        this.f16672j.a(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f16668f.entrySet().iterator();
        while (it.hasNext()) {
            iA |= ((f) ((Map.Entry) it.next()).getValue()).a();
        }
        f fVar = (f) this.f16668f.get(this.f16667e);
        if (fVar != null) {
            this.f16672j.c(fVar.c(), iA, fVar.b());
        }
    }

    private void j(Intent intent) {
        k.e().f(f16662k, "Started foreground service " + intent);
        this.f16665c.c(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // V1.c
    public void a(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            String str = uVar.f9708a;
            k.e().a(f16662k, "Constraints unmet for WorkSpec " + str);
            this.f16664b.D(x.a(uVar));
        }
    }

    @Override // androidx.work.impl.InterfaceC1273e
    public void d(m mVar, boolean z10) {
        Map.Entry entry;
        synchronized (this.f16666d) {
            try {
                u uVar = (u) this.f16669g.remove(mVar);
                if (uVar != null ? this.f16670h.remove(uVar) : false) {
                    this.f16671i.a(this.f16670h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f fVar = (f) this.f16668f.remove(mVar);
        if (mVar.equals(this.f16667e) && this.f16668f.size() > 0) {
            Iterator it = this.f16668f.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f16667e = (m) entry.getKey();
            if (this.f16672j != null) {
                f fVar2 = (f) entry.getValue();
                this.f16672j.c(fVar2.c(), fVar2.a(), fVar2.b());
                this.f16672j.d(fVar2.c());
            }
        }
        InterfaceC0293b interfaceC0293b = this.f16672j;
        if (fVar == null || interfaceC0293b == null) {
            return;
        }
        k.e().a(f16662k, "Removing Notification (id: " + fVar.c() + ", workSpecId: " + mVar + ", notificationType: " + fVar.a());
        interfaceC0293b.d(fVar.c());
    }

    @Override // V1.c
    public void e(List list) {
    }

    void k(Intent intent) {
        k.e().f(f16662k, "Stopping foreground service");
        InterfaceC0293b interfaceC0293b = this.f16672j;
        if (interfaceC0293b != null) {
            interfaceC0293b.stop();
        }
    }

    void l() {
        this.f16672j = null;
        synchronized (this.f16666d) {
            this.f16671i.reset();
        }
        this.f16664b.s().l(this);
    }

    void m(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent);
        }
    }

    void n(InterfaceC0293b interfaceC0293b) {
        if (this.f16672j != null) {
            k.e().c(f16662k, "A callback already exists.");
        } else {
            this.f16672j = interfaceC0293b;
        }
    }
}
