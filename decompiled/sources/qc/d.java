package qc;

import Cc.AbstractC0723n;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import Cc.V;
import Cc.X;
import Rb.j;
import Rb.m;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.C2330h;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wc.a f34821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f34822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f34824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f34825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final File f34826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f34827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final File f34828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f34829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private InterfaceC0715f f34830j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LinkedHashMap f34831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f34832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f34833m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f34834n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f34835o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f34836p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f34837q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f34838r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f34839s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final rc.d f34840t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final e f34841u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f34816v = new a(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f34817w = "journal";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f34818x = "journal.tmp";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f34819y = "journal.bkp";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f34820z = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final String f34809A = "1";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final long f34810B = -1;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final j f34811C = new j("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String f34812D = "CLEAN";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final String f34813E = "DIRTY";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final String f34814F = "REMOVE";

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final String f34815G = "READ";

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f34842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f34843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f34844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f34845d;

        static final class a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f34846a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f34847b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, b bVar) {
                super(1);
                this.f34846a = dVar;
                this.f34847b = bVar;
            }

            public final void a(IOException it) {
                q.g(it, "it");
                d dVar = this.f34846a;
                b bVar = this.f34847b;
                synchronized (dVar) {
                    bVar.c();
                    H h10 = H.f36859a;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((IOException) obj);
                return H.f36859a;
            }
        }

        public b(d dVar, c entry) {
            q.g(entry, "entry");
            this.f34845d = dVar;
            this.f34842a = entry;
            this.f34843b = entry.g() ? null : new boolean[dVar.i0()];
        }

        public final void a() {
            d dVar = this.f34845d;
            synchronized (dVar) {
                try {
                    if (this.f34844c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (q.b(this.f34842a.b(), this)) {
                        dVar.V(this, false);
                    }
                    this.f34844c = true;
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            d dVar = this.f34845d;
            synchronized (dVar) {
                try {
                    if (this.f34844c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (q.b(this.f34842a.b(), this)) {
                        dVar.V(this, true);
                    }
                    this.f34844c = true;
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            if (q.b(this.f34842a.b(), this)) {
                if (this.f34845d.f34834n) {
                    this.f34845d.V(this, false);
                } else {
                    this.f34842a.q(true);
                }
            }
        }

        public final c d() {
            return this.f34842a;
        }

        public final boolean[] e() {
            return this.f34843b;
        }

        public final V f(int i10) {
            d dVar = this.f34845d;
            synchronized (dVar) {
                if (this.f34844c) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!q.b(this.f34842a.b(), this)) {
                    return Cc.H.b();
                }
                if (!this.f34842a.g()) {
                    boolean[] zArr = this.f34843b;
                    q.d(zArr);
                    zArr[i10] = true;
                }
                try {
                    return new qc.e(dVar.f0().f((File) this.f34842a.c().get(i10)), new a(dVar, this));
                } catch (FileNotFoundException unused) {
                    return Cc.H.b();
                }
            }
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f34848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f34849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f34850c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f34851d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f34852e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f34853f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b f34854g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f34855h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f34856i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ d f34857j;

        public static final class a extends AbstractC0723n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f34858a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f34859b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f34860c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(X x10, d dVar, c cVar) {
                super(x10);
                this.f34859b = dVar;
                this.f34860c = cVar;
            }

            @Override // Cc.AbstractC0723n, Cc.X, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.f34858a) {
                    return;
                }
                this.f34858a = true;
                d dVar = this.f34859b;
                c cVar = this.f34860c;
                synchronized (dVar) {
                    try {
                        cVar.n(cVar.f() - 1);
                        if (cVar.f() == 0 && cVar.i()) {
                            dVar.i1(cVar);
                        }
                        H h10 = H.f36859a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public c(d dVar, String key) {
            q.g(key, "key");
            this.f34857j = dVar;
            this.f34848a = key;
            this.f34849b = new long[dVar.i0()];
            this.f34850c = new ArrayList();
            this.f34851d = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append(com.amazon.a.a.o.c.a.b.f17916a);
            int length = sb2.length();
            int iI0 = dVar.i0();
            for (int i10 = 0; i10 < iI0; i10++) {
                sb2.append(i10);
                this.f34850c.add(new File(this.f34857j.d0(), sb2.toString()));
                sb2.append(".tmp");
                this.f34851d.add(new File(this.f34857j.d0(), sb2.toString()));
                sb2.setLength(length);
            }
        }

        private final Void j(List list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }

        private final X k(int i10) {
            X xE = this.f34857j.f0().e((File) this.f34850c.get(i10));
            if (this.f34857j.f34834n) {
                return xE;
            }
            this.f34855h++;
            return new a(xE, this.f34857j, this);
        }

        public final List a() {
            return this.f34850c;
        }

        public final b b() {
            return this.f34854g;
        }

        public final List c() {
            return this.f34851d;
        }

        public final String d() {
            return this.f34848a;
        }

        public final long[] e() {
            return this.f34849b;
        }

        public final int f() {
            return this.f34855h;
        }

        public final boolean g() {
            return this.f34852e;
        }

        public final long h() {
            return this.f34856i;
        }

        public final boolean i() {
            return this.f34853f;
        }

        public final void l(b bVar) {
            this.f34854g = bVar;
        }

        public final void m(List strings) throws IOException {
            q.g(strings, "strings");
            if (strings.size() != this.f34857j.i0()) {
                j(strings);
                throw new C2330h();
            }
            try {
                int size = strings.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f34849b[i10] = Long.parseLong((String) strings.get(i10));
                }
            } catch (NumberFormatException unused) {
                j(strings);
                throw new C2330h();
            }
        }

        public final void n(int i10) {
            this.f34855h = i10;
        }

        public final void o(boolean z10) {
            this.f34852e = z10;
        }

        public final void p(long j10) {
            this.f34856i = j10;
        }

        public final void q(boolean z10) {
            this.f34853f = z10;
        }

        public final C0616d r() {
            d dVar = this.f34857j;
            if (oc.e.f33509h && !Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + dVar);
            }
            if (!this.f34852e) {
                return null;
            }
            if (!this.f34857j.f34834n && (this.f34854g != null || this.f34853f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f34849b.clone();
            try {
                int iI0 = this.f34857j.i0();
                for (int i10 = 0; i10 < iI0; i10++) {
                    arrayList.add(k(i10));
                }
                return new C0616d(this.f34857j, this.f34848a, this.f34856i, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    oc.e.m((X) it.next());
                }
                try {
                    this.f34857j.i1(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void s(InterfaceC0715f writer) {
            q.g(writer, "writer");
            for (long j10 : this.f34849b) {
                writer.G0(32).m0(j10);
            }
        }
    }

    /* JADX INFO: renamed from: qc.d$d, reason: collision with other inner class name */
    public final class C0616d implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f34861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f34862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f34863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f34864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f34865e;

        public C0616d(d dVar, String key, long j10, List sources, long[] lengths) {
            q.g(key, "key");
            q.g(sources, "sources");
            q.g(lengths, "lengths");
            this.f34865e = dVar;
            this.f34861a = key;
            this.f34862b = j10;
            this.f34863c = sources;
            this.f34864d = lengths;
        }

        public final b a() {
            return this.f34865e.X(this.f34861a, this.f34862b);
        }

        public final X b(int i10) {
            return (X) this.f34863c.get(i10);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator it = this.f34863c.iterator();
            while (it.hasNext()) {
                oc.e.m((X) it.next());
            }
        }
    }

    public static final class e extends rc.a {
        e(String str) {
            super(str, false, 2, null);
        }

        @Override // rc.a
        public long f() {
            d dVar = d.this;
            synchronized (dVar) {
                if (!dVar.f34835o || dVar.b0()) {
                    return -1L;
                }
                try {
                    dVar.p1();
                } catch (IOException unused) {
                    dVar.f34837q = true;
                }
                try {
                    if (dVar.q0()) {
                        dVar.W0();
                        dVar.f34832l = 0;
                    }
                } catch (IOException unused2) {
                    dVar.f34838r = true;
                    dVar.f34830j = Cc.H.c(Cc.H.b());
                }
                return -1L;
            }
        }
    }

    static final class f extends r implements Function1 {
        f() {
            super(1);
        }

        public final void a(IOException it) {
            q.g(it, "it");
            d dVar = d.this;
            if (!oc.e.f33509h || Thread.holdsLock(dVar)) {
                d.this.f34833m = true;
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((IOException) obj);
            return H.f36859a;
        }
    }

    public d(wc.a fileSystem, File directory, int i10, int i11, long j10, rc.e taskRunner) {
        q.g(fileSystem, "fileSystem");
        q.g(directory, "directory");
        q.g(taskRunner, "taskRunner");
        this.f34821a = fileSystem;
        this.f34822b = directory;
        this.f34823c = i10;
        this.f34824d = i11;
        this.f34825e = j10;
        this.f34831k = new LinkedHashMap(0, 0.75f, true);
        this.f34840t = taskRunner.i();
        this.f34841u = new e(oc.e.f33510i + " Cache");
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f34826f = new File(directory, f34817w);
        this.f34827g = new File(directory, f34818x);
        this.f34828h = new File(directory, f34819y);
    }

    private final InterfaceC0715f B0() {
        return Cc.H.c(new qc.e(this.f34821a.c(this.f34826f), new f()));
    }

    private final synchronized void M() {
        if (this.f34836p) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private final void N0() {
        this.f34821a.h(this.f34827g);
        Iterator it = this.f34831k.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            q.f(next, "i.next()");
            c cVar = (c) next;
            int i10 = 0;
            if (cVar.b() == null) {
                int i11 = this.f34824d;
                while (i10 < i11) {
                    this.f34829i += cVar.e()[i10];
                    i10++;
                }
            } else {
                cVar.l(null);
                int i12 = this.f34824d;
                while (i10 < i12) {
                    this.f34821a.h((File) cVar.a().get(i10));
                    this.f34821a.h((File) cVar.c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private final void O0() throws IOException {
        InterfaceC0716g interfaceC0716gD = Cc.H.d(this.f34821a.e(this.f34826f));
        try {
            String strZ = interfaceC0716gD.Z();
            String strZ2 = interfaceC0716gD.Z();
            String strZ3 = interfaceC0716gD.Z();
            String strZ4 = interfaceC0716gD.Z();
            String strZ5 = interfaceC0716gD.Z();
            if (!q.b(f34820z, strZ) || !q.b(f34809A, strZ2) || !q.b(String.valueOf(this.f34823c), strZ3) || !q.b(String.valueOf(this.f34824d), strZ4) || strZ5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strZ + ", " + strZ2 + ", " + strZ4 + ", " + strZ5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    R0(interfaceC0716gD.Z());
                    i10++;
                } catch (EOFException unused) {
                    this.f34832l = i10 - this.f34831k.size();
                    if (interfaceC0716gD.F0()) {
                        this.f34830j = B0();
                    } else {
                        W0();
                    }
                    H h10 = H.f36859a;
                    Gb.c.a(interfaceC0716gD, null);
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(interfaceC0716gD, th);
                throw th2;
            }
        }
    }

    private final void R0(String str) throws IOException {
        String strSubstring;
        int iY = m.Y(str, ' ', 0, false, 6, null);
        if (iY == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iY + 1;
        int iY2 = m.Y(str, ' ', i10, false, 4, null);
        if (iY2 == -1) {
            strSubstring = str.substring(i10);
            q.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = f34814F;
            if (iY == str2.length() && m.I(str, str2, false, 2, null)) {
                this.f34831k.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iY2);
            q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        c cVar = (c) this.f34831k.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            this.f34831k.put(strSubstring, cVar);
        }
        if (iY2 != -1) {
            String str3 = f34812D;
            if (iY == str3.length() && m.I(str, str3, false, 2, null)) {
                String strSubstring2 = str.substring(iY2 + 1);
                q.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List listY0 = m.y0(strSubstring2, new char[]{' '}, false, 0, 6, null);
                cVar.o(true);
                cVar.l(null);
                cVar.m(listY0);
                return;
            }
        }
        if (iY2 == -1) {
            String str4 = f34813E;
            if (iY == str4.length() && m.I(str, str4, false, 2, null)) {
                cVar.l(new b(this, cVar));
                return;
            }
        }
        if (iY2 == -1) {
            String str5 = f34815G;
            if (iY == str5.length() && m.I(str, str5, false, 2, null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public static /* synthetic */ b Y(d dVar, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = f34810B;
        }
        return dVar.X(str, j10);
    }

    private final boolean o1() {
        for (c toEvict : this.f34831k.values()) {
            if (!toEvict.i()) {
                q.f(toEvict, "toEvict");
                i1(toEvict);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q0() {
        int i10 = this.f34832l;
        return i10 >= 2000 && i10 >= this.f34831k.size();
    }

    private final void q1(String str) {
        if (f34811C.d(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    public final synchronized void V(b editor, boolean z10) {
        q.g(editor, "editor");
        c cVarD = editor.d();
        if (!q.b(cVarD.b(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z10 && !cVarD.g()) {
            int i10 = this.f34824d;
            for (int i11 = 0; i11 < i10; i11++) {
                boolean[] zArrE = editor.e();
                q.d(zArrE);
                if (!zArrE[i11]) {
                    editor.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!this.f34821a.b((File) cVarD.c().get(i11))) {
                    editor.a();
                    return;
                }
            }
        }
        int i12 = this.f34824d;
        for (int i13 = 0; i13 < i12; i13++) {
            File file = (File) cVarD.c().get(i13);
            if (!z10 || cVarD.i()) {
                this.f34821a.h(file);
            } else if (this.f34821a.b(file)) {
                File file2 = (File) cVarD.a().get(i13);
                this.f34821a.g(file, file2);
                long j10 = cVarD.e()[i13];
                long jD = this.f34821a.d(file2);
                cVarD.e()[i13] = jD;
                this.f34829i = (this.f34829i - j10) + jD;
            }
        }
        cVarD.l(null);
        if (cVarD.i()) {
            i1(cVarD);
            return;
        }
        this.f34832l++;
        InterfaceC0715f interfaceC0715f = this.f34830j;
        q.d(interfaceC0715f);
        if (cVarD.g() || z10) {
            cVarD.o(true);
            interfaceC0715f.N(f34812D).G0(32);
            interfaceC0715f.N(cVarD.d());
            cVarD.s(interfaceC0715f);
            interfaceC0715f.G0(10);
            if (z10) {
                long j11 = this.f34839s;
                this.f34839s = 1 + j11;
                cVarD.p(j11);
            }
        } else {
            this.f34831k.remove(cVarD.d());
            interfaceC0715f.N(f34814F).G0(32);
            interfaceC0715f.N(cVarD.d());
            interfaceC0715f.G0(10);
        }
        interfaceC0715f.flush();
        if (this.f34829i > this.f34825e || q0()) {
            rc.d.j(this.f34840t, this.f34841u, 0L, 2, null);
        }
    }

    public final synchronized void W0() {
        try {
            InterfaceC0715f interfaceC0715f = this.f34830j;
            if (interfaceC0715f != null) {
                interfaceC0715f.close();
            }
            InterfaceC0715f interfaceC0715fC = Cc.H.c(this.f34821a.f(this.f34827g));
            try {
                interfaceC0715fC.N(f34820z).G0(10);
                interfaceC0715fC.N(f34809A).G0(10);
                interfaceC0715fC.m0(this.f34823c).G0(10);
                interfaceC0715fC.m0(this.f34824d).G0(10);
                interfaceC0715fC.G0(10);
                for (c cVar : this.f34831k.values()) {
                    if (cVar.b() != null) {
                        interfaceC0715fC.N(f34813E).G0(32);
                        interfaceC0715fC.N(cVar.d());
                        interfaceC0715fC.G0(10);
                    } else {
                        interfaceC0715fC.N(f34812D).G0(32);
                        interfaceC0715fC.N(cVar.d());
                        cVar.s(interfaceC0715fC);
                        interfaceC0715fC.G0(10);
                    }
                }
                H h10 = H.f36859a;
                Gb.c.a(interfaceC0715fC, null);
                if (this.f34821a.b(this.f34826f)) {
                    this.f34821a.g(this.f34826f, this.f34828h);
                }
                this.f34821a.g(this.f34827g, this.f34826f);
                this.f34821a.h(this.f34828h);
                this.f34830j = B0();
                this.f34833m = false;
                this.f34838r = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(interfaceC0715fC, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized b X(String key, long j10) {
        q.g(key, "key");
        j0();
        M();
        q1(key);
        c cVar = (c) this.f34831k.get(key);
        if (j10 != f34810B && (cVar == null || cVar.h() != j10)) {
            return null;
        }
        if ((cVar != null ? cVar.b() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.f() != 0) {
            return null;
        }
        if (!this.f34837q && !this.f34838r) {
            InterfaceC0715f interfaceC0715f = this.f34830j;
            q.d(interfaceC0715f);
            interfaceC0715f.N(f34813E).G0(32).N(key).G0(10);
            interfaceC0715f.flush();
            if (this.f34833m) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, key);
                this.f34831k.put(key, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.l(bVar);
            return bVar;
        }
        rc.d.j(this.f34840t, this.f34841u, 0L, 2, null);
        return null;
    }

    public final synchronized C0616d a0(String key) {
        q.g(key, "key");
        j0();
        M();
        q1(key);
        c cVar = (c) this.f34831k.get(key);
        if (cVar == null) {
            return null;
        }
        C0616d c0616dR = cVar.r();
        if (c0616dR == null) {
            return null;
        }
        this.f34832l++;
        InterfaceC0715f interfaceC0715f = this.f34830j;
        q.d(interfaceC0715f);
        interfaceC0715f.N(f34815G).G0(32).N(key).G0(10);
        if (q0()) {
            rc.d.j(this.f34840t, this.f34841u, 0L, 2, null);
        }
        return c0616dR;
    }

    public final boolean b0() {
        return this.f34836p;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b bVarB;
        try {
            if (this.f34835o && !this.f34836p) {
                Collection collectionValues = this.f34831k.values();
                q.f(collectionValues, "lruEntries.values");
                for (c cVar : (c[]) collectionValues.toArray(new c[0])) {
                    if (cVar.b() != null && (bVarB = cVar.b()) != null) {
                        bVarB.c();
                    }
                }
                p1();
                InterfaceC0715f interfaceC0715f = this.f34830j;
                q.d(interfaceC0715f);
                interfaceC0715f.close();
                this.f34830j = null;
                this.f34836p = true;
                return;
            }
            this.f34836p = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final File d0() {
        return this.f34822b;
    }

    public final wc.a f0() {
        return this.f34821a;
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f34835o) {
            M();
            p1();
            InterfaceC0715f interfaceC0715f = this.f34830j;
            q.d(interfaceC0715f);
            interfaceC0715f.flush();
        }
    }

    public final synchronized boolean g1(String key) {
        q.g(key, "key");
        j0();
        M();
        q1(key);
        c cVar = (c) this.f34831k.get(key);
        if (cVar == null) {
            return false;
        }
        boolean zI1 = i1(cVar);
        if (zI1 && this.f34829i <= this.f34825e) {
            this.f34837q = false;
        }
        return zI1;
    }

    public final int i0() {
        return this.f34824d;
    }

    public final boolean i1(c entry) {
        InterfaceC0715f interfaceC0715f;
        q.g(entry, "entry");
        if (!this.f34834n) {
            if (entry.f() > 0 && (interfaceC0715f = this.f34830j) != null) {
                interfaceC0715f.N(f34813E);
                interfaceC0715f.G0(32);
                interfaceC0715f.N(entry.d());
                interfaceC0715f.G0(10);
                interfaceC0715f.flush();
            }
            if (entry.f() > 0 || entry.b() != null) {
                entry.q(true);
                return true;
            }
        }
        b bVarB = entry.b();
        if (bVarB != null) {
            bVarB.c();
        }
        int i10 = this.f34824d;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f34821a.h((File) entry.a().get(i11));
            this.f34829i -= entry.e()[i11];
            entry.e()[i11] = 0;
        }
        this.f34832l++;
        InterfaceC0715f interfaceC0715f2 = this.f34830j;
        if (interfaceC0715f2 != null) {
            interfaceC0715f2.N(f34814F);
            interfaceC0715f2.G0(32);
            interfaceC0715f2.N(entry.d());
            interfaceC0715f2.G0(10);
        }
        this.f34831k.remove(entry.d());
        if (q0()) {
            rc.d.j(this.f34840t, this.f34841u, 0L, 2, null);
        }
        return true;
    }

    public final synchronized void j0() {
        try {
            if (oc.e.f33509h && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
            if (this.f34835o) {
                return;
            }
            if (this.f34821a.b(this.f34828h)) {
                if (this.f34821a.b(this.f34826f)) {
                    this.f34821a.h(this.f34828h);
                } else {
                    this.f34821a.g(this.f34828h, this.f34826f);
                }
            }
            this.f34834n = oc.e.F(this.f34821a, this.f34828h);
            if (this.f34821a.b(this.f34826f)) {
                try {
                    O0();
                    N0();
                    this.f34835o = true;
                    return;
                } catch (IOException e10) {
                    xc.j.f38346a.g().k("DiskLruCache " + this.f34822b + " is corrupt: " + e10.getMessage() + ", removing", 5, e10);
                    try {
                        p();
                        this.f34836p = false;
                        W0();
                        this.f34835o = true;
                    } catch (Throwable th) {
                        this.f34836p = false;
                        throw th;
                    }
                }
            }
            W0();
            this.f34835o = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void p() {
        close();
        this.f34821a.a(this.f34822b);
    }

    public final void p1() {
        while (this.f34829i > this.f34825e) {
            if (!o1()) {
                return;
            }
        }
        this.f34837q = false;
    }
}
