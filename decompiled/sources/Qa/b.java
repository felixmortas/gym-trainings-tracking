package Qa;

import La.n;
import Ma.AbstractC0818f;
import java.util.Collection;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.function.BiFunction;
import p068eb.f;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f6216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final La.d f6217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Pa.e f6218c;

    b(n nVar, final La.d dVar, Za.d dVar2) {
        this.f6216a = nVar;
        this.f6217b = dVar;
        Objects.requireNonNull(dVar);
        this.f6218c = new Pa.e(dVar2, new BiFunction() { // from class: Qa.a
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return dVar.c((AbstractC0818f) obj, ((Integer) obj2).intValue());
            }
        });
    }

    public static e a() {
        return new e();
    }

    @Override // p068eb.f
    public Ya.e D(Collection collection) {
        return this.f6218c.b(collection);
    }

    @Override // p068eb.f
    public Ya.e shutdown() {
        return this.f6217b.g();
    }

    public String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "OtlpHttpLogRecordExporter{", "}");
        stringJoiner.add(this.f6216a.l(false));
        stringJoiner.add("memoryMode=" + this.f6218c.c());
        return stringJoiner.toString();
    }
}
