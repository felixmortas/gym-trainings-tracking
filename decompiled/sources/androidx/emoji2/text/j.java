package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f13593b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f13592a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f13594c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f13595d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f13596e = 1.0f;

    j(h hVar) {
        L.g.h(hVar, "metadata cannot be null");
        this.f13593b = hVar;
    }

    public final h a() {
        return this.f13593b;
    }

    final int b() {
        return this.f13594c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f13592a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f13592a;
        this.f13596e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f13593b.e();
        this.f13595d = (short) (this.f13593b.e() * this.f13596e);
        short sI = (short) (this.f13593b.i() * this.f13596e);
        this.f13594c = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f13592a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
