package p215pb;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f34556a;

    a(List list) {
        this.f34556a = new HashSet(list);
    }

    public String toString() {
        return "AdviceAttributesProcessor{attributeKeys=" + this.f34556a + '}';
    }
}
