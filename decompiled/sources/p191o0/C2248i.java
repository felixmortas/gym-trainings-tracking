package p191o0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: o0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2248i implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f33139a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f33140b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f33141c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f33142d = Collections.EMPTY_LIST;

    public void b(Object obj) {
        synchronized (this.f33139a) {
            try {
                ArrayList arrayList = new ArrayList(this.f33142d);
                arrayList.add(obj);
                this.f33142d = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f33140b.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f33141c);
                    hashSet.add(obj);
                    this.f33141c = Collections.unmodifiableSet(hashSet);
                }
                this.f33140b.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int c(Object obj) {
        int iIntValue;
        synchronized (this.f33139a) {
            try {
                iIntValue = this.f33140b.containsKey(obj) ? ((Integer) this.f33140b.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public Set e() {
        Set set;
        synchronized (this.f33139a) {
            set = this.f33141c;
        }
        return set;
    }

    public void f(Object obj) {
        synchronized (this.f33139a) {
            try {
                Integer num = (Integer) this.f33140b.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f33142d);
                arrayList.remove(obj);
                this.f33142d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f33140b.remove(obj);
                    HashSet hashSet = new HashSet(this.f33141c);
                    hashSet.remove(obj);
                    this.f33141c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f33140b.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.f33139a) {
            it = this.f33142d.iterator();
        }
        return it;
    }
}
