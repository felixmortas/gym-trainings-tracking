package C0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p152l0.C2212t;
import p152l0.J;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g f1005n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f1008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f1009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f1010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f1011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2212t f1012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f1013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f1014l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f1015m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f1016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2212t f1017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f1019d;

        public a(Uri uri, C2212t c2212t, String str, String str2) {
            this.f1016a = uri;
            this.f1017b = c2212t;
            this.f1018c = str;
            this.f1019d = str2;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f1020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2212t f1021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f1023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f1024e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f1025f;

        public b(Uri uri, C2212t c2212t, String str, String str2, String str3, String str4) {
            this.f1020a = uri;
            this.f1021b = c2212t;
            this.f1022c = str;
            this.f1023d = str2;
            this.f1024e = str3;
            this.f1025f = str4;
        }

        public static b b(Uri uri) {
            return new b(uri, new C2212t.b().a0("0").Q("application/x-mpegURL").K(), null, null, null, null);
        }

        public b a(C2212t c2212t) {
            return new b(this.f1020a, c2212t, this.f1022c, this.f1023d, this.f1024e, this.f1025f);
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        f1005n = new g("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public g(String str, List list, List list2, List list3, List list4, List list5, List list6, C2212t c2212t, List list7, boolean z10, Map map, List list8) {
        super(str, list, z10);
        this.f1006d = Collections.unmodifiableList(f(list2, list3, list4, list5, list6));
        this.f1007e = Collections.unmodifiableList(list2);
        this.f1008f = Collections.unmodifiableList(list3);
        this.f1009g = Collections.unmodifiableList(list4);
        this.f1010h = Collections.unmodifiableList(list5);
        this.f1011i = Collections.unmodifiableList(list6);
        this.f1012j = c2212t;
        this.f1013k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f1014l = Collections.unmodifiableMap(map);
        this.f1015m = Collections.unmodifiableList(list8);
    }

    private static void b(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((a) list.get(i10)).f1016a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    private static List d(List list, int i10, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                J j10 = (J) list2.get(i12);
                if (j10.f31070b == i10 && j10.f31071c == i11) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    public static g e(String str) {
        List listSingletonList = Collections.singletonList(b.b(Uri.parse(str)));
        List list = Collections.EMPTY_LIST;
        return new g("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
    }

    private static List f(List list, List list2, List list3, List list4, List list5) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((b) list.get(i10)).f1020a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list2, arrayList);
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        return arrayList;
    }

    @Override // G0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g a(List list) {
        String str = this.f1026a;
        List list2 = this.f1027b;
        List listD = d(this.f1007e, 0, list);
        List list3 = Collections.EMPTY_LIST;
        return new g(str, list2, listD, list3, d(this.f1009g, 1, list), d(this.f1010h, 2, list), list3, this.f1012j, this.f1013k, this.f1028c, this.f1014l, this.f1015m);
    }
}
