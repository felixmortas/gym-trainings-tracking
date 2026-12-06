package p306wb;

import Kb.b;
import java.util.AbstractCollection;
import java.util.Collection;

/* JADX INFO: renamed from: wb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2387d extends AbstractCollection implements Collection, b {
    protected AbstractC2387d() {
    }

    public abstract int b();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }
}
