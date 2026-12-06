package androidx.loader.app;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC1211o;
import androidx.lifecycle.O;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p126j0.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    public interface InterfaceC0265a {
        void a(c cVar, Object obj);

        c b(int i10, Bundle bundle);

        void c(c cVar);
    }

    public static a b(InterfaceC1211o interfaceC1211o) {
        return new b(interfaceC1211o, ((O) interfaceC1211o).getViewModelStore());
    }

    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract c c(int i10, Bundle bundle, InterfaceC0265a interfaceC0265a);

    public abstract void d();
}
