package C9;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2388e;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC2388e implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f1357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f1358b;

    public d(List immutableList) {
        q.g(immutableList, "immutableList");
        this.f1357a = immutableList;
        this.f1358b = immutableList;
    }

    private final Object writeReplace() {
        return new ArrayList(this.f1358b);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        if (this.f1358b == this.f1357a) {
            this.f1358b = new ArrayList(this.f1357a);
        }
        List list = this.f1358b;
        q.e(list, "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>");
        ((ArrayList) list).add(i10, obj);
    }

    @Override // p306wb.AbstractC2388e
    public int b() {
        return this.f1358b.size();
    }

    @Override // p306wb.AbstractC2388e
    public Object c(int i10) {
        if (this.f1358b == this.f1357a) {
            this.f1358b = new ArrayList(this.f1357a);
        }
        List list = this.f1358b;
        q.e(list, "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>");
        return ((ArrayList) list).remove(i10);
    }

    public final List e() {
        return this.f1358b;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        return this.f1358b.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        if (this.f1358b == this.f1357a) {
            this.f1358b = new ArrayList(this.f1357a);
        }
        List list = this.f1358b;
        q.e(list, "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>");
        return ((ArrayList) list).set(i10, obj);
    }
}
