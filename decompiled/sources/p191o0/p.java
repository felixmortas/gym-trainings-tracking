package p191o0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p152l0.C2211s;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2243d f33171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2252m f33172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f33173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet f33174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque f33175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f33176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f33177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f33178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33179i;

    public interface a {
        void invoke(Object obj);
    }

    public interface b {
        void a(Object obj, C2211s c2211s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f33180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C2211s.b f33181b = new C2211s.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f33182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f33183d;

        public c(Object obj) {
            this.f33180a = obj;
        }

        public void a(int i10, a aVar) {
            if (this.f33183d) {
                return;
            }
            if (i10 != -1) {
                this.f33181b.a(i10);
            }
            this.f33182c = true;
            aVar.invoke(this.f33180a);
        }

        public void b(b bVar) {
            if (this.f33183d || !this.f33182c) {
                return;
            }
            C2211s c2211sE = this.f33181b.e();
            this.f33181b = new C2211s.b();
            this.f33182c = false;
            bVar.a(this.f33180a, c2211sE);
        }

        public void c(b bVar) {
            this.f33183d = true;
            if (this.f33182c) {
                this.f33182c = false;
                bVar.a(this.f33180a, this.f33181b.e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f33180a.equals(((c) obj).f33180a);
        }

        public int hashCode() {
            return this.f33180a.hashCode();
        }
    }

    public p(Looper looper, InterfaceC2243d interfaceC2243d, b bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC2243d, bVar, true);
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i10, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        Iterator it = this.f33174d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b(this.f33173c);
            if (this.f33172b.b(1)) {
                break;
            }
        }
        return true;
    }

    private void l() {
        if (this.f33179i) {
            AbstractC2240a.g(Thread.currentThread() == this.f33172b.f().getThread());
        }
    }

    public void c(Object obj) {
        AbstractC2240a.e(obj);
        synchronized (this.f33177g) {
            try {
                if (this.f33178h) {
                    return;
                }
                this.f33174d.add(new c(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public p d(Looper looper, InterfaceC2243d interfaceC2243d, b bVar) {
        return new p(this.f33174d, looper, interfaceC2243d, bVar, this.f33179i);
    }

    public p e(Looper looper, b bVar) {
        return d(looper, this.f33171a, bVar);
    }

    public void f() {
        l();
        if (this.f33176f.isEmpty()) {
            return;
        }
        if (!this.f33172b.b(1)) {
            InterfaceC2252m interfaceC2252m = this.f33172b;
            interfaceC2252m.h(interfaceC2252m.a(1));
        }
        boolean zIsEmpty = this.f33175e.isEmpty();
        this.f33175e.addAll(this.f33176f);
        this.f33176f.clear();
        if (zIsEmpty) {
            while (!this.f33175e.isEmpty()) {
                ((Runnable) this.f33175e.peekFirst()).run();
                this.f33175e.removeFirst();
            }
        }
    }

    public void h(final int i10, final a aVar) {
        l();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f33174d);
        this.f33176f.add(new Runnable() { // from class: o0.o
            @Override // java.lang.Runnable
            public final void run() {
                p.a(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    public void i() {
        l();
        synchronized (this.f33177g) {
            this.f33178h = true;
        }
        Iterator it = this.f33174d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).c(this.f33173c);
        }
        this.f33174d.clear();
    }

    public void j(Object obj) {
        l();
        for (c cVar : this.f33174d) {
            if (cVar.f33180a.equals(obj)) {
                cVar.c(this.f33173c);
                this.f33174d.remove(cVar);
            }
        }
    }

    public void k(int i10, a aVar) {
        h(i10, aVar);
        f();
    }

    private p(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, InterfaceC2243d interfaceC2243d, b bVar, boolean z10) {
        this.f33171a = interfaceC2243d;
        this.f33174d = copyOnWriteArraySet;
        this.f33173c = bVar;
        this.f33177g = new Object();
        this.f33175e = new ArrayDeque();
        this.f33176f = new ArrayDeque();
        this.f33172b = interfaceC2243d.e(looper, new Handler.Callback() { // from class: o0.n
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f33167a.g(message);
            }
        });
        this.f33179i = z10;
    }
}
