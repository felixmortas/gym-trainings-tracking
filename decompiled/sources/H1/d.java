package H1;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f3322a = new String[0];

    public static final void a(StringBuilder builder, int i10) {
        q.g(builder, "builder");
        for (int i11 = 0; i11 < i10; i11++) {
            builder.append("?");
            if (i11 < i10 - 1) {
                builder.append(com.amazon.a.a.o.b.f.f17904a);
            }
        }
    }

    public static final StringBuilder b() {
        return new StringBuilder();
    }
}
