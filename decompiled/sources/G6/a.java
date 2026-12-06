package G6;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f3053a;

    public a(float f10) {
        this.f3053a = f10;
    }

    @Override // G6.c
    public float a(RectF rectF) {
        return this.f3053a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f3053a == ((a) obj).f3053a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3053a)});
    }
}
