package C9;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2386c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC2386c implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f1355b;

    public a(List list) {
        q.g(list, "list");
        this.f1355b = new ArrayList(list);
    }

    private final Object writeReplace() {
        List listUnmodifiableList = Collections.unmodifiableList(this.f1355b);
        q.f(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }

    @Override // p306wb.AbstractC2384a
    public int b() {
        return this.f1355b.size();
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    public Object get(int i10) {
        return this.f1355b.get(i10);
    }

    @Override // p306wb.AbstractC2384a, java.util.Collection, java.util.List
    public Object[] toArray() {
        return this.f1355b.toArray(new Object[0]);
    }
}
