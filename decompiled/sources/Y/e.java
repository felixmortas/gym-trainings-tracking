package Y;

import Cc.AbstractC0721l;
import Cc.N;
import T.w;
import Tb.J;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f9622a = new e();

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f9623a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0 function0) {
            super(0);
            this.f9623a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final N invoke() {
            File file = (File) this.f9623a.invoke();
            if (q.b(Gb.j.p(file), "preferences_pb")) {
                N.a aVar = N.f1380b;
                File absoluteFile = file.getAbsoluteFile();
                q.f(absoluteFile, "file.absoluteFile");
                return N.a.d(aVar, absoluteFile, false, 1, null);
            }
            throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    private e() {
    }

    public final T.h a(w storage, U.b bVar, List migrations, J scope) {
        q.g(storage, "storage");
        q.g(migrations, "migrations");
        q.g(scope, "scope");
        return new d(T.i.f7338a.a(storage, bVar, migrations, scope));
    }

    public final T.h b(U.b bVar, List migrations, J scope, Function0 produceFile) {
        q.g(migrations, "migrations");
        q.g(scope, "scope");
        q.g(produceFile, "produceFile");
        return new d(a(new V.d(AbstractC0721l.f1479b, j.f9628a, null, new a(produceFile), 4, null), bVar, migrations, scope));
    }
}
