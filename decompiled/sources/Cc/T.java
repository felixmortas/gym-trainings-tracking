package Cc;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f1405a = new T();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f1406b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final S f1407c = new S(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f1408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f1409e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f1408d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f1409e = atomicReferenceArr;
    }

    private T() {
    }

    private final AtomicReference a() {
        return f1409e[(int) (Thread.currentThread().getId() & (((long) f1408d) - 1))];
    }

    public static final void b(S segment) {
        kotlin.jvm.internal.q.g(segment, "segment");
        if (segment.f1403f != null || segment.f1404g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f1401d) {
            return;
        }
        AtomicReference atomicReferenceA = f1405a.a();
        S s10 = f1407c;
        S s11 = (S) atomicReferenceA.getAndSet(s10);
        if (s11 == s10) {
            return;
        }
        int i10 = s11 != null ? s11.f1400c : 0;
        if (i10 >= f1406b) {
            atomicReferenceA.set(s11);
            return;
        }
        segment.f1403f = s11;
        segment.f1399b = 0;
        segment.f1400c = i10 + 8192;
        atomicReferenceA.set(segment);
    }

    public static final S c() {
        AtomicReference atomicReferenceA = f1405a.a();
        S s10 = f1407c;
        S s11 = (S) atomicReferenceA.getAndSet(s10);
        if (s11 == s10) {
            return new S();
        }
        if (s11 == null) {
            atomicReferenceA.set(null);
            return new S();
        }
        atomicReferenceA.set(s11.f1403f);
        s11.f1403f = null;
        s11.f1400c = 0;
        return s11;
    }
}
