package X;

import Tb.J;
import Tb.K;
import Tb.R0;
import Tb.Y;
import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: X.a$a, reason: collision with other inner class name */
    public static final class C0192a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0192a f9255a = new C0192a();

        C0192a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke(Context it) {
            q.g(it, "it");
            return AbstractC2399p.k();
        }
    }

    public static final kotlin.properties.b a(String name, U.b bVar, Function1 produceMigrations, J scope) {
        q.g(name, "name");
        q.g(produceMigrations, "produceMigrations");
        q.g(scope, "scope");
        return new c(name, bVar, produceMigrations, scope);
    }

    public static /* synthetic */ kotlin.properties.b b(String str, U.b bVar, Function1 function1, J j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            function1 = C0192a.f9255a;
        }
        if ((i10 & 8) != 0) {
            j10 = K.a(Y.b().i0(R0.b(null, 1, null)));
        }
        return a(str, bVar, function1, j10);
    }
}
