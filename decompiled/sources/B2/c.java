package B2;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f680a = S2.l.g(20);

    c() {
    }

    abstract l a();

    l b() {
        l lVar = (l) this.f680a.poll();
        return lVar == null ? a() : lVar;
    }

    public void c(l lVar) {
        if (this.f680a.size() < 20) {
            this.f680a.offer(lVar);
        }
    }
}
