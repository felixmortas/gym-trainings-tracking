package p286v4;

import java.util.EnumSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public enum Q {
    None(0),
    Enabled(1),
    RequireConfirm(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36506b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final EnumSet f36507c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f36512a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumSet a(long j10) {
            EnumSet result = EnumSet.noneOf(Q.class);
            for (Q q10 : Q.f36507c) {
                if ((q10.c() & j10) != 0) {
                    result.add(q10);
                }
            }
            q.f(result, "result");
            return result;
        }

        private a() {
        }
    }

    static {
        EnumSet enumSetAllOf = EnumSet.allOf(Q.class);
        q.f(enumSetAllOf, "allOf(SmartLoginOption::class.java)");
        f36507c = enumSetAllOf;
    }

    Q(long j10) {
        this.f36512a = j10;
    }

    public final long c() {
        return this.f36512a;
    }
}
