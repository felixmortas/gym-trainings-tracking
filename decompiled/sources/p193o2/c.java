package p193o2;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f33226a = new b(null);

    public enum a {
        Default,
        DisableBuffering,
        DependingOnMemory;


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33231e = Cb.a.a(a());
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String str) {
            if (str == null) {
                return a.Default;
            }
            try {
                return a.valueOf(str);
            } catch (Exception unused) {
                p219q2.a.b("BufferingStrategy", "cannot parse buffering strategy " + str);
                return a.Default;
            }
        }

        private b() {
        }
    }
}
