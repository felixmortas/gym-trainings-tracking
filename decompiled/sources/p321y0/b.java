package p321y0;

import android.os.SystemClock;
import android.util.Pair;
import com.google.common.collect.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import p191o0.N;
import p334z0.b;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f38424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f38425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f38426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Random f38427d;

    public b() {
        this(new Random());
    }

    private static void b(Object obj, long j10, Map map) {
        if (map.containsKey(obj)) {
            j10 = Math.max(j10, ((Long) N.i((Long) map.get(obj))).longValue());
        }
        map.put(obj, Long.valueOf(j10));
    }

    private List c(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h(jElapsedRealtime, this.f38424a);
        h(jElapsedRealtime, this.f38425b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            p334z0.b bVar = (p334z0.b) list.get(i10);
            if (!this.f38424a.containsKey(bVar.f38966b) && !this.f38425b.containsKey(Integer.valueOf(bVar.f38967c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(p334z0.b bVar, p334z0.b bVar2) {
        int iCompare = Integer.compare(bVar.f38967c, bVar2.f38967c);
        return iCompare != 0 ? iCompare : bVar.f38966b.compareTo(bVar2.f38966b);
    }

    public static int f(List list) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            hashSet.add(Integer.valueOf(((p334z0.b) list.get(i10)).f38967c));
        }
        return hashSet.size();
    }

    private static void h(long j10, Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j10) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            map.remove(arrayList.get(i10));
        }
    }

    private p334z0.b k(List list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += ((p334z0.b) list.get(i11)).f38968d;
        }
        int iNextInt = this.f38427d.nextInt(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            p334z0.b bVar = (p334z0.b) list.get(i13);
            i12 += bVar.f38968d;
            if (iNextInt < i12) {
                return bVar;
            }
        }
        return (p334z0.b) C.d(list);
    }

    public void e(p334z0.b bVar, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j10;
        b(bVar.f38966b, jElapsedRealtime, this.f38424a);
        int i10 = bVar.f38967c;
        if (i10 != Integer.MIN_VALUE) {
            b(Integer.valueOf(i10), jElapsedRealtime, this.f38425b);
        }
    }

    public int g(List list) {
        HashSet hashSet = new HashSet();
        List listC = c(list);
        for (int i10 = 0; i10 < listC.size(); i10++) {
            hashSet.add(Integer.valueOf(((p334z0.b) listC.get(i10)).f38967c));
        }
        return hashSet.size();
    }

    public void i() {
        this.f38424a.clear();
        this.f38425b.clear();
        this.f38426c.clear();
    }

    public p334z0.b j(List list) {
        List listC = c(list);
        if (listC.size() < 2) {
            return (p334z0.b) C.c(listC, null);
        }
        Collections.sort(listC, new Comparator() { // from class: y0.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.d((b) obj, (b) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i10 = ((p334z0.b) listC.get(0)).f38967c;
        for (int i11 = 0; i11 < listC.size(); i11++) {
            p334z0.b bVar = (p334z0.b) listC.get(i11);
            if (i10 != bVar.f38967c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (p334z0.b) listC.get(0);
            }
            arrayList.add(new Pair(bVar.f38966b, Integer.valueOf(bVar.f38968d)));
        }
        p334z0.b bVar2 = (p334z0.b) this.f38426c.get(arrayList);
        if (bVar2 != null) {
            return bVar2;
        }
        p334z0.b bVarK = k(listC.subList(0, arrayList.size()));
        this.f38426c.put(arrayList, bVarK);
        return bVarK;
    }

    b(Random random) {
        this.f38426c = new HashMap();
        this.f38427d = random;
        this.f38424a = new HashMap();
        this.f38425b = new HashMap();
    }
}
