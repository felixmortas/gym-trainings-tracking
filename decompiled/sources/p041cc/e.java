package p041cc;

import Yb.F;
import Yb.I;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f17215a = I.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final F f17216b = new F("PERMIT");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final F f17217c = new F("TAKEN");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final F f17218d = new F("BROKEN");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final F f17219e = new F("CANCELLED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f17220f = I.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final f h(long j10, f fVar) {
        return new f(j10, fVar, 0);
    }
}
