package C2;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f1308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1309d;

    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f1310i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f1311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f1312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f1313c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f1315e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f1314d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f1316f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f1317g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f1318h = 4194304;

        static {
            f1310i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f1315e = f1310i;
            this.f1311a = context;
            this.f1312b = (ActivityManager) context.getSystemService("activity");
            this.f1313c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !i.e(this.f1312b)) {
                return;
            }
            this.f1315e = 0.0f;
        }

        public i a() {
            return new i(this);
        }
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f1319a;

        b(DisplayMetrics displayMetrics) {
            this.f1319a = displayMetrics;
        }

        @Override // C2.i.c
        public int a() {
            return this.f1319a.heightPixels;
        }

        @Override // C2.i.c
        public int b() {
            return this.f1319a.widthPixels;
        }
    }

    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f1308c = aVar.f1311a;
        int i10 = e(aVar.f1312b) ? aVar.f1318h / 2 : aVar.f1318h;
        this.f1309d = i10;
        int iC = c(aVar.f1312b, aVar.f1316f, aVar.f1317g);
        float fB = aVar.f1313c.b() * aVar.f1313c.a() * 4;
        int iRound = Math.round(aVar.f1315e * fB);
        int iRound2 = Math.round(fB * aVar.f1314d);
        int i11 = iC - i10;
        int i12 = iRound2 + iRound;
        if (i12 <= i11) {
            this.f1307b = iRound2;
            this.f1306a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f1315e;
            float f12 = aVar.f1314d;
            float f13 = f10 / (f11 + f12);
            this.f1307b = Math.round(f12 * f13);
            this.f1306a = Math.round(f13 * aVar.f1315e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f1307b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f1306a));
            sb2.append(", byte array size: ");
            sb2.append(f(i10));
            sb2.append(", memory class limited? ");
            sb2.append(i12 > iC);
            sb2.append(", max size: ");
            sb2.append(f(iC));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f1312b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f1312b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f1308c, i10);
    }

    public int a() {
        return this.f1309d;
    }

    public int b() {
        return this.f1306a;
    }

    public int d() {
        return this.f1307b;
    }
}
