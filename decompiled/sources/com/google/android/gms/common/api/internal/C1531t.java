package com.google.android.gms.common.api.internal;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1531t extends AbstractRunnableC1535x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f21058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1536y f21059c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1531t(C1536y c1536y, ArrayList arrayList) {
        super(c1536y, null);
        this.f21059c = c1536y;
        this.f21058b = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractRunnableC1535x
    public final void a() {
        C1536y c1536y = this.f21059c;
        c1536y.f21065a.f20911p.f20886p = C1536y.y(c1536y);
        ArrayList arrayList = this.f21058b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q5.a.f fVar = (Q5.a.f) arrayList.get(i10);
            C1536y c1536y2 = this.f21059c;
            fVar.p(c1536y2.f21079o, c1536y2.f21065a.f20911p.f20886p);
        }
    }
}
