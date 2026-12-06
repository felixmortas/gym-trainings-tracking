package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FrameMetricsAggregator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f12683a;

    private static class a extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static HandlerThread f12684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Handler f12685f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SparseIntArray[] f12687b = new SparseIntArray[9];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList f12688c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f12689d = new WindowOnFrameMetricsAvailableListenerC0231a();

        /* JADX INFO: renamed from: androidx.core.app.FrameMetricsAggregator$a$a, reason: collision with other inner class name */
        class WindowOnFrameMetricsAvailableListenerC0231a implements Window.OnFrameMetricsAvailableListener {
            WindowOnFrameMetricsAvailableListenerC0231a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                a aVar = a.this;
                if ((aVar.f12686a & 1) != 0) {
                    aVar.f(aVar.f12687b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f12686a & 2) != 0) {
                    aVar2.f(aVar2.f12687b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f12686a & 4) != 0) {
                    aVar3.f(aVar3.f12687b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f12686a & 8) != 0) {
                    aVar4.f(aVar4.f12687b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f12686a & 16) != 0) {
                    aVar5.f(aVar5.f12687b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f12686a & 64) != 0) {
                    aVar6.f(aVar6.f12687b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f12686a & 32) != 0) {
                    aVar7.f(aVar7.f12687b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f12686a & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
                    aVar8.f(aVar8.f12687b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f12686a & 256) != 0) {
                    aVar9.f(aVar9.f12687b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i10) {
            this.f12686a = i10;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public void a(Activity activity) {
            if (f12684e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f12684e = handlerThread;
                handlerThread.start();
                f12685f = new Handler(f12684e.getLooper());
            }
            for (int i10 = 0; i10 <= 8; i10++) {
                SparseIntArray[] sparseIntArrayArr = this.f12687b;
                if (sparseIntArrayArr[i10] == null && (this.f12686a & (1 << i10)) != 0) {
                    sparseIntArrayArr[i10] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f12689d, f12685f);
            this.f12688c.add(new WeakReference(activity));
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public SparseIntArray[] b() {
            return this.f12687b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public SparseIntArray[] c(Activity activity) {
            for (WeakReference weakReference : this.f12688c) {
                if (weakReference.get() == activity) {
                    this.f12688c.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f12689d);
            return this.f12687b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public SparseIntArray[] d() {
            SparseIntArray[] sparseIntArrayArr = this.f12687b;
            this.f12687b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public SparseIntArray[] e() {
            for (int size = this.f12688c.size() - 1; size >= 0; size--) {
                WeakReference weakReference = (WeakReference) this.f12688c.get(size);
                Activity activity = (Activity) weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.f12689d);
                    this.f12688c.remove(size);
                }
            }
            return this.f12687b;
        }

        void f(SparseIntArray sparseIntArray, long j10) {
            if (sparseIntArray != null) {
                int i10 = (int) ((500000 + j10) / 1000000);
                if (j10 >= 0) {
                    sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
                }
            }
        }
    }

    private static class b {
        b() {
        }

        public abstract void a(Activity activity);

        public abstract SparseIntArray[] b();

        public abstract SparseIntArray[] c(Activity activity);

        public abstract SparseIntArray[] d();

        public abstract SparseIntArray[] e();
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    public void a(Activity activity) {
        this.f12683a.a(activity);
    }

    public SparseIntArray[] b() {
        return this.f12683a.b();
    }

    public SparseIntArray[] c(Activity activity) {
        return this.f12683a.c(activity);
    }

    public SparseIntArray[] d() {
        return this.f12683a.d();
    }

    public SparseIntArray[] e() {
        return this.f12683a.e();
    }

    public FrameMetricsAggregator(int i10) {
        this.f12683a = new a(i10);
    }
}
