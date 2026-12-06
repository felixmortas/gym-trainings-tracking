package p105h6;

import Q5.f;
import Q5.h;
import S5.AbstractC0905q;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.InvocationTargetException;
import p145k6.a;
import p145k6.c;
import p145k6.d;

/* JADX INFO: loaded from: classes2.dex */
public final class C implements a {
    @Override // p145k6.a
    public final h a(f fVar, LocationRequest locationRequest, c cVar) {
        AbstractC0905q.m(Looper.myLooper(), "Calling thread must be a prepared Looper thread.");
        return fVar.f(new y(this, fVar, locationRequest, cVar));
    }

    @Override // p145k6.a
    public final Location b(f fVar) {
        String str;
        m mVarA = d.a(fVar);
        Context contextI = fVar.i();
        if (Build.VERSION.SDK_INT < 30 || contextI == null) {
            str = null;
        } else {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(contextI, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                str = null;
            }
        }
        try {
            return mVarA.q0(str);
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p145k6.a
    public final h c(f fVar, c cVar) {
        return fVar.f(new z(this, fVar, cVar));
    }
}
