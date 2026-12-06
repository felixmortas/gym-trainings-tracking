package ic;

import java.util.List;
import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public final class V implements p097gc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f29683a = new V();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.i f29684b = gc.j.d.f28839a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f29685c = "kotlin.Nothing";

    private V() {
    }

    private final Void a() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // p097gc.e
    public boolean b() {
        return gc.e.a.c(this);
    }

    @Override // p097gc.e
    public int c(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        a();
        throw new C2330h();
    }

    @Override // p097gc.e
    public p097gc.i d() {
        return f29684b;
    }

    @Override // p097gc.e
    public int e() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // p097gc.e
    public String f(int i10) {
        a();
        throw new C2330h();
    }

    @Override // p097gc.e
    public List g(int i10) {
        a();
        throw new C2330h();
    }

    @Override // p097gc.e
    public List getAnnotations() {
        return gc.e.a.a(this);
    }

    @Override // p097gc.e
    public p097gc.e h(int i10) {
        a();
        throw new C2330h();
    }

    public int hashCode() {
        return i().hashCode() + (d().hashCode() * 31);
    }

    @Override // p097gc.e
    public String i() {
        return f29685c;
    }

    @Override // p097gc.e
    public boolean isInline() {
        return gc.e.a.b(this);
    }

    @Override // p097gc.e
    public boolean j(int i10) {
        a();
        throw new C2330h();
    }

    public String toString() {
        return "NothingSerialDescriptor";
    }
}
