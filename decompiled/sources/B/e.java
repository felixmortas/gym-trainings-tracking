package B;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    static class a {
        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    public interface b {
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d[] f606a;

        public c(d[] dVarArr) {
            this.f606a = dVarArr;
        }

        public d[] a() {
            return this.f606a;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f610d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f611e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f612f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f607a = str;
            this.f608b = i10;
            this.f609c = z10;
            this.f610d = str2;
            this.f611e = i11;
            this.f612f = i12;
        }

        public String a() {
            return this.f607a;
        }

        public int b() {
            return this.f612f;
        }

        public int c() {
            return this.f611e;
        }

        public String d() {
            return this.f610d;
        }

        public int e() {
            return this.f608b;
        }

        public boolean f() {
            return this.f609c;
        }
    }

    /* JADX INFO: renamed from: B.e$e, reason: collision with other inner class name */
    public static final class C0014e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final J.e f613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final J.e f614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f616d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f617e;

        public C0014e(J.e eVar, J.e eVar2, int i10, int i11, String str) {
            this.f613a = eVar;
            this.f614b = eVar2;
            this.f616d = i10;
            this.f615c = i11;
            this.f617e = str;
        }

        public J.e a() {
            return this.f614b;
        }

        public int b() {
            return this.f616d;
        }

        public J.e c() {
            return this.f613a;
        }

        public String d() {
            return this.f617e;
        }

        public int e() {
            return this.f615c;
        }
    }

    private static int a(TypedArray typedArray, int i10) {
        return a.a(typedArray, i10);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), A.d.f79h);
        String string = typedArrayObtainAttributes.getString(A.d.f80i);
        String string2 = typedArrayObtainAttributes.getString(A.d.f85n);
        String string3 = typedArrayObtainAttributes.getString(A.d.f86o);
        String string4 = typedArrayObtainAttributes.getString(A.d.f82k);
        int resourceId = typedArrayObtainAttributes.getResourceId(A.d.f81j, 0);
        int integer = typedArrayObtainAttributes.getInteger(A.d.f83l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(A.d.f84m, 500);
        String string5 = typedArrayObtainAttributes.getString(A.d.f87p);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            List listC = c(resources, resourceId);
            return new C0014e(new J.e(string, string2, string3, listC), string4 != null ? new J.e(string, string2, string4, listC) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), A.d.f88q);
        int i10 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(A.d.f97z) ? A.d.f97z : A.d.f90s, 400);
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(A.d.f95x) ? A.d.f95x : A.d.f91t, 0);
        int i11 = typedArrayObtainAttributes.hasValue(A.d.f55A) ? A.d.f55A : A.d.f92u;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(A.d.f96y) ? A.d.f96y : A.d.f93v);
        int i12 = typedArrayObtainAttributes.getInt(i11, 0);
        int i13 = typedArrayObtainAttributes.hasValue(A.d.f94w) ? A.d.f94w : A.d.f89r;
        int resourceId = typedArrayObtainAttributes.getResourceId(i13, 0);
        String string2 = typedArrayObtainAttributes.getString(i13);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i10, z10, string, i12, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
