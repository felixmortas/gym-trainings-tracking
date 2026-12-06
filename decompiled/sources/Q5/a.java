package Q5;

import P5.C0840d;
import R5.InterfaceC0851d;
import R5.InterfaceC0856i;
import S5.AbstractC0891c;
import S5.AbstractC0905q;
import S5.C0893e;
import S5.InterfaceC0899k;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0132a f6153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f6154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6155c;

    /* JADX INFO: renamed from: Q5.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0132a extends e {
        public f c(Context context, Looper looper, C0893e c0893e, Object obj, Q5.f.b bVar, Q5.f.c cVar) {
            return d(context, looper, c0893e, obj, bVar, cVar);
        }

        public f d(Context context, Looper looper, C0893e c0893e, Object obj, InterfaceC0851d interfaceC0851d, InterfaceC0856i interfaceC0856i) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    public interface b {
    }

    public static class c {
    }

    public interface d {

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public static final C0133a f6156K = new C0133a(null);

        /* JADX INFO: renamed from: Q5.a$d$a, reason: collision with other inner class name */
        public static final class C0133a implements d {
            /* synthetic */ C0133a(m mVar) {
            }
        }
    }

    public static abstract class e {
        public List a(Object obj) {
            return Collections.EMPTY_LIST;
        }

        public int b() {
            return ViewDefaults.NUMBER_OF_LINES;
        }
    }

    public interface f extends b {
        boolean b();

        void c(String str);

        boolean d();

        void disconnect();

        String e();

        boolean g();

        void h(AbstractC0891c.InterfaceC0150c interfaceC0150c);

        boolean isConnected();

        boolean j();

        Set k();

        void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        int n();

        C0840d[] o();

        void p(InterfaceC0899k interfaceC0899k, Set set);

        String q();

        void r(AbstractC0891c.e eVar);

        Intent s();
    }

    public static final class g extends c {
    }

    public a(String str, AbstractC0132a abstractC0132a, g gVar) {
        AbstractC0905q.m(abstractC0132a, "Cannot construct an Api with a null ClientBuilder");
        AbstractC0905q.m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f6155c = str;
        this.f6153a = abstractC0132a;
        this.f6154b = gVar;
    }

    public final AbstractC0132a a() {
        return this.f6153a;
    }

    public final c b() {
        return this.f6154b;
    }

    public final e c() {
        return this.f6153a;
    }

    public final String d() {
        return this.f6155c;
    }
}
