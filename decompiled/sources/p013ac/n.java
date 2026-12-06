package p013ac;

import Vb.i;
import androidx.concurrent.futures.b;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.J;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f10465b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f10466c = AtomicIntegerFieldUpdater.newUpdater(n.class, "producerIndex");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f10467d = AtomicIntegerFieldUpdater.newUpdater(n.class, "consumerIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f10468e = AtomicIntegerFieldUpdater.newUpdater(n.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f10469a = new AtomicReferenceArray(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    private final h b(h hVar) {
        if (d() == 127) {
            return hVar;
        }
        if (hVar.f10453b.b() == 1) {
            f10468e.incrementAndGet(this);
        }
        int i10 = f10466c.get(this) & 127;
        while (this.f10469a.get(i10) != null) {
            Thread.yield();
        }
        this.f10469a.lazySet(i10, hVar);
        f10466c.incrementAndGet(this);
        return null;
    }

    private final void c(h hVar) {
        if (hVar == null || hVar.f10453b.b() != 1) {
            return;
        }
        f10468e.decrementAndGet(this);
    }

    private final int d() {
        return f10466c.get(this) - f10467d.get(this);
    }

    private final h i() {
        h hVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10467d;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 - f10466c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1) && (hVar = (h) this.f10469a.getAndSet(i11, null)) != null) {
                c(hVar);
                return hVar;
            }
        }
    }

    private final boolean j(d dVar) {
        h hVarI = i();
        if (hVarI == null) {
            return false;
        }
        dVar.a(hVarI);
        return true;
    }

    private final h k(boolean z10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h hVar;
        do {
            atomicReferenceFieldUpdater = f10465b;
            hVar = (h) atomicReferenceFieldUpdater.get(this);
            if (hVar != null) {
                if ((hVar.f10453b.b() == 1) == z10) {
                }
            }
            int i10 = f10467d.get(this);
            int i11 = f10466c.get(this);
            while (i10 != i11) {
                if (z10 && f10468e.get(this) == 0) {
                    return null;
                }
                i11--;
                h hVarM = m(i11, z10);
                if (hVarM != null) {
                    return hVarM;
                }
            }
            return null;
        } while (!b.a(atomicReferenceFieldUpdater, this, hVar, null));
        return hVar;
    }

    private final h l(int i10) {
        int i11 = f10467d.get(this);
        int i12 = f10466c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f10468e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            h hVarM = m(i11, z10);
            if (hVarM != null) {
                return hVarM;
            }
            i11 = i13;
        }
        return null;
    }

    private final h m(int i10, boolean z10) {
        int i11 = i10 & 127;
        h hVar = (h) this.f10469a.get(i11);
        if (hVar != null) {
            if ((hVar.f10453b.b() == 1) == z10 && i.a(this.f10469a, i11, hVar, null)) {
                if (z10) {
                    f10468e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }

    private final long o(int i10, J j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h hVar;
        do {
            atomicReferenceFieldUpdater = f10465b;
            hVar = (h) atomicReferenceFieldUpdater.get(this);
            if (hVar == null) {
                return -2L;
            }
            if (((hVar.f10453b.b() != 1 ? 2 : 1) & i10) == 0) {
                return -2L;
            }
            long jA = l.f10461f.a() - hVar.f10452a;
            long j11 = l.f10457b;
            if (jA < j11) {
                return j11 - jA;
            }
        } while (!b.a(atomicReferenceFieldUpdater, this, hVar, null));
        j10.f30994a = hVar;
        return -1L;
    }

    public final h a(h hVar, boolean z10) {
        if (z10) {
            return b(hVar);
        }
        h hVar2 = (h) f10465b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return b(hVar2);
    }

    public final int e() {
        return f10465b.get(this) != null ? d() + 1 : d();
    }

    public final void f(d dVar) {
        h hVar = (h) f10465b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (j(dVar)) {
        }
    }

    public final h g() {
        h hVar = (h) f10465b.getAndSet(this, null);
        return hVar == null ? i() : hVar;
    }

    public final h h() {
        return k(true);
    }

    public final long n(int i10, J j10) {
        h hVarI = i10 == 3 ? i() : l(i10);
        if (hVarI == null) {
            return o(i10, j10);
        }
        j10.f30994a = hVarI;
        return -1L;
    }
}
