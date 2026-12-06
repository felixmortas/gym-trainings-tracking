package Cc;

/* JADX INFO: loaded from: classes3.dex */
public final class O implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0716g f1383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0714e f1384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private S f1385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f1388f;

    public O(InterfaceC0716g upstream) {
        kotlin.jvm.internal.q.g(upstream, "upstream");
        this.f1383a = upstream;
        C0714e c0714eG = upstream.g();
        this.f1384b = c0714eG;
        S s10 = c0714eG.f1441a;
        this.f1385c = s10;
        this.f1386d = s10 != null ? s10.f1399b : -1;
    }

    @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1387e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.f1399b) goto L15;
     */
    @Override // Cc.X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(Cc.C0714e r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.q.g(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L74
            boolean r3 = r8.f1387e
            if (r3 != 0) goto L6c
            Cc.S r3 = r8.f1385c
            if (r3 == 0) goto L2b
            Cc.e r4 = r8.f1384b
            Cc.S r4 = r4.f1441a
            if (r3 != r4) goto L23
            int r3 = r8.f1386d
            kotlin.jvm.internal.q.d(r4)
            int r4 = r4.f1399b
            if (r3 != r4) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            Cc.g r0 = r8.f1383a
            long r1 = r8.f1388f
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.T(r1)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            Cc.S r0 = r8.f1385c
            if (r0 != 0) goto L51
            Cc.e r0 = r8.f1384b
            Cc.S r0 = r0.f1441a
            if (r0 == 0) goto L51
            r8.f1385c = r0
            kotlin.jvm.internal.q.d(r0)
            int r0 = r0.f1399b
            r8.f1386d = r0
        L51:
            Cc.e r0 = r8.f1384b
            long r0 = r0.W0()
            long r2 = r8.f1388f
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            Cc.e r2 = r8.f1384b
            long r4 = r8.f1388f
            r3 = r9
            r2.o(r3, r4, r6)
            long r9 = r8.f1388f
            long r9 = r9 + r6
            r8.f1388f = r9
            return r6
        L6c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L74:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Cc.O.read(Cc.e, long):long");
    }

    @Override // Cc.X
    public Y timeout() {
        return this.f1383a.timeout();
    }
}
