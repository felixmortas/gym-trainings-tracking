package Mb;

import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends c {
    @Override // Mb.c
    public int b(int i10) {
        return d.e(h().nextInt(), i10);
    }

    @Override // Mb.c
    public double c() {
        return h().nextDouble();
    }

    @Override // Mb.c
    public int d() {
        return h().nextInt();
    }

    @Override // Mb.c
    public int e(int i10) {
        return h().nextInt(i10);
    }

    @Override // Mb.c
    public long f() {
        return h().nextLong();
    }

    public abstract Random h();
}
