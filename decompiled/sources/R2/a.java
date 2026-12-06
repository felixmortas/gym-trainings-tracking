package R2;

import S2.l;
import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p323y2.f;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f6365c;

    private a(int i10, f fVar) {
        this.f6364b = i10;
        this.f6365c = fVar;
    }

    public static f a(Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f6364b == aVar.f6364b && this.f6365c.equals(aVar.f6365c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        return l.p(this.f6365c, this.f6364b);
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f6365c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f6364b).array());
    }
}
