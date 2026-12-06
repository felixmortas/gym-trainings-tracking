package p279ua;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import p201oa.c;
import p331ya.a;

/* JADX INFO: loaded from: classes2.dex */
final class d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f36257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f36258b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f36260d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Logger f36259c = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36261e = false;

    d(c cVar, c cVar2) {
        this.f36257a = cVar;
        this.f36258b = cVar2;
    }

    private synchronized boolean b() {
        try {
            try {
                a aVar = this.f36260d;
                if (aVar != null) {
                    if (!this.f36261e) {
                        return true;
                    }
                    aVar.p();
                    this.f36260d.close();
                    this.f36260d = null;
                }
                this.f36261e = false;
                a aVarD = this.f36257a.d(this.f36258b);
                if (aVarD != null) {
                    this.f36260d = aVarD;
                    return true;
                }
            } catch (IOException e10) {
                this.f36259c.log(Level.SEVERE, "Error reading from storage", (Throwable) e10);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public synchronized Collection next() {
        if (this.f36257a.isClosed()) {
            return null;
        }
        if (!b()) {
            return null;
        }
        this.f36261e = true;
        a aVar = this.f36260d;
        Objects.requireNonNull(aVar);
        return aVar.S0();
    }

    @Override // java.util.Iterator
    public synchronized boolean hasNext() {
        if (this.f36257a.isClosed()) {
            return false;
        }
        return b();
    }

    @Override // java.util.Iterator
    public synchronized void remove() {
        a aVar = this.f36260d;
        if (aVar != null) {
            try {
                aVar.p();
            } catch (IOException e10) {
                this.f36259c.log(Level.SEVERE, "Error deleting stored item", (Throwable) e10);
            }
        }
    }
}
