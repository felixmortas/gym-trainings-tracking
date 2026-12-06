package Nb;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends Mb.a {
    @Override // Mb.c
    public long g(long j10, long j11) {
        return ThreadLocalRandom.current().nextLong(j10, j11);
    }

    @Override // Mb.a
    public Random h() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        q.f(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
