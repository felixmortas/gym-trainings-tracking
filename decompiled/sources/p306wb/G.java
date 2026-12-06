package p306wb;

import Kb.a;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class G implements Iterable, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function0 f37488a;

    public G(Function0 iteratorFactory) {
        q.g(iteratorFactory, "iteratorFactory");
        this.f37488a = iteratorFactory;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new H((Iterator) this.f37488a.invoke());
    }
}
