package I;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f3517a;

    j(Object obj) {
        this.f3517a = (LocaleList) obj;
    }

    @Override // I.i
    public String a() {
        return this.f3517a.toLanguageTags();
    }

    @Override // I.i
    public Object b() {
        return this.f3517a;
    }

    public boolean equals(Object obj) {
        return this.f3517a.equals(((i) obj).b());
    }

    @Override // I.i
    public Locale get(int i10) {
        return this.f3517a.get(i10);
    }

    public int hashCode() {
        return this.f3517a.hashCode();
    }

    @Override // I.i
    public boolean isEmpty() {
        return this.f3517a.isEmpty();
    }

    @Override // I.i
    public int size() {
        return this.f3517a.size();
    }

    public String toString() {
        return this.f3517a.toString();
    }
}
