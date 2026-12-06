package W3;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public enum n {
    UNKNOWN(-1),
    VISIBLE(1),
    INVISIBLE(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9026a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9025h = Cb.a.a(a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9019b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n[] f9020c = values();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    n(int i10) {
        this.f9026a = i10;
    }
}
