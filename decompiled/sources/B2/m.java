package B2;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f711h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f712a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f713b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f714c = new HashMap();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f715a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f715a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f715a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f715a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f715a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f718c;

        public b(c cVar) {
            this.f716a = cVar;
        }

        @Override // B2.l
        public void a() {
            this.f716a.c(this);
        }

        public void b(int i10, Bitmap.Config config) {
            this.f717b = i10;
            this.f718c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f717b == bVar.f717b && S2.l.e(this.f718c, bVar.f718c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f717b * 31;
            Bitmap.Config config = this.f718c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.h(this.f717b, this.f718c);
        }
    }

    static class c extends B2.c {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // B2.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i10, Bitmap.Config config) {
            b bVar = (b) b();
            bVar.b(i10, config);
            return bVar;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f707d = configArr;
        f708e = configArr;
        f709f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f710g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f711h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + a(bitmap) + ", this: " + this);
    }

    private b g(int i10, Bitmap.Config config) {
        b bVarE = this.f712a.e(i10, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer num = (Integer) j(config2).ceilingKey(Integer.valueOf(i10));
            if (num != null && num.intValue() <= i10 * 8) {
                if (num.intValue() == i10 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.f712a.c(bVarE);
                return this.f712a.e(num.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f708e;
        }
        int i10 = a.f715a[config.ordinal()];
        if (i10 == 1) {
            return f707d;
        }
        if (i10 == 2) {
            return f709f;
        }
        if (i10 != 3) {
            return i10 != 4 ? new Bitmap.Config[]{config} : f711h;
        }
        return f710g;
    }

    private NavigableMap j(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f714c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f714c.put(config, treeMap);
        return treeMap;
    }

    @Override // B2.k
    public String a(Bitmap bitmap) {
        return h(S2.l.i(bitmap), bitmap.getConfig());
    }

    @Override // B2.k
    public String b(int i10, int i11, Bitmap.Config config) {
        return h(S2.l.h(i10, i11, config), config);
    }

    @Override // B2.k
    public void c(Bitmap bitmap) {
        b bVarE = this.f712a.e(S2.l.i(bitmap), bitmap.getConfig());
        this.f713b.d(bVarE, bitmap);
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num = (Integer) navigableMapJ.get(Integer.valueOf(bVarE.f717b));
        navigableMapJ.put(Integer.valueOf(bVarE.f717b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // B2.k
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        b bVarG = g(S2.l.h(i10, i11, config), config);
        Bitmap bitmap = (Bitmap) this.f713b.a(bVarG);
        if (bitmap != null) {
            f(Integer.valueOf(bVarG.f717b), bitmap);
            bitmap.reconfigure(i10, i11, config);
        }
        return bitmap;
    }

    @Override // B2.k
    public int e(Bitmap bitmap) {
        return S2.l.i(bitmap);
    }

    @Override // B2.k
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f713b.f();
        if (bitmap != null) {
            f(Integer.valueOf(S2.l.i(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f713b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry entry : this.f714c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f714c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
