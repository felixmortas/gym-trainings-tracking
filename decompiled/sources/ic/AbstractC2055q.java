package ic;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: ic.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2055q extends AbstractC2054p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2055q(p069ec.b element) {
        super(element, null);
        kotlin.jvm.internal.q.g(element, "element");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Iterator d(Collection collection) {
        kotlin.jvm.internal.q.g(collection, "<this>");
        return collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int e(Collection collection) {
        kotlin.jvm.internal.q.g(collection, "<this>");
        return collection.size();
    }
}
