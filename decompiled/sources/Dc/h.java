package Dc;

import Cc.AbstractC0719j;
import Cc.AbstractC0721l;
import Cc.C0720k;
import Cc.H;
import Cc.N;
import Cc.X;
import Rb.m;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends AbstractC0721l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f1639h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final N f1640i = N.a.e(N.f1380b, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ClassLoader f1641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC0721l f1642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Lazy f1643g;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(N n10) {
            return !m.v(n10.g(), ".class", true);
        }

        private a() {
        }
    }

    static final class b extends r implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List invoke() {
            h hVar = h.this;
            return hVar.r(hVar.f1641e);
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f1645a = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(i entry) {
            q.g(entry, "entry");
            return Boolean.valueOf(h.f1639h.b(entry.b()));
        }
    }

    public /* synthetic */ h(ClassLoader classLoader, boolean z10, AbstractC0721l abstractC0721l, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z10, (i10 & 4) != 0 ? AbstractC0721l.f1479b : abstractC0721l);
    }

    private final N p(N n10) {
        return f1640i.m(n10, true);
    }

    private final List q() {
        return (List) this.f1643g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List r(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        q.f(resources, "getResources(...)");
        ArrayList<URL> list = Collections.list(resources);
        q.f(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            q.d(url);
            p293vb.q qVarS = s(url);
            if (qVarS != null) {
                arrayList.add(qVarS);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        q.f(resources2, "getResources(...)");
        ArrayList<URL> list2 = Collections.list(resources2);
        q.f(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            q.d(url2);
            p293vb.q qVarT = t(url2);
            if (qVarT != null) {
                arrayList2.add(qVarT);
            }
        }
        return AbstractC2399p.q0(arrayList, arrayList2);
    }

    private final p293vb.q s(URL url) {
        if (q.b(url.getProtocol(), "file")) {
            return w.a(this.f1642f, N.a.d(N.f1380b, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    private final p293vb.q t(URL url) {
        int iF0;
        String string = url.toString();
        q.f(string, "toString(...)");
        if (!m.I(string, "jar:file:", false, 2, null) || (iF0 = m.f0(string, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        N.a aVar = N.f1380b;
        String strSubstring = string.substring(4, iF0);
        q.f(strSubstring, "substring(...)");
        return w.a(j.f(N.a.d(aVar, new File(URI.create(strSubstring)), false, 1, null), this.f1642f, c.f1645a), f1640i);
    }

    private final String u(N n10) {
        return p(n10).l(f1640i).toString();
    }

    @Override // Cc.AbstractC0721l
    public void a(N source, N target) throws IOException {
        q.g(source, "source");
        q.g(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // Cc.AbstractC0721l
    public void d(N dir, boolean z10) throws IOException {
        q.g(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // Cc.AbstractC0721l
    public void f(N path, boolean z10) throws IOException {
        q.g(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // Cc.AbstractC0721l
    public C0720k h(N path) {
        q.g(path, "path");
        if (!f1639h.b(path)) {
            return null;
        }
        String strU = u(path);
        for (p293vb.q qVar : q()) {
            C0720k c0720kH = ((AbstractC0721l) qVar.a()).h(((N) qVar.b()).n(strU));
            if (c0720kH != null) {
                return c0720kH;
            }
        }
        return null;
    }

    @Override // Cc.AbstractC0721l
    public AbstractC0719j i(N file) throws FileNotFoundException {
        q.g(file, "file");
        if (!f1639h.b(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strU = u(file);
        for (p293vb.q qVar : q()) {
            try {
                return ((AbstractC0721l) qVar.a()).i(((N) qVar.b()).n(strU));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // Cc.AbstractC0721l
    public AbstractC0719j k(N file, boolean z10, boolean z11) throws IOException {
        q.g(file, "file");
        throw new IOException("resources are not writable");
    }

    @Override // Cc.AbstractC0721l
    public X l(N file) throws IOException {
        q.g(file, "file");
        if (!f1639h.b(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        N n10 = f1640i;
        URL resource = this.f1641e.getResource(N.p(n10, file, false, 2, null).l(n10).toString());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + file);
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        q.f(inputStream, "getInputStream(...)");
        return H.l(inputStream);
    }

    public h(ClassLoader classLoader, boolean z10, AbstractC0721l systemFileSystem) {
        q.g(classLoader, "classLoader");
        q.g(systemFileSystem, "systemFileSystem");
        this.f1641e = classLoader;
        this.f1642f = systemFileSystem;
        this.f1643g = p293vb.k.a(new b());
        if (z10) {
            q().size();
        }
    }
}
