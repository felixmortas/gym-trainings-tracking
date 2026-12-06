package xc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f38332i = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f38333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f38334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Method f38335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f38336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f38337h;

    private static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f38338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f38339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f38340c;

        public a(List protocols) {
            q.g(protocols, "protocols");
            this.f38338a = protocols;
        }

        public final String a() {
            return this.f38340c;
        }

        public final boolean b() {
            return this.f38339b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] objArr) {
            q.g(proxy, "proxy");
            q.g(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (q.b(name, "supports") && q.b(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (q.b(name, "unsupported") && q.b(Void.TYPE, returnType)) {
                this.f38339b = true;
                return null;
            }
            if (q.b(name, "protocols") && objArr.length == 0) {
                return this.f38338a;
            }
            if ((q.b(name, "selectProtocol") || q.b(name, "select")) && q.b(String.class, returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    q.e(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i10 = 0;
                        while (true) {
                            Object obj2 = list.get(i10);
                            q.e(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (this.f38338a.contains(str)) {
                                this.f38340c = str;
                                return str;
                            }
                            if (i10 != size) {
                                i10++;
                            }
                        }
                    }
                    String str2 = (String) this.f38338a.get(0);
                    this.f38340c = str2;
                    return str2;
                }
            }
            if ((!q.b(name, "protocolSelected") && !q.b(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            q.e(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f38340c = (String) obj3;
            return null;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            String jvmVersion = System.getProperty("java.specification.version", "unknown");
            try {
                q.f(jvmVersion, "jvmVersion");
                if (Integer.parseInt(jvmVersion) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                Method getMethod = cls.getMethod(com.amazon.a.a.o.b.au, SSLSocket.class);
                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                q.f(putMethod, "putMethod");
                q.f(getMethod, "getMethod");
                q.f(removeMethod, "removeMethod");
                q.f(clientProviderClass, "clientProviderClass");
                q.f(serverProviderClass, "serverProviderClass");
                return new e(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }

        private b() {
        }
    }

    public e(Method putMethod, Method getMethod, Method removeMethod, Class clientProviderClass, Class serverProviderClass) {
        q.g(putMethod, "putMethod");
        q.g(getMethod, "getMethod");
        q.g(removeMethod, "removeMethod");
        q.g(clientProviderClass, "clientProviderClass");
        q.g(serverProviderClass, "serverProviderClass");
        this.f38333d = putMethod;
        this.f38334e = getMethod;
        this.f38335f = removeMethod;
        this.f38336g = clientProviderClass;
        this.f38337h = serverProviderClass;
    }

    @Override // xc.j
    public void b(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        try {
            this.f38335f.invoke(null, sslSocket);
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // xc.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        q.g(sslSocket, "sslSocket");
        q.g(protocols, "protocols");
        try {
            this.f38333d.invoke(null, sslSocket, Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{this.f38336g, this.f38337h}, new a(j.f38346a.b(protocols))));
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // xc.j
    public String h(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f38334e.invoke(null, sslSocket));
            q.e(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            a aVar = (a) invocationHandler;
            if (!aVar.b() && aVar.a() == null) {
                j.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (aVar.b()) {
                return null;
            }
            return aVar.a();
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to get ALPN selected protocol", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to get ALPN selected protocol", e11);
        }
    }
}
