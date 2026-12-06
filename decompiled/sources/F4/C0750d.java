package F4;

import android.content.ComponentName;
import android.net.Uri;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: F4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0750d extends p216q.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p216q.b f2465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p216q.e f2466c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2464a = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ReentrantLock f2467d = new ReentrantLock();

    /* JADX INFO: renamed from: F4.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d() {
            p216q.b bVar;
            C0750d.f2467d.lock();
            if (C0750d.f2466c == null && (bVar = C0750d.f2465b) != null) {
                C0750d.f2466c = bVar.c(null);
            }
            C0750d.f2467d.unlock();
        }

        public final p216q.e b() {
            C0750d.f2467d.lock();
            p216q.e eVar = C0750d.f2466c;
            C0750d.f2466c = null;
            C0750d.f2467d.unlock();
            return eVar;
        }

        public final void c(Uri url) {
            kotlin.jvm.internal.q.g(url, "url");
            d();
            C0750d.f2467d.lock();
            p216q.e eVar = C0750d.f2466c;
            if (eVar != null) {
                eVar.c(url, null, null);
            }
            C0750d.f2467d.unlock();
        }

        private a() {
        }
    }

    @Override // p216q.d
    public void a(ComponentName name, p216q.b newClient) {
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(newClient, "newClient");
        newClient.d(0L);
        f2465b = newClient;
        f2464a.d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        kotlin.jvm.internal.q.g(componentName, "componentName");
    }
}
