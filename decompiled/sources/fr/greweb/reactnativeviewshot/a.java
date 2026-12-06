package fr.greweb.reactnativeviewshot;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import com.facebook.react.uimanager.NativeViewHierarchyManager;
import com.facebook.react.uimanager.UIBlock;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes2.dex */
public class a implements UIBlock, com.facebook.react.fabric.interop.UIBlock {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f28193o = "a";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static byte[] f28194p = new byte[65536];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f28195q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Set f28196r = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f28200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f28201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f28202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f28203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f28204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Promise f28205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Boolean f28206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ReactApplicationContext f28207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f28208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Activity f28209m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Executor f28210n;

    /* JADX INFO: renamed from: fr.greweb.reactnativeviewshot.a$a, reason: collision with other inner class name */
    class RunnableC0542a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f28211a;

        RunnableC0542a(View view) {
            this.f28211a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g gVar = new g(a.f28194p);
                gVar.j(a.y(this.f28211a));
                a.f28194p = gVar.i();
                if ("tmpfile".equals(a.this.f28204h) && -1 == a.this.f28199c) {
                    a.this.D(this.f28211a);
                    return;
                }
                if ("tmpfile".equals(a.this.f28204h) && -1 != a.this.f28199c) {
                    a.this.E(this.f28211a);
                    return;
                }
                if (!"base64".equals(a.this.f28204h) && !"zip-base64".equals(a.this.f28204h)) {
                    if ("data-uri".equals(a.this.f28204h)) {
                        a.this.C(this.f28211a);
                        return;
                    }
                    return;
                }
                a.this.B(this.f28211a);
            } catch (Throwable th) {
                Log.e(a.f28193o, "Failed to capture view snapshot", th);
                String message = th.getMessage() != null ? th.getMessage() : th.toString();
                a.this.f28205i.reject("E_UNABLE_TO_SNAPSHOT", "Failed to capture view snapshot: " + message, th);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicInteger f28213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f28214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f28215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f28216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AtomicReference f28217e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f28218f;

        b(AtomicInteger atomicInteger, CountDownLatch countDownLatch, e eVar, AtomicBoolean atomicBoolean, AtomicReference atomicReference, AtomicBoolean atomicBoolean2) {
            this.f28213a = atomicInteger;
            this.f28214b = countDownLatch;
            this.f28215c = eVar;
            this.f28216d = atomicBoolean;
            this.f28217e = atomicReference;
            this.f28218f = atomicBoolean2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f28213a.compareAndSet(0, 1)) {
                this.f28214b.countDown();
                return;
            }
            try {
                this.f28215c.a(this.f28216d);
                this.f28213a.set(2);
                this.f28218f.set(true);
                this.f28214b.countDown();
            } catch (Throwable th) {
                try {
                    this.f28217e.set(th);
                } finally {
                    this.f28213a.set(2);
                    this.f28218f.set(true);
                    this.f28214b.countDown();
                }
            }
        }
    }

    class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f28219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicReference f28220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicReference f28221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AtomicReference f28222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AtomicReference f28223e;

        c(View view, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, AtomicReference atomicReference4) {
            this.f28219a = view;
            this.f28220b = atomicReference;
            this.f28221c = atomicReference2;
            this.f28222d = atomicReference3;
            this.f28223e = atomicReference4;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x003a  */
        /* JADX WARN: Code duplicated, block: B:29:0x008a  */
        @Override // fr.greweb.reactnativeviewshot.a.e
        public void a(AtomicBoolean atomicBoolean) throws Throwable {
            Bitmap bitmapV;
            Bitmap bitmap;
            ScrollView scrollView;
            int height;
            Bitmap bitmap2;
            try {
                if (atomicBoolean.get()) {
                    atomicBoolean.get();
                    return;
                }
                int width = this.f28219a.getWidth();
                int height2 = this.f28219a.getHeight();
                if (width <= 0 || height2 <= 0) {
                    throw new RuntimeException("Impossible to snapshot the view: view is invalid");
                }
                ArrayList arrayList = new ArrayList();
                if (a.this.f28206j.booleanValue()) {
                    View view = this.f28219a;
                    if (view instanceof ScrollView) {
                        scrollView = (ScrollView) view;
                    } else {
                        scrollView = null;
                    }
                } else {
                    scrollView = null;
                }
                if (a.this.f28206j.booleanValue() && scrollView == null) {
                    Log.w(a.f28193o, "snapshotContentContainer requested but ref is not a ScrollView (got " + this.f28219a.getClass().getName() + "); capturing the visible bounds instead.");
                }
                if (scrollView != null) {
                    height = 0;
                    for (int i10 = 0; i10 < scrollView.getChildCount(); i10++) {
                        height += scrollView.getChildAt(i10).getHeight();
                    }
                    if (height <= 0) {
                        height = height2;
                    }
                } else {
                    height = height2;
                }
                this.f28220b.set(new Point(width, height));
                bitmapV = a.v(width, height);
                try {
                    this.f28221c.set(bitmapV);
                    this.f28222d.set(bitmapV);
                    Canvas canvas = new Canvas(bitmapV);
                    this.f28223e.set(canvas);
                    ViewGroup.LayoutParams layoutParams = scrollView != null ? scrollView.getLayoutParams() : null;
                    int i11 = layoutParams != null ? layoutParams.width : 0;
                    int i12 = layoutParams != null ? layoutParams.height : 0;
                    int scrollX = scrollView != null ? scrollView.getScrollX() : 0;
                    int scrollY = scrollView != null ? scrollView.getScrollY() : 0;
                    if (scrollView != null) {
                        if (layoutParams != null) {
                            try {
                                layoutParams.width = width;
                                layoutParams.height = height;
                                scrollView.setLayoutParams(layoutParams);
                            } catch (Throwable th) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((View) it.next()).setLayerType(0, null);
                                }
                                if (scrollView != null) {
                                    if (layoutParams != null) {
                                        layoutParams.width = i11;
                                        layoutParams.height = i12;
                                        scrollView.setLayoutParams(layoutParams);
                                    }
                                    a.t(scrollView, width, height2);
                                    scrollView.scrollTo(scrollX, scrollY);
                                }
                                throw th;
                            }
                        }
                        scrollView.scrollTo(0, 0);
                        a.t(scrollView, width, height);
                    }
                    a.x(this.f28219a, arrayList);
                    this.f28219a.draw(canvas);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((View) it2.next()).setLayerType(0, null);
                    }
                    if (scrollView != null) {
                        if (layoutParams != null) {
                            layoutParams.width = i11;
                            layoutParams.height = i12;
                            scrollView.setLayoutParams(layoutParams);
                        }
                        a.t(scrollView, width, height2);
                        scrollView.scrollTo(scrollX, scrollY);
                    }
                    if (!atomicBoolean.get() || bitmapV == null || (bitmap2 = (Bitmap) this.f28222d.getAndSet(null)) == null) {
                        return;
                    }
                    a.z(bitmap2);
                } catch (Throwable th2) {
                    th = th2;
                    if (atomicBoolean.get() && bitmapV != null && (bitmap = (Bitmap) this.f28222d.getAndSet(null)) != null) {
                        a.z(bitmap);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bitmapV = null;
            }
        }
    }

    class d implements PixelCopy.OnPixelCopyFinishedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Canvas f28225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f28226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f28227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Bitmap f28228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Paint f28229e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f28230f;

        d(Canvas canvas, View view, View view2, Bitmap bitmap, Paint paint, CountDownLatch countDownLatch) {
            this.f28225a = canvas;
            this.f28226b = view;
            this.f28227c = view2;
            this.f28228d = bitmap;
            this.f28229e = paint;
            this.f28230f = countDownLatch;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i10) {
            int iSave = this.f28225a.save();
            a.this.o(this.f28225a, this.f28226b, this.f28227c);
            this.f28225a.drawBitmap(this.f28228d, 0.0f, 0.0f, this.f28229e);
            this.f28225a.restoreToCount(iSave);
            a.z(this.f28228d);
            this.f28230f.countDown();
        }
    }

    private interface e {
        void a(AtomicBoolean atomicBoolean);
    }

    public @interface f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Bitmap.CompressFormat[] f28232a = {Bitmap.CompressFormat.JPEG, Bitmap.CompressFormat.PNG, Bitmap.CompressFormat.WEBP};
    }

    public static class g extends ByteArrayOutputStream {
        public g(byte[] bArr) {
            super(0);
            ((ByteArrayOutputStream) this).buf = bArr;
        }

        protected static int d(int i10) {
            if (i10 < 0) {
                throw new OutOfMemoryError();
            }
            if (i10 > 2147483639) {
                return ViewDefaults.NUMBER_OF_LINES;
            }
            return 2147483639;
        }

        public ByteBuffer a(int i10) {
            if (((ByteArrayOutputStream) this).buf.length < i10) {
                b(i10);
            }
            return ByteBuffer.wrap(((ByteArrayOutputStream) this).buf);
        }

        protected void b(int i10) {
            int length = ((ByteArrayOutputStream) this).buf.length << 1;
            if (length - i10 < 0) {
                length = i10;
            }
            if (length - 2147483639 > 0) {
                length = d(i10);
            }
            ((ByteArrayOutputStream) this).buf = Arrays.copyOf(((ByteArrayOutputStream) this).buf, length);
        }

        public byte[] i() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public void j(int i10) {
            ((ByteArrayOutputStream) this).count = i10;
        }
    }

    static final class h extends RuntimeException {
        h(String str) {
            super(str);
        }
    }

    public a(int i10, String str, int i11, double d10, Integer num, Integer num2, File file, String str2, Boolean bool, ReactApplicationContext reactApplicationContext, Activity activity, boolean z10, Promise promise, Executor executor) {
        this.f28197a = i10;
        this.f28198b = str;
        this.f28199c = i11;
        this.f28200d = d10;
        this.f28201e = num;
        this.f28202f = num2;
        this.f28203g = file;
        this.f28204h = str2;
        this.f28206j = bool;
        this.f28207k = reactApplicationContext;
        this.f28209m = activity;
        this.f28208l = z10;
        this.f28205i = promise;
        this.f28210n = executor;
    }

    private static void A(e eVar, AtomicBoolean atomicBoolean) {
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                eVar.a(atomicBoolean2);
                return;
            } finally {
                atomicBoolean.set(true);
            }
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicReference atomicReference = new AtomicReference();
        Handler handler = new Handler(Looper.getMainLooper());
        CountDownLatch countDownLatch = new CountDownLatch(1);
        b bVar = new b(atomicInteger, countDownLatch, eVar, atomicBoolean2, atomicReference, atomicBoolean);
        if (!handler.post(bVar)) {
            atomicBoolean.set(true);
            throw new RuntimeException("Failed to post task to UI thread (looper exiting?)");
        }
        long jNanoTime = System.nanoTime() + TimeUnit.SECONDS.toNanos(5L);
        boolean z10 = false;
        while (true) {
            try {
                long jNanoTime2 = jNanoTime - System.nanoTime();
                if (jNanoTime2 <= 0) {
                    atomicBoolean2.set(true);
                    handler.removeCallbacks(bVar);
                    if (atomicInteger.compareAndSet(0, 2)) {
                        atomicBoolean.set(true);
                    }
                    Log.e(f28193o, "Timed out waiting for UI thread after 5s");
                    throw new h("Timed out waiting for UI thread after 5s");
                }
                try {
                    if (countDownLatch.await(jNanoTime2, TimeUnit.NANOSECONDS)) {
                        Throwable th = (Throwable) atomicReference.get();
                        if (th == null) {
                            if (z10) {
                                Thread.currentThread().interrupt();
                                return;
                            }
                            return;
                        } else {
                            if (th instanceof RuntimeException) {
                                throw ((RuntimeException) th);
                            }
                            if (!(th instanceof Error)) {
                                throw new RuntimeException(th);
                            }
                            throw ((Error) th);
                        }
                    }
                } catch (InterruptedException unused) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(View view) throws IOException {
        String str;
        boolean z10 = -1 == this.f28199c;
        boolean zEquals = "zip-base64".equals(this.f28204h);
        g gVar = new g(f28194p);
        Point pointP = p(view, gVar);
        f28194p = gVar.i();
        int size = gVar.size();
        String str2 = String.format(Locale.US, "%d:%d|", Integer.valueOf(pointP.x), Integer.valueOf(pointP.y));
        if (!z10) {
            str2 = "";
        }
        if (zEquals) {
            Deflater deflater = new Deflater();
            deflater.setInput(f28194p, 0, size);
            deflater.finish();
            g gVar2 = new g(new byte[32]);
            byte[] bArr = new byte[1024];
            while (!deflater.finished()) {
                gVar2.write(bArr, 0, deflater.deflate(bArr));
            }
            str = str2 + Base64.encodeToString(gVar2.i(), 0, gVar2.size(), 2);
        } else {
            str = str2 + Base64.encodeToString(f28194p, 0, size, 2);
        }
        this.f28205i.resolve(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(View view) throws IOException {
        g gVar = new g(f28194p);
        p(view, gVar);
        f28194p = gVar.i();
        String strEncodeToString = Base64.encodeToString(f28194p, 0, gVar.size(), 2);
        String str = "jpg".equals(this.f28198b) ? "jpeg" : this.f28198b;
        this.f28205i.resolve("data:image/" + str + ";base64," + strEncodeToString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(View view) throws IOException {
        String string = Uri.fromFile(this.f28203g).toString();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f28203g);
        g gVar = new g(f28194p);
        Point pointP = p(view, gVar);
        f28194p = gVar.i();
        int size = gVar.size();
        fileOutputStream.write(String.format(Locale.US, "%d:%d|", Integer.valueOf(pointP.x), Integer.valueOf(pointP.y)).getBytes(Charset.forName("US-ASCII")));
        fileOutputStream.write(f28194p, 0, size);
        fileOutputStream.close();
        this.f28205i.resolve(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(View view) throws IOException {
        p(view, new FileOutputStream(this.f28203g));
        this.f28205i.resolve(Uri.fromFile(this.f28203g).toString());
    }

    static List F(View view, View view2) {
        LinkedList linkedList = new LinkedList();
        if (view != view2) {
            while (view != null && view != view2) {
                linkedList.add(view);
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
        }
        return linkedList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Matrix o(Canvas canvas, View view, View view2) {
        Matrix matrix = new Matrix();
        LinkedList<View> linkedList = new LinkedList(F(view2, view));
        if (!linkedList.isEmpty()) {
            Collections.reverse(linkedList);
            for (View view3 : linkedList) {
                canvas.save();
                int paddingTop = 0;
                float left = view3.getLeft() + (view3 != view2 ? view3.getPaddingLeft() : 0) + view3.getTranslationX();
                int top = view3.getTop();
                if (view3 != view2) {
                    paddingTop = view3.getPaddingTop();
                }
                float translationY = top + paddingTop + view3.getTranslationY();
                canvas.translate(left, translationY);
                canvas.rotate(view3.getRotation(), view3.getPivotX(), view3.getPivotY());
                canvas.scale(view3.getScaleX(), view3.getScaleY());
                matrix.postTranslate(left, translationY);
                matrix.postRotate(view3.getRotation(), view3.getPivotX(), view3.getPivotY());
                matrix.postScale(view3.getScaleX(), view3.getScaleY());
            }
        }
        return matrix;
    }

    private Point p(View view, OutputStream outputStream) throws IOException {
        try {
            return q(view, outputStream);
        } finally {
            outputStream.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b7  */
    private Point q(View view, OutputStream outputStream) throws Throwable {
        AtomicReference atomicReference;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        Bitmap bitmap5;
        Paint paint;
        int i10;
        int i11;
        SurfaceView surfaceView;
        AtomicReference atomicReference2 = new AtomicReference();
        AtomicReference atomicReference3 = new AtomicReference();
        AtomicReference atomicReference4 = new AtomicReference();
        AtomicReference atomicReference5 = new AtomicReference();
        boolean z10 = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            Paint paint2 = new Paint();
            int i12 = 1;
            paint2.setAntiAlias(true);
            paint2.setFilterBitmap(true);
            paint2.setDither(true);
            try {
                atomicReference = atomicReference5;
                try {
                    A(new c(view, atomicReference4, atomicReference2, atomicReference5, atomicReference3), atomicBoolean);
                    bitmap2 = (Bitmap) atomicReference2.get();
                    try {
                        Canvas canvas = (Canvas) atomicReference3.get();
                        Point point = (Point) atomicReference4.get();
                        if (bitmap2 == null || canvas == null || point == null) {
                            throw new RuntimeException("Impossible to snapshot the view: capture aborted");
                        }
                        int i13 = point.x;
                        int i14 = point.y;
                        for (View view2 : u(view)) {
                            if (!(view2 instanceof TextureView)) {
                                if ((view2 instanceof SurfaceView) && this.f28208l) {
                                    SurfaceView surfaceView2 = (SurfaceView) view2;
                                    paint = paint2;
                                    CountDownLatch countDownLatch = new CountDownLatch(i12);
                                    Bitmap bitmapW = w(view2.getWidth(), view2.getHeight());
                                    i10 = i14;
                                    try {
                                        i11 = i13;
                                        surfaceView = surfaceView2;
                                        try {
                                            PixelCopy.request(surfaceView, bitmapW, new d(canvas, view, view2, bitmapW, paint, countDownLatch), new Handler(Looper.getMainLooper()));
                                            countDownLatch.await(5L, TimeUnit.SECONDS);
                                        } catch (Exception e10) {
                                            e = e10;
                                            Log.e(f28193o, "Cannot PixelCopy for " + surfaceView, e);
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        i11 = i13;
                                        surfaceView = surfaceView2;
                                    }
                                }
                                paint2 = paint;
                                i13 = i11;
                                i14 = i10;
                                z10 = false;
                                i12 = 1;
                            } else if (view2.getVisibility() == 0) {
                                TextureView textureView = (TextureView) view2;
                                textureView.setOpaque(z10);
                                Bitmap bitmap6 = textureView.getBitmap(w(view2.getWidth(), view2.getHeight()));
                                int iSave = canvas.save();
                                o(canvas, view, view2);
                                canvas.drawBitmap(bitmap6, 0.0f, 0.0f, paint2);
                                canvas.restoreToCount(iSave);
                                z(bitmap6);
                            }
                            i11 = i13;
                            i10 = i14;
                            paint = paint2;
                            paint2 = paint;
                            i13 = i11;
                            i14 = i10;
                            z10 = false;
                            i12 = 1;
                        }
                        int i15 = i13;
                        int i16 = i14;
                        Integer num = this.f28201e;
                        if (num == null || this.f28202f == null || (num.intValue() == i15 && this.f28202f.intValue() == i16)) {
                            bitmap4 = bitmap2;
                        } else {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, this.f28201e.intValue(), this.f28202f.intValue(), true);
                            Bitmap bitmap7 = (Bitmap) atomicReference.getAndSet(null);
                            if (bitmap7 != null) {
                                z(bitmap7);
                            }
                            bitmap4 = bitmapCreateScaledBitmap;
                        }
                        try {
                            int i17 = this.f28199c;
                            if (-1 == i17 && (outputStream instanceof g)) {
                                int i18 = i15 * i16 * 4;
                                g gVar = (g) r(outputStream);
                                bitmap4.copyPixelsToBuffer(gVar.a(i18));
                                gVar.j(i18);
                            } else {
                                bitmap4.compress(f.f28232a[i17], (int) (this.f28200d * 100.0d), outputStream);
                            }
                            if (atomicBoolean.get() && (bitmap5 = (Bitmap) atomicReference.getAndSet(null)) != null) {
                                z(bitmap5);
                            }
                            if (bitmap4 != bitmap2) {
                                z(bitmap4);
                            }
                            return point;
                        } catch (Throwable th) {
                            th = th;
                            bitmap2 = bitmap4;
                            bitmap = bitmap2;
                            if (atomicBoolean.get() && (bitmap3 = (Bitmap) atomicReference.getAndSet(null)) != null) {
                                z(bitmap3);
                            }
                            if (bitmap2 != bitmap) {
                                z(bitmap2);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = bitmap2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bitmap = null;
                    bitmap2 = null;
                    if (atomicBoolean.get()) {
                        z(bitmap3);
                    }
                    if (bitmap2 != bitmap) {
                        z(bitmap2);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                atomicReference = atomicReference5;
                bitmap = null;
                bitmap2 = null;
                if (atomicBoolean.get()) {
                    z(bitmap3);
                }
                if (bitmap2 != bitmap) {
                    z(bitmap2);
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private static Object r(Object obj) {
        return obj;
    }

    private void s(NativeViewHierarchyManager nativeViewHierarchyManager, UIBlockViewResolver uIBlockViewResolver) {
        View viewResolveView;
        try {
            int i10 = this.f28197a;
            if (i10 == -1) {
                viewResolveView = this.f28209m.getWindow().getDecorView().findViewById(R.id.content);
            } else {
                viewResolveView = uIBlockViewResolver != null ? uIBlockViewResolver.resolveView(i10) : nativeViewHierarchyManager.resolveView(i10);
            }
            if (viewResolveView != null) {
                this.f28210n.execute(new RunnableC0542a(viewResolveView));
                return;
            }
            Log.e(f28193o, "No view found with reactTag: " + this.f28197a, new AssertionError());
            this.f28205i.reject("E_UNABLE_TO_SNAPSHOT", "No view found with reactTag: " + this.f28197a);
        } catch (Throwable th) {
            Log.e(f28193o, "Failed to resolve view for snapshot", th);
            String message = th.getMessage() != null ? th.getMessage() : th.toString();
            this.f28205i.reject("E_UNABLE_TO_SNAPSHOT", "Failed to resolve view for snapshot: " + message, th);
        }
    }

    static void t(View view, int i10, int i11) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
        view.layout(view.getLeft(), view.getTop(), view.getLeft() + i10, view.getTop() + i11);
    }

    static List u(View view) {
        if (!(view instanceof ViewGroup)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            arrayList2.addAll(u(viewGroup.getChildAt(i10)));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap v(int i10, int i11) {
        synchronized (f28195q) {
            try {
                for (Bitmap bitmap : f28196r) {
                    if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
                        f28196r.remove(bitmap);
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                }
                return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Bitmap w(int i10, int i11) {
        synchronized (f28195q) {
            try {
                for (Bitmap bitmap : f28196r) {
                    if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
                        f28196r.remove(bitmap);
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                }
                return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void x(View view, List list) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            float alpha = view.getAlpha();
            if (alpha > 0.0f && alpha < 1.0f && viewGroup.getChildCount() > 1 && view.hasOverlappingRendering() && view.getLayerType() == 0) {
                list.add(view);
                view.setLayerType(1, null);
            }
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                x(viewGroup.getChildAt(i10), list);
            }
        }
    }

    static int y(View view) {
        return Math.min(view.getWidth() * view.getHeight() * 4, 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void z(Bitmap bitmap) {
        synchronized (f28195q) {
            f28196r.add(bitmap);
        }
    }

    @Override // com.facebook.react.uimanager.UIBlock
    public void execute(NativeViewHierarchyManager nativeViewHierarchyManager) {
        s(nativeViewHierarchyManager, null);
    }

    @Override // com.facebook.react.fabric.interop.UIBlock
    public void execute(UIBlockViewResolver uIBlockViewResolver) {
        s(null, uIBlockViewResolver);
    }
}
