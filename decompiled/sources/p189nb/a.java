package p189nb;

import java.util.concurrent.atomic.AtomicInteger;
import p110hb.c;
import p215pb.l;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicInteger f32624c = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32625a = f32624c.incrementAndGet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f32626b;

    private a(c cVar, l lVar) {
        this.f32626b = lVar;
    }

    public static a a(c cVar, l lVar) {
        return new a(cVar, lVar);
    }

    public c b() {
        return null;
    }

    public l c() {
        return this.f32626b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f32625a == ((a) obj).f32625a;
    }

    public int hashCode() {
        return this.f32625a;
    }

    public String toString() {
        return "RegisteredReader{" + this.f32625a + "}";
    }
}
