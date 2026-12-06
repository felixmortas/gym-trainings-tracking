package G6;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f3054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f3055b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f3054a;
            f10 += ((b) cVar).f3055b;
        }
        this.f3054a = cVar;
        this.f3055b = f10;
    }

    @Override // G6.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f3054a.a(rectF) + this.f3055b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3054a.equals(bVar.f3054a) && this.f3055b == bVar.f3055b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3054a, Float.valueOf(this.f3055b)});
    }
}
