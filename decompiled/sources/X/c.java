package X;

import Tb.J;
import android.content.Context;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes.dex */
public final class c implements kotlin.properties.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f9257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J f9258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f9259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile T.h f9260e;

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f9261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f9262b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, c cVar) {
            super(0);
            this.f9261a = context;
            this.f9262b = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final File invoke() {
            Context applicationContext = this.f9261a;
            q.f(applicationContext, "applicationContext");
            return b.a(applicationContext, this.f9262b.f9256a);
        }
    }

    public c(String name, U.b bVar, Function1 produceMigrations, J scope) {
        q.g(name, "name");
        q.g(produceMigrations, "produceMigrations");
        q.g(scope, "scope");
        this.f9256a = name;
        this.f9257b = produceMigrations;
        this.f9258c = scope;
        this.f9259d = new Object();
    }

    @Override // kotlin.properties.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T.h getValue(Context thisRef, Pb.i property) {
        T.h hVar;
        q.g(thisRef, "thisRef");
        q.g(property, "property");
        T.h hVar2 = this.f9260e;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (this.f9259d) {
            try {
                if (this.f9260e == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    Y.e eVar = Y.e.f9622a;
                    Function1 function1 = this.f9257b;
                    q.f(applicationContext, "applicationContext");
                    this.f9260e = eVar.b(null, (List) function1.invoke(applicationContext), this.f9258c, new a(applicationContext, this));
                }
                hVar = this.f9260e;
                q.d(hVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }
}
