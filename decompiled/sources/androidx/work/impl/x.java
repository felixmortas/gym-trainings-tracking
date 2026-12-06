package androidx.work.impl;

import Z1.RunnableC1051c;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class x extends T1.t {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f16753j = T1.k.i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E f16754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T1.e f16756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f16757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f16758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f16759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f16760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private T1.n f16762i;

    public x(E e10, List list) {
        this(e10, null, T1.e.KEEP, list, null);
    }

    private static boolean i(x xVar, Set set) {
        set.addAll(xVar.c());
        Set setL = l(xVar);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (setL.contains((String) it.next())) {
                return true;
            }
        }
        List listE = xVar.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator it2 = listE.iterator();
            while (it2.hasNext()) {
                if (i((x) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(xVar.c());
        return false;
    }

    public static Set l(x xVar) {
        HashSet hashSet = new HashSet();
        List listE = xVar.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((x) it.next()).c());
            }
        }
        return hashSet;
    }

    public T1.n a() {
        if (this.f16761h) {
            T1.k.e().k(f16753j, "Already enqueued work ids (" + TextUtils.join(", ", this.f16758e) + ")");
        } else {
            RunnableC1051c runnableC1051c = new RunnableC1051c(this);
            this.f16754a.w().c(runnableC1051c);
            this.f16762i = runnableC1051c.d();
        }
        return this.f16762i;
    }

    public T1.e b() {
        return this.f16756c;
    }

    public List c() {
        return this.f16758e;
    }

    public String d() {
        return this.f16755b;
    }

    public List e() {
        return this.f16760g;
    }

    public List f() {
        return this.f16757d;
    }

    public E g() {
        return this.f16754a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f16761h;
    }

    public void k() {
        this.f16761h = true;
    }

    public x(E e10, String str, T1.e eVar, List list) {
        this(e10, str, eVar, list, null);
    }

    public x(E e10, String str, T1.e eVar, List list, List list2) {
        this.f16754a = e10;
        this.f16755b = str;
        this.f16756c = eVar;
        this.f16757d = list;
        this.f16760g = list2;
        this.f16758e = new ArrayList(list.size());
        this.f16759f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f16759f.addAll(((x) it.next()).f16759f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String strB = ((T1.w) list.get(i10)).b();
            this.f16758e.add(strB);
            this.f16759f.add(strB);
        }
    }
}
