package p319xb;

import java.util.Map;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2389f;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends AbstractC2389f {
    public final boolean c(Map.Entry element) {
        q.g(element, "element");
        return e(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return c((Map.Entry) obj);
        }
        return false;
    }

    public abstract boolean e(Map.Entry entry);

    public abstract /* bridge */ boolean f(Map.Entry entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return f((Map.Entry) obj);
        }
        return false;
    }
}
