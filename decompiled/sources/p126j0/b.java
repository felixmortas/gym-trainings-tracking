package p126j0;

import I.e;
import I.k;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final c.a f30335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Uri f30336p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    String[] f30337q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    String f30338r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    String[] f30339s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f30340t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Cursor f30341u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    e f30342v;

    public b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.f30335o = new c.a();
        this.f30336p = uri;
        this.f30337q = strArr;
        this.f30338r = str;
        this.f30339s = strArr2;
        this.f30340t = str2;
    }

    @Override // p126j0.a
    public void B() {
        super.B();
        synchronized (this) {
            try {
                e eVar = this.f30342v;
                if (eVar != null) {
                    eVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p126j0.c
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void g(Cursor cursor) {
        if (l()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f30341u;
        this.f30341u = cursor;
        if (m()) {
            super.g(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // p126j0.a
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public Cursor G() {
        synchronized (this) {
            if (F()) {
                throw new k();
            }
            this.f30342v = new e();
        }
        try {
            Cursor cursorA = a.a(j().getContentResolver(), this.f30336p, this.f30337q, this.f30338r, this.f30339s, this.f30340t, this.f30342v);
            if (cursorA != null) {
                try {
                    cursorA.getCount();
                    cursorA.registerContentObserver(this.f30335o);
                } catch (RuntimeException e10) {
                    cursorA.close();
                    throw e10;
                }
            }
            synchronized (this) {
                this.f30342v = null;
            }
            return cursorA;
        } catch (Throwable th) {
            synchronized (this) {
                this.f30342v = null;
                throw th;
            }
        }
    }

    @Override // p126j0.a
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void H(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // p126j0.a, p126j0.c
    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.h(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f30336p);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f30337q));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f30338r);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f30339s));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f30340t);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f30341u);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f30349g);
    }

    @Override // p126j0.c
    protected void r() {
        super.r();
        t();
        Cursor cursor = this.f30341u;
        if (cursor != null && !cursor.isClosed()) {
            this.f30341u.close();
        }
        this.f30341u = null;
    }

    @Override // p126j0.c
    protected void s() {
        Cursor cursor = this.f30341u;
        if (cursor != null) {
            g(cursor);
        }
        if (z() || this.f30341u == null) {
            i();
        }
    }

    @Override // p126j0.c
    protected void t() {
        c();
    }
}
