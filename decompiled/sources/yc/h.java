package yc;

import Rb.C0867d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public class h implements m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f38925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l.a f38926g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f38927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f38928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f38929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f38930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f38931e;

    public static final class a {

        /* JADX INFO: renamed from: yc.h$a$a, reason: collision with other inner class name */
        public static final class C0664a implements l.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f38932a;

            C0664a(String str) {
                this.f38932a = str;
            }

            @Override // yc.l.a
            public boolean b(SSLSocket sslSocket) {
                q.g(sslSocket, "sslSocket");
                String name = sslSocket.getClass().getName();
                q.f(name, "sslSocket.javaClass.name");
                return Rb.m.I(name, this.f38932a + com.amazon.a.a.o.c.a.b.f17916a, false, 2, null);
            }

            @Override // yc.l.a
            public m c(SSLSocket sslSocket) {
                q.g(sslSocket, "sslSocket");
                return h.f38925f.b(sslSocket.getClass());
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h b(Class cls) {
            Class superclass = cls;
            while (superclass != null && !q.b(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            q.d(superclass);
            return new h(superclass);
        }

        public final l.a c(String packageName) {
            q.g(packageName, "packageName");
            return new C0664a(packageName);
        }

        public final l.a d() {
            return h.f38926g;
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f38925f = aVar;
        f38926g = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public h(Class sslSocketClass) throws NoSuchMethodException {
        q.g(sslSocketClass, "sslSocketClass");
        this.f38927a = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        q.f(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f38928b = declaredMethod;
        this.f38929c = sslSocketClass.getMethod("setHostname", String.class);
        this.f38930d = sslSocketClass.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f38931e = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // yc.m
    public boolean a() {
        return xc.b.f38319f.b();
    }

    @Override // yc.m
    public boolean b(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        return this.f38927a.isInstance(sslSocket);
    }

    @Override // yc.m
    public String c(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        if (!b(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f38930d.invoke(sslSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, C0867d.f6524b);
            }
            return null;
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if ((cause instanceof NullPointerException) && q.b(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e11);
        }
    }

    @Override // yc.m
    public void d(SSLSocket sslSocket, String str, List protocols) {
        q.g(sslSocket, "sslSocket");
        q.g(protocols, "protocols");
        if (b(sslSocket)) {
            try {
                this.f38928b.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f38929c.invoke(sslSocket, str);
                }
                this.f38931e.invoke(sslSocket, xc.j.f38346a.c(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
