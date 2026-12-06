package W3;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public class d extends W3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f8920d = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f8921c = new ArrayList(2);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // W3.a, W3.b
    public void a(String id, Object obj, b.a aVar) {
        q.g(id, "id");
        int size = this.f8921c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f8921c.get(i10)).a(id, obj, aVar);
                    H h10 = H.f36859a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onSubmit", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // W3.a, W3.b
    public void b(String id, Object obj, b.a aVar) {
        q.g(id, "id");
        int size = this.f8921c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f8921c.get(i10)).b(id, obj, aVar);
                    H h10 = H.f36859a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFinalImageSet", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // W3.a, W3.b
    public void d(String id) {
        q.g(id, "id");
        int size = this.f8921c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f8921c.get(i10)).d(id);
                    H h10 = H.f36859a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageFailed", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // W3.a, W3.b
    public void i(String id, Throwable th, b.a aVar) {
        q.g(id, "id");
        int size = this.f8921c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f8921c.get(i10)).i(id, th, aVar);
                    H h10 = H.f36859a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFailure", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // W3.a, W3.b
    public void k(String id, b.a aVar) {
        q.g(id, "id");
        int size = this.f8921c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f8921c.get(i10)).k(id, aVar);
                    H h10 = H.f36859a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onRelease", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    public final synchronized void o(b listener) {
        q.g(listener, "listener");
        this.f8921c.add(listener);
    }

    @Override // W3.a, W3.b
    public void onIntermediateImageSet(String id, Object obj) {
        q.g(id, "id");
        int size = this.f8921c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f8921c.get(i10)).onIntermediateImageSet(id, obj);
                    H h10 = H.f36859a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageSet", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    public final synchronized void v(b listener) {
        q.g(listener, "listener");
        this.f8921c.remove(listener);
    }
}
