package p182n4;

import android.util.SparseArray;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SparseArray f32520a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f32521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f32522c;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f32523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f32524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        LinkedList f32525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f32526d;

        public String toString() {
            return "LinkedEntry(key: " + this.f32524b + ")";
        }

        private a(a aVar, int i10, LinkedList linkedList, a aVar2) {
            this.f32523a = aVar;
            this.f32524b = i10;
            this.f32525c = linkedList;
            this.f32526d = aVar2;
        }
    }

    private void b(a aVar) {
        if (aVar == null || !aVar.f32525c.isEmpty()) {
            return;
        }
        d(aVar);
        this.f32520a.remove(aVar.f32524b);
    }

    private void c(a aVar) {
        if (this.f32521b == aVar) {
            return;
        }
        d(aVar);
        a aVar2 = this.f32521b;
        if (aVar2 == null) {
            this.f32521b = aVar;
            this.f32522c = aVar;
        } else {
            aVar.f32526d = aVar2;
            aVar2.f32523a = aVar;
            this.f32521b = aVar;
        }
    }

    private synchronized void d(a aVar) {
        try {
            a aVar2 = aVar.f32523a;
            a aVar3 = aVar.f32526d;
            if (aVar2 != null) {
                aVar2.f32526d = aVar3;
            }
            if (aVar3 != null) {
                aVar3.f32523a = aVar2;
            }
            aVar.f32523a = null;
            aVar.f32526d = null;
            if (aVar == this.f32521b) {
                this.f32521b = aVar3;
            }
            if (aVar == this.f32522c) {
                this.f32522c = aVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Object a(int i10) {
        a aVar = (a) this.f32520a.get(i10);
        if (aVar == null) {
            return null;
        }
        Object objPollFirst = aVar.f32525c.pollFirst();
        c(aVar);
        return objPollFirst;
    }

    public synchronized void e(int i10, Object obj) {
        try {
            a aVar = (a) this.f32520a.get(i10);
            if (aVar == null) {
                a aVar2 = new a(null, i10, new LinkedList(), null);
                this.f32520a.put(i10, aVar2);
                aVar = aVar2;
            }
            aVar.f32525c.addLast(obj);
            c(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Object f() {
        a aVar = this.f32522c;
        if (aVar == null) {
            return null;
        }
        Object objPollLast = aVar.f32525c.pollLast();
        b(aVar);
        return objPollLast;
    }
}
