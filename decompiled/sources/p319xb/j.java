package p319xb;

import Kb.b;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2389f;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends AbstractC2389f implements Set, Serializable, b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f38313b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f38314c = new j(d.f38284n.e());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f38315a;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(d backing) {
        q.g(backing, "backing");
        this.f38315a = backing;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f38315a.D()) {
            return new h(this, 1);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        return this.f38315a.i(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        q.g(elements, "elements");
        this.f38315a.l();
        return super.addAll(elements);
    }

    @Override // p306wb.AbstractC2389f
    public int b() {
        return this.f38315a.size();
    }

    public final Set c() {
        this.f38315a.k();
        return size() > 0 ? this : f38314c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f38315a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f38315a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f38315a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f38315a.E();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f38315a.N(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        q.g(elements, "elements");
        this.f38315a.l();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        q.g(elements, "elements");
        this.f38315a.l();
        return super.retainAll(elements);
    }

    public j() {
        this(new d());
    }

    public j(int i10) {
        this(new d(i10));
    }
}
