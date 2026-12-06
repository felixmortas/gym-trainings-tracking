package p096gb;

import p163lb.e;

/* JADX INFO: renamed from: gb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC2018a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f28747a;

    AbstractC2018a(e eVar) {
        this.f28747a = eVar;
    }

    final e c() {
        return this.f28747a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC2018a) {
            return this.f28747a.equals(((AbstractC2018a) obj).f28747a);
        }
        return false;
    }

    public int hashCode() {
        return this.f28747a.hashCode();
    }

    public String toString() {
        return getClass().getSimpleName() + "{descriptor=" + c() + '}';
    }
}
