package p323y2;

import A2.v;
import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class g implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f38852b;

    public g(m... mVarArr) {
        if (mVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f38852b = Arrays.asList(mVarArr);
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f38852b.equals(((g) obj).f38852b);
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        return this.f38852b.hashCode();
    }

    @Override // p323y2.m
    public v transform(Context context, v vVar, int i10, int i11) {
        Iterator it = this.f38852b.iterator();
        v vVar2 = vVar;
        while (it.hasNext()) {
            v vVarTransform = ((m) it.next()).transform(context, vVar2, i10, i11);
            if (vVar2 != null && !vVar2.equals(vVar) && !vVar2.equals(vVarTransform)) {
                vVar2.recycle();
            }
            vVar2 = vVarTransform;
        }
        return vVar2;
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        Iterator it = this.f38852b.iterator();
        while (it.hasNext()) {
            ((m) it.next()).updateDiskCacheKey(messageDigest);
        }
    }
}
