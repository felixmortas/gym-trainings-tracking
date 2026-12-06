package P3;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5727a = new ArrayList(2);

    private synchronized void c(String str, Throwable th) {
        Log.e("FdingControllerListener", str, th);
    }

    public synchronized void a(d dVar) {
        this.f5727a.add(dVar);
    }

    public synchronized void b() {
        this.f5727a.clear();
    }

    @Override // P3.d
    public synchronized void onFailure(String str, Throwable th) {
        int size = this.f5727a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d dVar = (d) this.f5727a.get(i10);
                if (dVar != null) {
                    dVar.onFailure(str, th);
                }
            } catch (Exception e10) {
                c("InternalListener exception in onFailure", e10);
            }
        }
    }

    @Override // P3.d
    public synchronized void onFinalImageSet(String str, Object obj, Animatable animatable) {
        int size = this.f5727a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d dVar = (d) this.f5727a.get(i10);
                if (dVar != null) {
                    dVar.onFinalImageSet(str, obj, animatable);
                }
            } catch (Exception e10) {
                c("InternalListener exception in onFinalImageSet", e10);
            }
        }
    }

    @Override // P3.d
    public void onIntermediateImageFailed(String str, Throwable th) {
        int size = this.f5727a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d dVar = (d) this.f5727a.get(i10);
                if (dVar != null) {
                    dVar.onIntermediateImageFailed(str, th);
                }
            } catch (Exception e10) {
                c("InternalListener exception in onIntermediateImageFailed", e10);
            }
        }
    }

    @Override // P3.d
    public void onIntermediateImageSet(String str, Object obj) {
        int size = this.f5727a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d dVar = (d) this.f5727a.get(i10);
                if (dVar != null) {
                    dVar.onIntermediateImageSet(str, obj);
                }
            } catch (Exception e10) {
                c("InternalListener exception in onIntermediateImageSet", e10);
            }
        }
    }

    @Override // P3.d
    public synchronized void onRelease(String str) {
        int size = this.f5727a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d dVar = (d) this.f5727a.get(i10);
                if (dVar != null) {
                    dVar.onRelease(str);
                }
            } catch (Exception e10) {
                c("InternalListener exception in onRelease", e10);
            }
        }
    }

    @Override // P3.d
    public synchronized void onSubmit(String str, Object obj) {
        int size = this.f5727a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                d dVar = (d) this.f5727a.get(i10);
                if (dVar != null) {
                    dVar.onSubmit(str, obj);
                }
            } catch (Exception e10) {
                c("InternalListener exception in onSubmit", e10);
            }
        }
    }
}
