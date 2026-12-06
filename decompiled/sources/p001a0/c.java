package p001a0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    public static final class a extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f10179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f10180c;

        a(Function0 function0, Function1 function1) {
            this.f10179b = function0;
            this.f10180c = function1;
        }

        @Override // p001a0.e
        public float a() {
            return ((Number) this.f10179b.invoke()).floatValue();
        }

        @Override // p001a0.e
        public void b(float f10) {
            this.f10180c.invoke(Float.valueOf(f10));
        }
    }

    private static final e a(Function1 function1, Function0 function0) {
        return new a(function0, function1);
    }

    public static final f b(Function1 setter, Function0 getter, float f10) {
        q.h(setter, "setter");
        q.h(getter, "getter");
        e eVarA = a(setter, getter);
        return Float.isNaN(f10) ? new f(eVarA) : new f(eVarA, f10);
    }
}
