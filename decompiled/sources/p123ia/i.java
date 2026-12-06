package p123ia;

import android.support.v4.media.session.b;
import com.facebook.hermes.intl.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import p109ha.a;

/* JADX INFO: loaded from: classes2.dex */
abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f29624a = Logger.getLogger(i.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f29625b;

    static {
        AtomicReference atomicReference = new AtomicReference();
        e eVarA = a(atomicReference);
        if (Boolean.getBoolean("io.opentelemetry.context.enableStrictContext")) {
            eVarA = k.v(eVarA);
        }
        Iterator it = g.a().iterator();
        while (it.hasNext()) {
            eVarA = (e) ((Function) it.next()).apply(eVarA);
        }
        f29625b = eVarA;
        g.b();
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            f29624a.log(Level.WARNING, "ContextStorageProvider initialized failed. Using default", th);
        }
    }

    static e a(AtomicReference atomicReference) {
        String property = System.getProperty("io.opentelemetry.context.contextStorageProvider", "");
        if (Constants.COLLATION_DEFAULT.equals(property)) {
            return e.i();
        }
        a aVarB = a.b(i.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        Iterator it = aVarB.a(f.class).iterator();
        if (it.hasNext()) {
            b.a(it.next());
            throw null;
        }
        if (arrayList.isEmpty()) {
            return e.i();
        }
        if (property.isEmpty()) {
            if (arrayList.size() == 1) {
                b.a(arrayList.get(0));
                throw null;
            }
            atomicReference.set(new IllegalStateException("Found multiple ContextStorageProvider. Set the io.opentelemetry.context.contextStorageProvider property to the fully qualified class name of the provider to use. Falling back to default ContextStorage. Found providers: " + arrayList));
            return e.i();
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            b.a(it2.next());
            throw null;
        }
        atomicReference.set(new IllegalStateException("io.opentelemetry.context.contextStorageProvider property set but no matching class could be found, requested: " + property + " but found providers: " + arrayList));
        return e.i();
    }

    static e b() {
        return f29625b;
    }
}
