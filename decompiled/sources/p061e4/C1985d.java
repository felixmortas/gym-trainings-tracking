package p061e4;

import java.util.LinkedHashSet;

/* JADX INFO: renamed from: e4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1985d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f27598b;

    public C1985d(int i10) {
        this.f27597a = i10;
        this.f27598b = new LinkedHashSet(i10);
    }

    public final synchronized boolean a(Object obj) {
        try {
            if (this.f27598b.size() == this.f27597a) {
                LinkedHashSet linkedHashSet = this.f27598b;
                linkedHashSet.remove(linkedHashSet.iterator().next());
            }
            this.f27598b.remove(obj);
        } catch (Throwable th) {
            throw th;
        }
        return this.f27598b.add(obj);
    }

    public final synchronized boolean b(Object obj) {
        return this.f27598b.contains(obj);
    }
}
