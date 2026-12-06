package Ca;

import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Ba.a.InterfaceC0016a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p279ua.a f1370a;

    private b(p279ua.a aVar) {
        this.f1370a = aVar;
    }

    public static b b(File file, c cVar) {
        return new b(new p279ua.a(new p279ua.c(p279ua.b.b(file, cVar, Ya.b.a())), p266ta.b.a(), p201oa.c.a()));
    }

    @Override // Ba.a
    public CompletableFuture O(Collection collection) {
        return this.f1370a.O(collection);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1370a.close();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f1370a.iterator();
    }
}
