package p136ja;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends p136ja.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f30549d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicLong f30550e = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f30551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f30552c;

    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0566b initialValue() {
            return new C0566b();
        }
    }

    /* JADX INFO: renamed from: ja.b$b, reason: collision with other inner class name */
    static final class C0566b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f30553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f30554b;

        C0566b() {
        }

        void a() {
            this.f30553a = null;
            this.f30554b = 0;
        }

        C0566b b(Object obj) {
            this.f30553a = obj;
            this.f30554b = System.identityHashCode(obj);
            return this;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C0566b) {
                return ((C0566b) obj).f30553a == this.f30553a;
            }
            return ((ja.a.d) obj).get() == this.f30553a;
        }

        public int hashCode() {
            return this.f30554b;
        }
    }

    public static class c extends b {
        public c() {
            super(false);
        }

        @Override // p136ja.b, p136ja.a
        public /* bridge */ /* synthetic */ void c() {
            super.c();
        }

        @Override // p136ja.b, p136ja.a
        public Object e(Object obj) {
            c();
            return super.e(obj);
        }

        @Override // p136ja.b, p136ja.a
        protected /* bridge */ /* synthetic */ Object f(Object obj) {
            return super.f(obj);
        }

        @Override // p136ja.b, p136ja.a
        public Object g(Object obj, Object obj2) {
            c();
            return super.g(obj, obj2);
        }

        @Override // p136ja.b, p136ja.a
        protected /* bridge */ /* synthetic */ void i(Object obj) {
            super.i((C0566b) obj);
        }

        @Override // p136ja.b, p136ja.a, java.lang.Iterable
        public Iterator iterator() {
            c();
            return super.iterator();
        }

        @Override // p136ja.b, p136ja.a, java.lang.Runnable
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }

        @Override // p136ja.b, p136ja.a
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    public b(boolean z10) {
        this(z10, m(C0566b.class.getClassLoader()));
    }

    private static boolean m(ClassLoader classLoader) {
        if (classLoader == null) {
            return true;
        }
        try {
            return classLoader == ClassLoader.getSystemClassLoader() || classLoader == ClassLoader.getSystemClassLoader().getParent();
        } catch (Throwable unused) {
        }
    }

    @Override // p136ja.a
    public /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // p136ja.a
    public /* bridge */ /* synthetic */ Object e(Object obj) {
        return super.e(obj);
    }

    @Override // p136ja.a
    public /* bridge */ /* synthetic */ Object g(Object obj, Object obj2) {
        return super.g(obj, obj2);
    }

    @Override // p136ja.a
    public /* bridge */ /* synthetic */ Object h(Object obj) {
        return super.h(obj);
    }

    @Override // p136ja.a, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return super.iterator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p136ja.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C0566b f(Object obj) {
        return (this.f30552c ? (C0566b) f30549d.get() : new C0566b()).b(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p136ja.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void i(C0566b c0566b) {
        c0566b.a();
    }

    @Override // p136ja.a, java.lang.Runnable
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }

    @Override // p136ja.a
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public b(boolean z10, boolean z11) {
        this(z10, z11, new ConcurrentHashMap());
    }

    public b(boolean z10, boolean z11, ConcurrentMap concurrentMap) {
        super(concurrentMap);
        this.f30552c = z11;
        if (z10) {
            Thread thread = new Thread(this);
            this.f30551b = thread;
            thread.setName("weak-ref-cleaner-" + f30550e.getAndIncrement());
            thread.setPriority(1);
            thread.setDaemon(true);
            thread.start();
            return;
        }
        this.f30551b = null;
    }
}
