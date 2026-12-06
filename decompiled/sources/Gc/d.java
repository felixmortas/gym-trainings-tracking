package Gc;

import Fc.f;
import Fc.h;
import Fc.l;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class d implements h {
    @Override // Fc.h
    public l a(Fc.c cVar) {
        return new f(cVar, Looper.getMainLooper(), 10);
    }

    @Override // Fc.h
    public boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
