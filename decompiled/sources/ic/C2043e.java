package ic;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ic.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2043e extends AbstractC2055q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p097gc.e f29714b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2043e(p069ec.b element) {
        super(element);
        kotlin.jvm.internal.q.g(element, "element");
        this.f29714b = new C2041d(element.getDescriptor());
    }

    @Override // ic.AbstractC2054p, p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return this.f29714b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public ArrayList a() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public int b(ArrayList arrayList) {
        kotlin.jvm.internal.q.g(arrayList, "<this>");
        return arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void c(ArrayList arrayList, int i10) {
        kotlin.jvm.internal.q.g(arrayList, "<this>");
        arrayList.ensureCapacity(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2054p
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void n(ArrayList arrayList, int i10, Object obj) {
        kotlin.jvm.internal.q.g(arrayList, "<this>");
        arrayList.add(i10, obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ArrayList k(List list) {
        kotlin.jvm.internal.q.g(list, "<this>");
        ArrayList arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList(list) : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public List l(ArrayList arrayList) {
        kotlin.jvm.internal.q.g(arrayList, "<this>");
        return arrayList;
    }
}
