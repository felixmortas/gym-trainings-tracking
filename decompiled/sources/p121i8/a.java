package p121i8;

import java.util.Set;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p107h8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W7.a f29598a;

    public a(W7.a _prefs) {
        q.g(_prefs, "_prefs");
        this.f29598a = _prefs;
    }

    @Override // p107h8.a
    public void a(Long l10) {
        this.f29598a.e("OneSignal", "PREFS_OS_IAM_LAST_DISMISSED_TIME", l10);
    }

    @Override // p107h8.a
    public Set b() {
        return this.f29598a.a("OneSignal", "PREFS_OS_DISPLAYED_IAMS", null);
    }

    @Override // p107h8.a
    public void c(Set set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        Set setA = this.f29598a.a("OneSignal", "PREFS_OS_DISPLAYED_IAMS", null);
        Set setA2 = this.f29598a.a("OneSignal", "PREFS_OS_IMPRESSIONED_IAMS", null);
        if (setA != null && !setA.isEmpty()) {
            Set setI0 = AbstractC2399p.I0(setA);
            setI0.removeAll(set);
            this.f29598a.d("OneSignal", "PREFS_OS_DISPLAYED_IAMS", setI0);
        }
        if (setA2 == null || setA2.isEmpty()) {
            return;
        }
        Set setI1 = AbstractC2399p.I0(setA2);
        setI1.removeAll(set);
        this.f29598a.d("OneSignal", "PREFS_OS_IMPRESSIONED_IAMS", setI1);
    }

    @Override // p107h8.a
    public void d(Set set) {
        this.f29598a.d("OneSignal", "PREFS_OS_PAGE_IMPRESSIONED_IAMS", set);
    }

    @Override // p107h8.a
    public void e(Set set) {
        this.f29598a.d("OneSignal", "PREFS_OS_IMPRESSIONED_IAMS", set);
    }

    @Override // p107h8.a
    public void f(Set set) {
        this.f29598a.d("OneSignal", "PREFS_OS_CLICKED_CLICK_IDS_IAMS", set);
    }

    @Override // p107h8.a
    public void g(Set set) {
        this.f29598a.d("OneSignal", "PREFS_OS_DISPLAYED_IAMS", set);
    }

    @Override // p107h8.a
    public void h(Set set) {
        Set setA;
        if (set == null || set.isEmpty() || (setA = this.f29598a.a("OneSignal", "PREFS_OS_CLICKED_CLICK_IDS_IAMS", null)) == null || setA.isEmpty()) {
            return;
        }
        Set setI0 = AbstractC2399p.I0(setA);
        setI0.removeAll(set);
        this.f29598a.d("OneSignal", "PREFS_OS_CLICKED_CLICK_IDS_IAMS", setI0);
    }

    @Override // p107h8.a
    public Long i() {
        return this.f29598a.g("OneSignal", "PREFS_OS_IAM_LAST_DISMISSED_TIME", null);
    }
}
