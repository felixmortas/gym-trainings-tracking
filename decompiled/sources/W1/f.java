package W1;

import T1.k;
import T1.l;
import Y1.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f8885f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f8886g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        String strI = k.i("NetworkNotRoamingCtrlr");
        q.f(strI, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f8886g = strI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(X1.h tracker) {
        super(tracker);
        q.g(tracker, "tracker");
    }

    @Override // W1.c
    public boolean b(u workSpec) {
        q.g(workSpec, "workSpec");
        return workSpec.f9717j.d() == l.NOT_ROAMING;
    }

    @Override // W1.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(V1.b value) {
        q.g(value, "value");
        return (value.a() && value.c()) ? false : true;
    }
}
