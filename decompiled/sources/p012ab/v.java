package p012ab;

import Ya.b;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f10399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicLong f10401d;

    public v(double d10, double d11, b bVar) {
        this.f10398a = bVar;
        double d12 = d10 / 1.0E9d;
        this.f10399b = d12;
        long j10 = (long) (d11 / d12);
        this.f10400c = j10;
        this.f10401d = new AtomicLong(bVar.b() - j10);
    }

    public boolean a(double d10) {
        long j10;
        long jB;
        long j11;
        long j12 = (long) (d10 / this.f10399b);
        do {
            j10 = this.f10401d.get();
            jB = this.f10398a.b();
            long j13 = jB - j10;
            long j14 = this.f10400c;
            if (j13 > j14) {
                j13 = j14;
            }
            j11 = j13 - j12;
            if (j11 < 0) {
                return false;
            }
        } while (!this.f10401d.compareAndSet(j10, jB - j11));
        return true;
    }
}
