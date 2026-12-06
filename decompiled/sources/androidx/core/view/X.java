package androidx.core.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class X implements Iterator, Kb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f12942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f12943b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f12944c;

    public X(Iterator it, Function1 function1) {
        this.f12942a = function1;
        this.f12944c = it;
    }

    private final void b(Object obj) {
        Iterator it = (Iterator) this.f12942a.invoke(obj);
        if (it != null && it.hasNext()) {
            this.f12943b.add(this.f12944c);
            this.f12944c = it;
        } else {
            while (!this.f12944c.hasNext() && !this.f12943b.isEmpty()) {
                this.f12944c = (Iterator) AbstractC2399p.m0(this.f12943b);
                AbstractC2399p.G(this.f12943b);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f12944c.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object next = this.f12944c.next();
        b(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
