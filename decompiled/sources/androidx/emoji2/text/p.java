package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Paint f13622f;

    public p(h hVar) {
        super(hVar);
    }

    private static Paint c() {
        if (f13622f == null) {
            TextPaint textPaint = new TextPaint();
            f13622f = textPaint;
            textPaint.setColor(f.b().c());
            f13622f.setStyle(Paint.Style.FILL);
        }
        return f13622f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        Canvas canvas2;
        float f11;
        if (f.b().i()) {
            canvas2 = canvas;
            f11 = f10;
            canvas2.drawRect(f11, i12, f10 + b(), i14, c());
        } else {
            canvas2 = canvas;
            f11 = f10;
        }
        a().a(canvas2, f11, i13, paint);
    }
}
