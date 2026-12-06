package p182n4;

import com.facebook.imagepipeline.memory.a;

/* JADX INFO: loaded from: classes.dex */
public class A implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static A f32464a;

    private A() {
    }

    public static synchronized A h() {
        try {
            if (f32464a == null) {
                f32464a = new A();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f32464a;
    }

    @Override // p182n4.G
    public void a() {
    }

    @Override // p182n4.G
    public void g() {
    }

    @Override // p182n4.G
    public void b(int i10) {
    }

    @Override // p182n4.G
    public void c(int i10) {
    }

    @Override // p182n4.G
    public void d(int i10) {
    }

    @Override // p182n4.G
    public void e(int i10) {
    }

    @Override // p182n4.G
    public void f(a aVar) {
    }
}
