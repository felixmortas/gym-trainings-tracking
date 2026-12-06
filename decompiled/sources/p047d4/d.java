package p047d4;

import android.graphics.Bitmap;
import p337z3.g;

/* JADX INFO: loaded from: classes.dex */
public class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f27456a;

    private d() {
    }

    public static d a() {
        if (f27456a == null) {
            f27456a = new d();
        }
        return f27456a;
    }

    @Override // p337z3.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void release(Bitmap bitmap) {
        bitmap.recycle();
    }
}
