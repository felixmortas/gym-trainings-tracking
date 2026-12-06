package p230r0;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import p152l0.InterfaceC2204k;

/* JADX INFO: loaded from: classes.dex */
public interface g extends InterfaceC2204k {

    public interface a {
        g a();
    }

    long a(k kVar);

    void close();

    default Map d() {
        return Collections.EMPTY_MAP;
    }

    Uri l();

    void m(C c10);
}
