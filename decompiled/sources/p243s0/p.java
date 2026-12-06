package p243s0;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TreeSet f35532b = new TreeSet(new Comparator() { // from class: s0.o
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return p.h((i) obj, (i) obj2);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f35533c;

    public p(long j10) {
        this.f35531a = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(i iVar, i iVar2) {
        long j10 = iVar.f35500f;
        long j11 = iVar2.f35500f;
        if (j10 - j11 == 0) {
            return iVar.compareTo(iVar2);
        }
        return j10 < j11 ? -1 : 1;
    }

    private void i(a aVar, long j10) {
        while (this.f35533c + j10 > this.f35531a && !this.f35532b.isEmpty()) {
            aVar.f((i) this.f35532b.first());
        }
    }

    @Override // s0.a.b
    public void a(a aVar, i iVar) {
        this.f35532b.remove(iVar);
        this.f35533c -= iVar.f35497c;
    }

    @Override // p243s0.d
    public boolean b() {
        return true;
    }

    @Override // p243s0.d
    public void c(a aVar, String str, long j10, long j11) {
        if (j11 != -1) {
            i(aVar, j11);
        }
    }

    @Override // s0.a.b
    public void d(a aVar, i iVar) {
        this.f35532b.add(iVar);
        this.f35533c += iVar.f35497c;
        i(aVar, 0L);
    }

    @Override // s0.a.b
    public void f(a aVar, i iVar, i iVar2) {
        a(aVar, iVar);
        d(aVar, iVar2);
    }

    @Override // p243s0.d
    public void e() {
    }
}
