package Pa;

import java.util.Collection;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deque f5873a = new ConcurrentLinkedDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Za.d f5874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BiFunction f5875c;

    public e(Za.d dVar, BiFunction biFunction) {
        this.f5874b = dVar;
        this.f5875c = biFunction;
    }

    public static /* synthetic */ void a(e eVar, j jVar) {
        eVar.getClass();
        jVar.h();
        eVar.f5873a.add(jVar);
    }

    public Ya.e b(Collection collection) {
        if (this.f5874b != Za.d.REUSABLE_DATA) {
            return (Ya.e) this.f5875c.apply(g.e(collection), Integer.valueOf(collection.size()));
        }
        final j jVar = (j) this.f5873a.poll();
        if (jVar == null) {
            jVar = new j();
        }
        jVar.g(collection);
        return ((Ya.e) this.f5875c.apply(jVar, Integer.valueOf(collection.size()))).n(new Runnable() { // from class: Pa.d
            @Override // java.lang.Runnable
            public final void run() {
                e.a(this.f5871a, jVar);
            }
        });
    }

    public Za.d c() {
        return this.f5874b;
    }
}
