package Q3;

import R3.b;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.q;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q f6132g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6135j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6141p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6142q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6143r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6144s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6145t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f6146u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f6147v;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashMap f6133h = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6136k = 80;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Paint f6137l = new Paint(1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Matrix f6138m = new Matrix();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f6139n = new Rect();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final RectF f6140o = new RectF();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6148w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6149x = 0;

    public a() {
        i();
    }

    private void c(Canvas canvas, String str, Object obj) {
        e(canvas, str, String.valueOf(obj), -1);
    }

    private void d(Canvas canvas, String str, String str2) {
        e(canvas, str, str2, -1);
    }

    private void e(Canvas canvas, String str, String str2, int i10) {
        String str3 = str + ": ";
        float fMeasureText = this.f6137l.measureText(str3);
        float fMeasureText2 = this.f6137l.measureText(str2);
        this.f6137l.setColor(1711276032);
        int i11 = this.f6144s;
        int i12 = this.f6145t;
        canvas.drawRect(i11 - 4, i12 + 8, i11 + fMeasureText + fMeasureText2 + 4.0f, i12 + this.f6143r + 8, this.f6137l);
        this.f6137l.setColor(-1);
        canvas.drawText(str3, this.f6144s, this.f6145t, this.f6137l);
        this.f6137l.setColor(i10);
        canvas.drawText(str2, this.f6144s + fMeasureText, this.f6145t, this.f6137l);
        this.f6145t += this.f6143r;
    }

    private static String g(String str, Object... objArr) {
        return objArr == null ? str : String.format(Locale.US, str, objArr);
    }

    private void h(Rect rect, int i10, int i11) {
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / i11, rect.height() / i10)));
        this.f6137l.setTextSize(iMin);
        int i12 = iMin + 8;
        this.f6143r = i12;
        int i13 = this.f6136k;
        if (i13 == 80) {
            this.f6143r = i12 * (-1);
        }
        this.f6141p = rect.left + 10;
        this.f6142q = i13 == 80 ? rect.bottom - 10 : rect.top + 20;
    }

    @Override // R3.b
    public void a(long j10) {
        this.f6146u = j10;
        invalidateSelf();
    }

    public void b(String str, String str2) {
        this.f6133h.put(str, str2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.f6137l.setStyle(Paint.Style.STROKE);
        this.f6137l.setStrokeWidth(2.0f);
        this.f6137l.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f6137l);
        Paint paint = this.f6137l;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f6137l.setColor(this.f6149x);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f6137l);
        this.f6137l.setStyle(style);
        this.f6137l.setStrokeWidth(0.0f);
        this.f6137l.setColor(-1);
        this.f6144s = this.f6141p;
        this.f6145t = this.f6142q;
        String str = this.f6127b;
        if (str != null) {
            d(canvas, "IDs", g("%s, %s", this.f6126a, str));
        } else {
            d(canvas, "ID", this.f6126a);
        }
        d(canvas, "D", g("%dx%d", Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height())));
        if (bounds.height() > 0) {
            c(canvas, "DAR", Float.valueOf(bounds.width() / bounds.height()));
        }
        e(canvas, "I", g("%dx%d", Integer.valueOf(this.f6128c), Integer.valueOf(this.f6129d)), f(this.f6128c, this.f6129d, this.f6132g));
        int i10 = this.f6129d;
        if (i10 > 0) {
            c(canvas, "IAR", Float.valueOf(this.f6128c / i10));
        }
        d(canvas, "I", g("%d KiB", Integer.valueOf(this.f6130e / 1024)));
        String str2 = this.f6131f;
        if (str2 != null) {
            d(canvas, "i format", str2);
        }
        int i11 = this.f6134i;
        if (i11 > 0) {
            d(canvas, "anim", g("f %d, l %d", Integer.valueOf(i11), Integer.valueOf(this.f6135j)));
        }
        q qVar = this.f6132g;
        if (qVar != null) {
            c(canvas, "scale", qVar);
        }
        long j10 = this.f6146u;
        if (j10 >= 0) {
            d(canvas, "t", g("%d ms", Long.valueOf(j10)));
        }
        String str3 = this.f6147v;
        if (str3 != null) {
            e(canvas, "origin", str3, this.f6148w);
        }
        for (Map.Entry entry : this.f6133h.entrySet()) {
            d(canvas, (String) entry.getKey(), (String) entry.getValue());
        }
    }

    int f(int i10, int i11, q qVar) {
        int i12;
        int i13;
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth > 0 && iHeight > 0 && i10 > 0 && i11 > 0) {
            if (qVar != null) {
                Rect rect = this.f6139n;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth;
                rect.bottom = iHeight;
                this.f6138m.reset();
                i12 = i10;
                i13 = i11;
                qVar.getTransform(this.f6138m, this.f6139n, i12, i13, 0.0f, 0.0f);
                RectF rectF = this.f6140o;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i12;
                rectF.bottom = i13;
                this.f6138m.mapRect(rectF);
                int iWidth2 = (int) this.f6140o.width();
                int iHeight2 = (int) this.f6140o.height();
                iWidth = Math.min(iWidth, iWidth2);
                iHeight = Math.min(iHeight, iHeight2);
            } else {
                i12 = i10;
                i13 = i11;
            }
            float f10 = iWidth;
            float f11 = f10 * 0.1f;
            float f12 = f10 * 0.5f;
            float f13 = iHeight;
            float f14 = 0.1f * f13;
            float f15 = f13 * 0.5f;
            int iAbs = Math.abs(i12 - iWidth);
            int iAbs2 = Math.abs(i13 - iHeight);
            float f16 = iAbs;
            if (f16 < f11 && iAbs2 < f14) {
                return -16711936;
            }
            if (f16 < f12 && iAbs2 < f15) {
                return -256;
            }
        }
        return -65536;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void i() {
        this.f6128c = -1;
        this.f6129d = -1;
        this.f6130e = -1;
        this.f6133h = new HashMap();
        this.f6134i = -1;
        this.f6135j = -1;
        this.f6131f = null;
        j(null);
        this.f6146u = -1L;
        this.f6147v = null;
        this.f6148w = -1;
        invalidateSelf();
    }

    public void j(String str) {
        if (str == null) {
            str = "none";
        }
        this.f6126a = str;
        invalidateSelf();
    }

    public void k(int i10, int i11) {
        this.f6128c = i10;
        this.f6129d = i11;
        invalidateSelf();
    }

    public void l(int i10) {
        this.f6130e = i10;
    }

    public void m(q qVar) {
        this.f6132g = qVar;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        h(rect, 9, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
