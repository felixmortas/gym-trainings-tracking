package com.google.android.gms.common.api.internal;

import P5.C0838b;
import S5.AbstractC0891c;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1530s extends AbstractRunnableC1535x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f21056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1536y f21057c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1530s(C1536y c1536y, Map map) {
        super(c1536y, null);
        this.f21057c = c1536y;
        this.f21056b = map;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractRunnableC1535x
    public final void a() {
        S5.L l10 = new S5.L(this.f21057c.f21068d);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Q5.a.f fVar : this.f21056b.keySet()) {
            if (!fVar.g() || ((C1528p) this.f21056b.get(fVar)).f21052c) {
                arrayList2.add(fVar);
            } else {
                arrayList.add(fVar);
            }
        }
        int i10 = 0;
        int iB = -1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i10 < size) {
                iB = l10.b(this.f21057c.f21067c, (Q5.a.f) arrayList.get(i10));
                i10++;
                if (iB != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i10 < size2) {
                iB = l10.b(this.f21057c.f21067c, (Q5.a.f) arrayList2.get(i10));
                i10++;
                if (iB == 0) {
                    break;
                }
            }
        }
        if (iB != 0) {
            C0838b c0838b = new C0838b(iB, null);
            C1536y c1536y = this.f21057c;
            c1536y.f21065a.q(new C1529q(this, c1536y, c0838b));
            return;
        }
        C1536y c1536y2 = this.f21057c;
        if (c1536y2.f21077m && c1536y2.f21075k != null) {
            c1536y2.f21075k.a();
        }
        for (Q5.a.f fVar2 : this.f21056b.keySet()) {
            AbstractC0891c.InterfaceC0150c interfaceC0150c = (AbstractC0891c.InterfaceC0150c) this.f21056b.get(fVar2);
            if (!fVar2.g() || l10.b(this.f21057c.f21067c, fVar2) == 0) {
                fVar2.h(interfaceC0150c);
            } else {
                C1536y c1536y3 = this.f21057c;
                c1536y3.f21065a.q(new r(this, c1536y3, interfaceC0150c));
            }
        }
    }
}
