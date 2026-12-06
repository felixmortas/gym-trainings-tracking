package androidx.work.impl.background.systemalarm;

import T1.k;
import Y1.u;
import Y1.x;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16595e = k.i("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f16598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final V1.e f16599d;

    c(Context context, int i10, g gVar) {
        this.f16596a = context;
        this.f16597b = i10;
        this.f16598c = gVar;
        this.f16599d = new V1.e(gVar.g().u(), (V1.c) null);
    }

    void a() {
        List<u> listF = this.f16598c.g().v().J().f();
        ConstraintProxy.a(this.f16596a, listF);
        this.f16599d.a(listF);
        ArrayList<u> arrayList = new ArrayList(listF.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (u uVar : listF) {
            String str = uVar.f9708a;
            if (jCurrentTimeMillis >= uVar.c() && (!uVar.h() || this.f16599d.d(str))) {
                arrayList.add(uVar);
            }
        }
        for (u uVar2 : arrayList) {
            String str2 = uVar2.f9708a;
            Intent intentB = b.b(this.f16596a, x.a(uVar2));
            k.e().a(f16595e, "Creating a delay_met command for workSpec with id (" + str2 + ")");
            this.f16598c.f().a().execute(new g.b(this.f16598c, intentB, this.f16597b));
        }
        this.f16599d.reset();
    }
}
