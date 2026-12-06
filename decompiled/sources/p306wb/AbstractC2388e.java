package p306wb;

import Kb.d;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: wb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2388e extends AbstractList implements List, d {
    protected AbstractC2388e() {
    }

    public abstract int b();

    public abstract Object c(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i10) {
        return c(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return b();
    }
}
