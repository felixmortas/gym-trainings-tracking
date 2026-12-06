package Z1;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class B implements T1.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f9977d = T1.k.i("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p003a2.b f9978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.work.impl.foreground.a f9979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Y1.v f9980c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f9981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UUID f9982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T1.f f9983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f9984d;

        a(androidx.work.impl.utils.futures.c cVar, UUID uuid, T1.f fVar, Context context) {
            this.f9981a = cVar;
            this.f9982b = uuid;
            this.f9983c = fVar;
            this.f9984d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f9981a.isCancelled()) {
                    String string = this.f9982b.toString();
                    Y1.u uVarI = B.this.f9980c.i(string);
                    if (uVarI == null || uVarI.f9709b.b()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    B.this.f9979b.c(string, this.f9983c);
                    this.f9984d.startService(androidx.work.impl.foreground.b.c(this.f9984d, Y1.x.a(uVarI), this.f9983c));
                }
                this.f9981a.q(null);
            } catch (Throwable th) {
                this.f9981a.r(th);
            }
        }
    }

    public B(WorkDatabase workDatabase, androidx.work.impl.foreground.a aVar, p003a2.b bVar) {
        this.f9979b = aVar;
        this.f9978a = bVar;
        this.f9980c = workDatabase.J();
    }

    @Override // T1.g
    public com.google.common.util.concurrent.p a(Context context, UUID uuid, T1.f fVar) {
        androidx.work.impl.utils.futures.c cVarU = androidx.work.impl.utils.futures.c.u();
        this.f9978a.c(new a(cVarU, uuid, fVar, context));
        return cVarU;
    }
}
