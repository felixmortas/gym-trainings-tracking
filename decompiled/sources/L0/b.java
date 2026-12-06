package L0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f4342d;

    public b(long j10, long j11) {
        this.f4340b = j10;
        this.f4341c = j11;
        f();
    }

    protected final void c() {
        long j10 = this.f4342d;
        if (j10 < this.f4340b || j10 > this.f4341c) {
            throw new NoSuchElementException();
        }
    }

    protected final long d() {
        return this.f4342d;
    }

    public boolean e() {
        return this.f4342d > this.f4341c;
    }

    public void f() {
        this.f4342d = this.f4340b - 1;
    }

    @Override // L0.n
    public boolean next() {
        this.f4342d++;
        return !e();
    }
}
