package p051d8;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.q;
import p216q.c;
import p216q.d;
import p216q.e;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f27505a = new b();

    private static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f27506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f27507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f27508c;

        public a(String url, boolean z10, Context context) {
            q.g(url, "url");
            q.g(context, "context");
            this.f27506a = url;
            this.f27507b = z10;
            this.f27508c = context;
        }

        @Override // p216q.d
        public void a(ComponentName componentName, p216q.b customTabsClient) {
            q.g(componentName, "componentName");
            q.g(customTabsClient, "customTabsClient");
            customTabsClient.d(0L);
            e eVarC = customTabsClient.c(null);
            if (eVarC == null) {
                return;
            }
            Uri uri = Uri.parse(this.f27506a);
            eVarC.c(uri, null, null);
            if (this.f27507b) {
                c cVarA = new c.a(eVarC).a();
                q.f(cVarA, "build(...)");
                cVarA.f34591a.setData(uri);
                cVarA.f34591a.addFlags(268435456);
                this.f27508c.startActivity(cVarA.f34591a, cVarA.f34592b);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            q.g(name, "name");
        }
    }

    private b() {
    }

    private final boolean a() {
        return true;
    }

    public final boolean b(String url, boolean z10, Context context) {
        q.g(url, "url");
        q.g(context, "context");
        if (a()) {
            return p216q.b.a(context, "com.android.chrome", new a(url, z10, context));
        }
        return false;
    }
}
