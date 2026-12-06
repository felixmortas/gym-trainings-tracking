package p306wb;

import Kb.b;
import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: renamed from: wb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2389f extends AbstractSet implements Set, b {
    protected AbstractC2389f() {
    }

    public abstract int b();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return b();
    }
}
