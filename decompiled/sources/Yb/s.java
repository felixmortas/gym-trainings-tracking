package Yb;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f9942e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9943f = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_next");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f9944g = AtomicLongFieldUpdater.newUpdater(s.class, "_state");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F f9945h = new F("REMOVE_FROZEN");
    private volatile Object _next;
    private volatile long _state;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReferenceArray f9949d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j10, int i10) {
            return d(j10, 1073741823L) | ((long) i10);
        }

        public final long c(long j10, int i10) {
            return d(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        public final long d(long j10, long j11) {
            return j10 & (~j11);
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9950a;

        public b(int i10) {
            this.f9950a = i10;
        }
    }

    public s(int i10, boolean z10) {
        this.f9946a = i10;
        this.f9947b = z10;
        int i11 = i10 - 1;
        this.f9948c = i11;
        this.f9949d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    private final s b(long j10) {
        s sVar = new s(this.f9946a * 2, this.f9947b);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f9948c;
            if ((i10 & i12) == (i11 & i12)) {
                f9944g.set(sVar, f9942e.d(j10, 1152921504606846976L));
                return sVar;
            }
            Object bVar = this.f9949d.get(i12 & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            sVar.f9949d.set(sVar.f9948c & i10, bVar);
            i10++;
        }
    }

    private final s c(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9943f;
        while (true) {
            s sVar = (s) atomicReferenceFieldUpdater.get(this);
            if (sVar != null) {
                return sVar;
            }
            androidx.concurrent.futures.b.a(f9943f, this, null, b(j10));
        }
    }

    private final s e(int i10, Object obj) {
        Object obj2 = this.f9949d.get(this.f9948c & i10);
        if (!(obj2 instanceof b) || ((b) obj2).f9950a != i10) {
            return null;
        }
        this.f9949d.set(i10 & this.f9948c, obj);
        return this;
    }

    private final long h() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9944g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = 1152921504606846976L | j10;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    private final s k(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9944g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) (1073741823 & j10);
            if ((1152921504606846976L & j10) != 0) {
                return i();
            }
        } while (!f9944g.compareAndSet(this, j10, f9942e.b(j10, i11)));
        this.f9949d.set(this.f9948c & i12, null);
        return null;
    }

    public final int a(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9944g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return f9942e.a(j10);
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f9948c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f9947b && this.f9949d.get(i11 & i12) != null) {
                int i13 = this.f9946a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            } else if (f9944g.compareAndSet(this, j10, f9942e.c(j10, (i11 + 1) & 1073741823))) {
                this.f9949d.set(i11 & i12, obj);
                s sVarE = this;
                while ((f9944g.get(sVarE) & 1152921504606846976L) != 0 && (sVarE = sVarE.i().e(i11, obj)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9944g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, 2305843009213693952L | j10));
        return true;
    }

    public final int f() {
        long j10 = f9944g.get(this);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10))) & 1073741823;
    }

    public final boolean g() {
        long j10 = f9944g.get(this);
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    public final s i() {
        return c(h());
    }

    public final Object j() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9944g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f9945h;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = this.f9948c;
            if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i10 & i11)) {
                return null;
            }
            Object obj = this.f9949d.get(i11 & i10);
            if (obj == null) {
                if (this.f9947b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i12 = (i10 + 1) & 1073741823;
                if (f9944g.compareAndSet(this, j10, f9942e.b(j10, i12))) {
                    this.f9949d.set(this.f9948c & i10, null);
                    return obj;
                }
                if (this.f9947b) {
                    s sVarK = this;
                    do {
                        sVarK = sVarK.k(i10, i12);
                    } while (sVarK != null);
                    return obj;
                }
            }
        }
    }
}
