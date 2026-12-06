package Fc;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f2991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f2992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class f2993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f2994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f2995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f2996f;

    public o(Method method, Class cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f2991a = method;
        this.f2992b = threadMode;
        this.f2993c = cls;
        this.f2994d = i10;
        this.f2995e = z10;
    }

    private synchronized void a() {
        if (this.f2996f == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f2991a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f2991a.getName());
            sb2.append('(');
            sb2.append(this.f2993c.getName());
            this.f2996f = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        a();
        o oVar = (o) obj;
        oVar.a();
        return this.f2996f.equals(oVar.f2996f);
    }

    public int hashCode() {
        return this.f2991a.hashCode();
    }
}
