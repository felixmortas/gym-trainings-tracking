package p334z0;

import G0.a;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p152l0.J;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f38970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f38973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f38974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f38975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f38976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f38977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f38978j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f38979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f38980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f38981m;

    public c(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, h hVar, o oVar, l lVar, Uri uri, List list) {
        this.f38969a = j10;
        this.f38970b = j11;
        this.f38971c = j12;
        this.f38972d = z10;
        this.f38973e = j13;
        this.f38974f = j14;
        this.f38975g = j15;
        this.f38976h = j16;
        this.f38980l = hVar;
        this.f38977i = oVar;
        this.f38979k = uri;
        this.f38978j = lVar;
        this.f38981m = list == null ? Collections.EMPTY_LIST : list;
    }

    private static ArrayList c(List list, LinkedList linkedList) {
        J j10 = (J) linkedList.poll();
        int i10 = j10.f31069a;
        ArrayList arrayList = new ArrayList();
        do {
            int i11 = j10.f31070b;
            a aVar = (a) list.get(i11);
            List list2 = aVar.f38961c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add((j) list2.get(j10.f31071c));
                j10 = (J) linkedList.poll();
                if (j10.f31069a != i10) {
                    break;
                }
            } while (j10.f31070b == i11);
            arrayList.add(new a(aVar.f38959a, aVar.f38960b, arrayList2, aVar.f38962d, aVar.f38963e, aVar.f38964f));
        } while (j10.f31069a == i10);
        linkedList.addFirst(j10);
        return arrayList;
    }

    @Override // G0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c a(List list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new J(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= e()) {
                break;
            }
            if (((J) linkedList.peek()).f31069a != i10) {
                long jF = f(i10);
                if (jF != -9223372036854775807L) {
                    j10 += jF;
                }
            } else {
                g gVarD = d(i10);
                arrayList.add(new g(gVarD.f39004a, gVarD.f39005b - j10, c(gVarD.f39006c, linkedList), gVarD.f39007d));
            }
            i10++;
        }
        long j11 = this.f38970b;
        return new c(this.f38969a, j11 != -9223372036854775807L ? j11 - j10 : -9223372036854775807L, this.f38971c, this.f38972d, this.f38973e, this.f38974f, this.f38975g, this.f38976h, this.f38980l, this.f38977i, this.f38978j, this.f38979k, arrayList);
    }

    public final g d(int i10) {
        return (g) this.f38981m.get(i10);
    }

    public final int e() {
        return this.f38981m.size();
    }

    public final long f(int i10) {
        long j10;
        long j11;
        if (i10 == this.f38981m.size() - 1) {
            j10 = this.f38970b;
            if (j10 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j11 = ((g) this.f38981m.get(i10)).f39005b;
        } else {
            j10 = ((g) this.f38981m.get(i10 + 1)).f39005b;
            j11 = ((g) this.f38981m.get(i10)).f39005b;
        }
        return j10 - j11;
    }

    public final long g(int i10) {
        return N.U0(f(i10));
    }
}
