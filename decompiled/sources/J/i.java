package J;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import io.sentry.metrics.MetricsBatchProcessor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final p242s.j f3676a = new p242s.j(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f3677b = l.a("fonts-androidx", 10, MetricsBatchProcessor.MAX_QUEUE_SIZE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f3678c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final p242s.k f3679d = new p242s.k();

    class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f3681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ J.e f3682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f3683d;

        a(String str, Context context, J.e eVar, int i10) {
            this.f3680a = str;
            this.f3681b = context;
            this.f3682c = eVar;
            this.f3683d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return i.c(this.f3680a, this.f3681b, C.i.a(new Object[]{this.f3682c}), this.f3683d);
        }
    }

    class b implements L.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ J.a f3684a;

        b(J.a aVar) {
            this.f3684a = aVar;
        }

        @Override // L.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f3684a.b(eVar);
        }
    }

    class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f3686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f3687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f3688d;

        c(String str, Context context, List list, int i10) {
            this.f3685a = str;
            this.f3686b = context;
            this.f3687c = list;
            this.f3688d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return i.c(this.f3685a, this.f3686b, this.f3687c, this.f3688d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    class d implements L.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3689a;

        d(String str) {
            this.f3689a = str;
        }

        @Override // L.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (i.f3678c) {
                try {
                    p242s.k kVar = i.f3679d;
                    ArrayList arrayList = (ArrayList) kVar.get(this.f3689a);
                    if (arrayList == null) {
                        return;
                    }
                    kVar.remove(this.f3689a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((L.a) arrayList.get(i10)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(((J.e) list.get(i11)).d());
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    private static int b(k.a aVar) {
        int i10 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        k.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i10 = 0;
            for (k.b bVar : bVarArrC) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i10;
    }

    static e c(String str, Context context, List list, int i10) {
        O1.a.c("getFontSync");
        try {
            p242s.j jVar = f3676a;
            Typeface typeface = (Typeface) jVar.d(str);
            if (typeface != null) {
                e eVar = new e(typeface);
                O1.a.f();
                return eVar;
            }
            try {
                k.a aVarE = J.d.e(context, list, null);
                int iB = b(aVarE);
                if (iB != 0) {
                    e eVar2 = new e(iB);
                    O1.a.f();
                    return eVar2;
                }
                Typeface typefaceB = (!aVarE.f() || Build.VERSION.SDK_INT < 29) ? C.j.b(context, null, aVarE.c(), i10) : C.j.c(context, null, aVarE.d(), i10);
                if (typefaceB == null) {
                    e eVar3 = new e(-3);
                    O1.a.f();
                    return eVar3;
                }
                jVar.e(str, typefaceB);
                e eVar4 = new e(typefaceB);
                O1.a.f();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                O1.a.f();
                return eVar5;
            }
        } catch (Throwable th) {
            O1.a.f();
            throw th;
        }
    }

    static Typeface d(Context context, List list, int i10, Executor executor, J.a aVar) {
        String strA = a(list, i10);
        Typeface typeface = (Typeface) f3676a.d(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f3678c) {
            try {
                p242s.k kVar = f3679d;
                ArrayList arrayList = (ArrayList) kVar.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                kVar.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i10);
                if (executor == null) {
                    executor = f3677b;
                }
                l.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, J.e eVar, J.a aVar, int i10, int i11) {
        String strA = a(C.i.a(new Object[]{eVar}), i10);
        Typeface typeface = (Typeface) f3676a.d(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i11 == -1) {
            e eVarC = c(strA, context, C.i.a(new Object[]{eVar}), i10);
            aVar.b(eVarC);
            return eVarC.f3690a;
        }
        try {
            e eVar2 = (e) l.d(f3677b, new a(strA, context, eVar, i10), i11);
            aVar.b(eVar2);
            return eVar2.f3690a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f3690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f3691b;

        e(int i10) {
            this.f3690a = null;
            this.f3691b = i10;
        }

        boolean a() {
            return this.f3691b == 0;
        }

        e(Typeface typeface) {
            this.f3690a = typeface;
            this.f3691b = 0;
        }
    }
}
