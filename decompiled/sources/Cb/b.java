package Cb;

import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2386c;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
final class b extends AbstractC2386c implements EnumEntries, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Enum[] f1371b;

    public b(Enum[] entries) {
        q.g(entries, "entries");
        this.f1371b = entries;
    }

    private final Object writeReplace() {
        return new c(this.f1371b);
    }

    @Override // p306wb.AbstractC2384a
    public int b() {
        return this.f1371b.length;
    }

    public boolean c(Enum element) {
        q.g(element, "element");
        return ((Enum) AbstractC2392i.J(this.f1371b, element.ordinal())) == element;
    }

    @Override // p306wb.AbstractC2384a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return c((Enum) obj);
        }
        return false;
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Enum get(int i10) {
        AbstractC2386c.f37500a.b(i10, this.f1371b.length);
        return this.f1371b[i10];
    }

    public int f(Enum element) {
        q.g(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) AbstractC2392i.J(this.f1371b, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    public int g(Enum element) {
        q.g(element, "element");
        return indexOf(element);
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return f((Enum) obj);
        }
        return -1;
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return g((Enum) obj);
        }
        return -1;
    }
}
