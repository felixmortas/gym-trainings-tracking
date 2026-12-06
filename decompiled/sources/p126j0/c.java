package p126j0;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f30343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f30344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f30345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f30346d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f30347e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f30348f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f30349g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f30350h = false;

    public final class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            c.this.p();
        }
    }

    public interface b {
        void a(c cVar, Object obj);
    }

    public c(Context context) {
        this.f30345c = context.getApplicationContext();
    }

    public void A(b bVar) {
        b bVar2 = this.f30344b;
        if (bVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (bVar2 != bVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f30344b = null;
    }

    public void b() {
        this.f30347e = true;
        n();
    }

    public boolean c() {
        return o();
    }

    public void d() {
        this.f30350h = false;
    }

    public String e(Object obj) {
        StringBuilder sb2 = new StringBuilder(64);
        L.b.a(obj, sb2);
        sb2.append("}");
        return sb2.toString();
    }

    public void g(Object obj) {
        b bVar = this.f30344b;
        if (bVar != null) {
            bVar.a(this, obj);
        }
    }

    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f30343a);
        printWriter.print(" mListener=");
        printWriter.println(this.f30344b);
        if (this.f30346d || this.f30349g || this.f30350h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f30346d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f30349g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f30350h);
        }
        if (this.f30347e || this.f30348f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f30347e);
            printWriter.print(" mReset=");
            printWriter.println(this.f30348f);
        }
    }

    public void i() {
        q();
    }

    public Context j() {
        return this.f30345c;
    }

    public boolean k() {
        return this.f30347e;
    }

    public boolean l() {
        return this.f30348f;
    }

    public boolean m() {
        return this.f30346d;
    }

    protected abstract boolean o();

    public void p() {
        if (this.f30346d) {
            i();
        } else {
            this.f30349g = true;
        }
    }

    protected abstract void s();

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        L.b.a(this, sb2);
        sb2.append(" id=");
        sb2.append(this.f30343a);
        sb2.append("}");
        return sb2.toString();
    }

    public void u(int i10, b bVar) {
        if (this.f30344b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f30344b = bVar;
        this.f30343a = i10;
    }

    public void v() {
        r();
        this.f30348f = true;
        this.f30346d = false;
        this.f30347e = false;
        this.f30349g = false;
        this.f30350h = false;
    }

    public void w() {
        if (this.f30350h) {
            p();
        }
    }

    public final void x() {
        this.f30346d = true;
        this.f30348f = false;
        this.f30347e = false;
        s();
    }

    public void y() {
        this.f30346d = false;
        t();
    }

    public boolean z() {
        boolean z10 = this.f30349g;
        this.f30349g = false;
        this.f30350h |= z10;
        return z10;
    }

    public void f() {
    }

    protected void n() {
    }

    protected void q() {
    }

    protected void r() {
    }

    protected void t() {
    }
}
