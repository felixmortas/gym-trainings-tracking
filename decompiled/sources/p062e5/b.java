package p062e5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.penfeizhou.animation.decode.a;
import com.github.penfeizhou.animation.io.e;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27662a;

    public b(p076f5.a aVar) {
        super(aVar);
        this.f27662a = 0;
    }

    public Bitmap a(Canvas canvas, Paint paint, int i10, Bitmap bitmap, p076f5.b bVar) {
        return null;
    }

    @Override // com.github.penfeizhou.animation.decode.a
    public /* bridge */ /* synthetic */ Bitmap draw(Canvas canvas, Paint paint, int i10, Bitmap bitmap, e eVar) {
        android.support.v4.media.session.b.a(eVar);
        return a(canvas, paint, i10, bitmap, null);
    }
}
