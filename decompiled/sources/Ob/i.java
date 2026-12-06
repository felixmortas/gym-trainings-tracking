package Ob;

import java.util.NoSuchElementException;
import p306wb.J;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f5607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f5610d;

    public i(long j10, long j11, long j12) {
        this.f5607a = j12;
        this.f5608b = j11;
        boolean z10 = false;
        if (j12 <= 0 ? j10 >= j11 : j10 <= j11) {
            z10 = true;
        }
        this.f5609c = z10;
        this.f5610d = z10 ? j10 : j11;
    }

    @Override // p306wb.J
    public long b() {
        long j10 = this.f5610d;
        if (j10 != this.f5608b) {
            this.f5610d = this.f5607a + j10;
            return j10;
        }
        if (!this.f5609c) {
            throw new NoSuchElementException();
        }
        this.f5609c = false;
        return j10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f5609c;
    }
}
