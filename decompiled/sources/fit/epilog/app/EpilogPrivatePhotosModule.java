package fit.epilog.app;

import Rb.C0867d;
import android.app.Activity;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseActivityEventListener;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.revenuecat.purchases.common.verification.SigningManager;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nc.InterfaceC2235e;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogPrivatePhotosModule extends ReactContextBaseJavaModule implements LifecycleEventListener {
    public static final b Companion = new b(null);
    private static final int MAX_BYTES = 12582912;
    private static final int PICK_REQUEST = 54829;
    private final File cameraDirectory;
    private File cameraFile;
    private Uri cameraUri;
    private final nc.z client;
    private final ReactApplicationContext context;
    private final ExecutorService executor;
    private volatile boolean foreground;
    private final ConcurrentHashMap<String, InterfaceC2235e> jobs;
    private Promise pickerPromise;
    private String pickerSession;
    private volatile String sessionKey;

    public static final class a extends BaseActivityEventListener {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(File file, EpilogPrivatePhotosModule epilogPrivatePhotosModule, Intent intent, Promise promise, String str, Uri uri) {
            Uri data;
            InputStream inputStreamOpenInputStream;
            byte[] bArr = null;
            try {
                try {
                    try {
                        if (file != null) {
                            inputStreamOpenInputStream = new FileInputStream(file);
                        } else {
                            ContentResolver contentResolver = epilogPrivatePhotosModule.context.getContentResolver();
                            if (intent == null || (data = intent.getData()) == null) {
                                throw new IllegalStateException();
                            }
                            inputStreamOpenInputStream = contentResolver.openInputStream(data);
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                byte[] bArrBounded = epilogPrivatePhotosModule.bounded(inputStreamOpenInputStream, 33554432);
                                Gb.c.a(inputStreamOpenInputStream, null);
                                bArr = bArrBounded;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    Gb.c.a(inputStreamOpenInputStream, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (IOException unused) {
                    }
                    if (bArr == null) {
                        epilogPrivatePhotosModule.reject(promise, "PHOTO_SOURCE_UNAVAILABLE");
                        if (file != null) {
                            file.delete();
                        }
                        epilogPrivatePhotosModule.revoke(uri);
                        return;
                    }
                    WritableMap writableMapNormalize = epilogPrivatePhotosModule.normalize(bArr);
                    if (epilogPrivatePhotosModule.current(str)) {
                        promise.resolve(writableMapNormalize);
                    } else {
                        epilogPrivatePhotosModule.reject(promise, "PHOTO_SESSION_CHANGED");
                    }
                    if (file != null) {
                    }
                } catch (Throwable unused2) {
                    epilogPrivatePhotosModule.reject(promise, "PHOTO_MEDIA_INVALID");
                }
            } finally {
                if (file != null) {
                    file.delete();
                }
                epilogPrivatePhotosModule.revoke(uri);
            }
        }

        @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
        public void onActivityResult(Activity activity, int i10, int i11, final Intent intent) {
            final Promise promise;
            kotlin.jvm.internal.q.g(activity, "activity");
            if (i10 == EpilogPrivatePhotosModule.PICK_REQUEST && (promise = EpilogPrivatePhotosModule.this.pickerPromise) != null) {
                String str = EpilogPrivatePhotosModule.this.pickerSession;
                if (str == null) {
                    str = "";
                }
                final String str2 = str;
                EpilogPrivatePhotosModule.this.pickerPromise = null;
                EpilogPrivatePhotosModule.this.pickerSession = null;
                final File file = EpilogPrivatePhotosModule.this.cameraFile;
                final Uri uri = EpilogPrivatePhotosModule.this.cameraUri;
                EpilogPrivatePhotosModule.this.cameraFile = null;
                EpilogPrivatePhotosModule.this.cameraUri = null;
                if (i11 == -1) {
                    ExecutorService executorService = EpilogPrivatePhotosModule.this.executor;
                    final EpilogPrivatePhotosModule epilogPrivatePhotosModule = EpilogPrivatePhotosModule.this;
                    executorService.execute(new Runnable() { // from class: fit.epilog.app.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            EpilogPrivatePhotosModule.a.b(file, epilogPrivatePhotosModule, intent, promise, str2, uri);
                        }
                    });
                } else {
                    if (file != null) {
                        file.delete();
                    }
                    EpilogPrivatePhotosModule.this.revoke(uri);
                    promise.resolve(null);
                }
            }
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpilogPrivatePhotosModule(ReactApplicationContext context) {
        super(context);
        kotlin.jvm.internal.q.g(context, "context");
        this.context = context;
        this.sessionKey = "";
        this.foreground = true;
        this.jobs = new ConcurrentHashMap<>();
        this.executor = Executors.newFixedThreadPool(2);
        File file = new File(context.getCacheDir(), "epilog-photo-camera");
        this.cameraDirectory = file;
        nc.z.a aVarU = new nc.z.a().d(null).j(nc.n.f32944b).m(false).n(false).U(false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.client = aVarU.g(20L, timeUnit).T(30L, timeUnit).e(60L, timeUnit).c();
        Gb.j.o(file);
        context.addLifecycleEventListener(this);
        context.addActivityEventListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void acquire$lambda$13(EpilogPrivatePhotosModule epilogPrivatePhotosModule, String str, Promise promise, String str2) {
        Intent type;
        if (!epilogPrivatePhotosModule.current(str)) {
            epilogPrivatePhotosModule.reject(promise, "PHOTO_SESSION_CHANGED");
            return;
        }
        Activity currentActivity = epilogPrivatePhotosModule.getCurrentActivity();
        if (currentActivity == null || epilogPrivatePhotosModule.pickerPromise != null) {
            epilogPrivatePhotosModule.reject(promise, "PHOTO_PICKER_BUSY");
            return;
        }
        try {
            epilogPrivatePhotosModule.pickerSession = str;
            epilogPrivatePhotosModule.pickerPromise = promise;
            if (kotlin.jvm.internal.q.b(str2, "camera")) {
                epilogPrivatePhotosModule.cameraDirectory.mkdirs();
                String string = UUID.randomUUID().toString();
                kotlin.jvm.internal.q.f(string, "toString(...)");
                File file = new File(epilogPrivatePhotosModule.cameraDirectory, string + ".jpg");
                file.createNewFile();
                Uri uri = Uri.parse("content://" + epilogPrivatePhotosModule.context.getPackageName() + ".privatephotos/camera/" + string);
                epilogPrivatePhotosModule.cameraFile = file;
                epilogPrivatePhotosModule.cameraUri = uri;
                type = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri).addFlags(3);
                type.setClipData(ClipData.newRawUri("", uri));
            } else {
                if (!kotlin.jvm.internal.q.b(str2, "library")) {
                    throw new IllegalStateException();
                }
                type = Build.VERSION.SDK_INT >= 33 ? new Intent("android.provider.action.PICK_IMAGES").setType("image/*") : new Intent("android.intent.action.GET_CONTENT").setType("image/*").addCategory("android.intent.category.OPENABLE");
            }
            kotlin.jvm.internal.q.d(type);
            currentActivity.startActivityForResult(type, PICK_REQUEST);
        } catch (SecurityException unused) {
            epilogPrivatePhotosModule.pickerPromise = null;
            File file2 = epilogPrivatePhotosModule.cameraFile;
            if (file2 != null) {
                file2.delete();
            }
            epilogPrivatePhotosModule.revoke(epilogPrivatePhotosModule.cameraUri);
            epilogPrivatePhotosModule.reject(promise, "PHOTO_PERMISSION_DENIED");
        } catch (Throwable unused2) {
            epilogPrivatePhotosModule.pickerPromise = null;
            File file3 = epilogPrivatePhotosModule.cameraFile;
            if (file3 != null) {
                file3.delete();
            }
            epilogPrivatePhotosModule.revoke(epilogPrivatePhotosModule.cameraUri);
            epilogPrivatePhotosModule.reject(promise, "PHOTO_CAMERA_UNAVAILABLE");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] bounded(InputStream inputStream, int i10) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.q.f(byteArray, "toByteArray(...)");
                return byteArray;
            }
            if (byteArrayOutputStream.size() + i11 > i10) {
                throw new IllegalStateException();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean current(String str) {
        return str.length() > 0 && kotlin.jvm.internal.q.b(str, this.sessionKey);
    }

    private final void execute(final String str, final String str2, nc.B b10, final boolean z10, final Promise promise) {
        if (!current(str)) {
            reject(promise, "PHOTO_SESSION_CHANGED");
            return;
        }
        if (!this.foreground) {
            reject(promise, "PHOTO_CANCELLED");
            return;
        }
        final InterfaceC2235e interfaceC2235eA = this.client.a(b10);
        if (this.jobs.putIfAbsent(str2, interfaceC2235eA) != null) {
            reject(promise, "PHOTO_REQUEST_INVALID");
        } else {
            this.executor.execute(new Runnable() { // from class: fit.epilog.app.r
                @Override // java.lang.Runnable
                public final void run() {
                    EpilogPrivatePhotosModule.execute$lambda$6(this.f28163a, str, interfaceC2235eA, promise, str2, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5 A[Catch: all -> 0x0026, TryCatch #3 {all -> 0x0026, blocks: (B:9:0x0018, B:11:0x001f, B:16:0x0029, B:18:0x0039, B:20:0x0041, B:22:0x004a, B:24:0x0052, B:26:0x005a, B:28:0x0060, B:32:0x006c, B:34:0x0071, B:36:0x0075, B:38:0x007a, B:40:0x0081, B:69:0x00d3, B:71:0x00d9, B:73:0x00e0, B:72:0x00dd, B:41:0x008b, B:42:0x0090, B:46:0x0094, B:47:0x0097, B:48:0x0098, B:49:0x009d, B:50:0x009e, B:51:0x00a3, B:53:0x00a6, B:55:0x00ac, B:59:0x00b8, B:68:0x00c7, B:65:0x00c1, B:66:0x00c4, B:67:0x00c5, B:63:0x00bf, B:31:0x0068, B:44:0x0092, B:58:0x00b4), top: B:100:0x0018, outer: #6, inners: #0, #1, #2, #7 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4 A[Catch: all -> 0x00fd, TryCatch #5 {all -> 0x00fd, blocks: (B:80:0x00ed, B:89:0x0101, B:83:0x00f4), top: B:94:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:85:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff  */
    public static final void execute$lambda$6(EpilogPrivatePhotosModule epilogPrivatePhotosModule, String str, InterfaceC2235e interfaceC2235e, Promise promise, String str2, boolean z10) {
        byte[] bArrBounded;
        InputStream inputStreamByteStream;
        InputStream inputStreamByteStream2;
        String str3 = "PHOTO_SESSION_CHANGED";
        try {
            if (epilogPrivatePhotosModule.current(str)) {
                nc.D dExecute = interfaceC2235e.execute();
                try {
                    if (epilogPrivatePhotosModule.current(str)) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putInt("status", dExecute.j());
                        if (z10 && dExecute.j() == 200) {
                            String strV = nc.D.V(dExecute, "Content-Type", null, 2, null);
                            if (!kotlin.jvm.internal.q.b(strV != null ? Rb.m.P0(strV, ';', null, 2, null) : null, "image/jpeg")) {
                                throw new IllegalStateException();
                            }
                            nc.E eA = dExecute.a();
                            if (eA != null && (inputStreamByteStream2 = eA.byteStream()) != null) {
                                try {
                                    byte[] bArrBounded2 = epilogPrivatePhotosModule.bounded(inputStreamByteStream2, MAX_BYTES);
                                    Gb.c.a(inputStreamByteStream2, null);
                                    if (bArrBounded2 != null) {
                                        if (bArrBounded2.length < 3 || bArrBounded2[0] != -1 || bArrBounded2[1] != -40) {
                                            throw new IllegalStateException();
                                        }
                                        writableMapCreateMap.putString("base64", Base64.encodeToString(bArrBounded2, 2));
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        Gb.c.a(inputStreamByteStream2, th);
                                        throw th2;
                                    }
                                }
                            }
                            throw new IllegalStateException();
                            if (epilogPrivatePhotosModule.current(str)) {
                                if (interfaceC2235e.f0()) {
                                    str3 = "PHOTO_CANCELLED";
                                } else {
                                    str3 = "PHOTO_NETWORK_ERROR";
                                }
                            }
                            epilogPrivatePhotosModule.reject(promise, str3);
                        }
                        if (z10) {
                            nc.E eA2 = dExecute.a();
                            if (eA2 == null || (inputStreamByteStream = eA2.byteStream()) == null) {
                                bArrBounded = new byte[0];
                            } else {
                                try {
                                    bArrBounded = epilogPrivatePhotosModule.bounded(inputStreamByteStream, 4096);
                                    Gb.c.a(inputStreamByteStream, null);
                                    if (bArrBounded == null) {
                                        bArrBounded = new byte[0];
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            Gb.c.a(inputStreamByteStream, th3);
                                            throw th4;
                                        }
                                    } finally {
                                        epilogPrivatePhotosModule.jobs.remove(str2, interfaceC2235e);
                                    }
                                }
                            }
                            writableMapCreateMap.putString("errorJson", new String(bArrBounded, C0867d.f6524b));
                        }
                        if (epilogPrivatePhotosModule.current(str)) {
                            promise.resolve(writableMapCreateMap);
                        } else {
                            epilogPrivatePhotosModule.reject(promise, "PHOTO_SESSION_CHANGED");
                        }
                        p293vb.H h10 = p293vb.H.f36859a;
                        Gb.c.a(dExecute, null);
                    } else {
                        epilogPrivatePhotosModule.reject(promise, "PHOTO_SESSION_CHANGED");
                        Gb.c.a(dExecute, null);
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        Gb.c.a(dExecute, th5);
                        throw th6;
                    }
                }
            } else {
                interfaceC2235e.cancel();
                epilogPrivatePhotosModule.reject(promise, "PHOTO_SESSION_CHANGED");
            }
            epilogPrivatePhotosModule.jobs.remove(str2, interfaceC2235e);
        } catch (Throwable unused) {
            if (epilogPrivatePhotosModule.current(str)) {
                if (interfaceC2235e.f0()) {
                    str3 = "PHOTO_CANCELLED";
                } else {
                    str3 = "PHOTO_NETWORK_ERROR";
                }
            }
            epilogPrivatePhotosModule.reject(promise, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exportImage$lambda$15(EpilogPrivatePhotosModule epilogPrivatePhotosModule, String str, Promise promise, String str2) {
        try {
            if (!epilogPrivatePhotosModule.current(str)) {
                epilogPrivatePhotosModule.reject(promise, "PHOTO_SESSION_CHANGED");
                return;
            }
            byte[] bArrDecode = Base64.decode(str2, 2);
            kotlin.jvm.internal.q.d(bArrDecode);
            if (bArrDecode.length == 0 || bArrDecode.length > MAX_BYTES) {
                throw new IllegalStateException();
            }
            String strC = EpilogPhotoProvider.f28121a.c(bArrDecode);
            Uri uri = Uri.parse("content://" + epilogPrivatePhotosModule.context.getPackageName() + ".privatephotos/export/" + strC);
            Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("image/jpeg").putExtra("android.intent.extra.STREAM", uri).addFlags(1);
            intentAddFlags.setClipData(ClipData.newRawUri("", uri));
            kotlin.jvm.internal.q.f(intentAddFlags, "apply(...)");
            Activity currentActivity = epilogPrivatePhotosModule.getCurrentActivity();
            if (currentActivity == null) {
                throw new IllegalStateException();
            }
            currentActivity.startActivity(Intent.createChooser(intentAddFlags, null));
            promise.resolve(null);
        } catch (Throwable unused) {
            EpilogPhotoProvider.f28121a.b();
            epilogPrivatePhotosModule.reject(promise, "PHOTO_EXPORT_FAILED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WritableMap normalize(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (options.outWidth < 1 || options.outHeight < 1) {
            throw new IllegalStateException();
        }
        int i10 = 1;
        while (true) {
            int i11 = i10 * 2;
            if (Math.max(options.outWidth, options.outHeight) / i11 < 1920) {
                break;
            }
            i10 = i11;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i10;
        p293vb.H h10 = p293vb.H.f36859a;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            throw new IllegalStateException();
        }
        int i12 = new p043d0.a(new ByteArrayInputStream(bArr)).i("Orientation", 1);
        Matrix matrix = new Matrix();
        switch (i12) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setScale(1.0f, -1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
        kotlin.jvm.internal.q.f(bitmapCreateBitmap, "createBitmap(...)");
        if (bitmapCreateBitmap != bitmapDecodeByteArray) {
            bitmapDecodeByteArray.recycle();
        }
        double dMin = Math.min(1.0d, 1920.0d / ((double) Math.max(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight())));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, Math.max(1, (int) (((double) bitmapCreateBitmap.getWidth()) * dMin)), Math.max(1, (int) (((double) bitmapCreateBitmap.getHeight()) * dMin)), true);
        kotlin.jvm.internal.q.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        if (bitmapCreateScaledBitmap != bitmapCreateBitmap) {
            bitmapCreateBitmap.recycle();
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.q.d(byteArray);
        if (byteArray.length == 0 || byteArray.length > MAX_BYTES) {
            bitmapCreateScaledBitmap.recycle();
            throw new IllegalStateException();
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", UUID.randomUUID().toString());
        writableMapCreateMap.putInt("bytes", byteArray.length);
        writableMapCreateMap.putString("base64", Base64.encodeToString(byteArray, 2));
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
        kotlin.jvm.internal.q.f(bArrDigest, "digest(...)");
        writableMapCreateMap.putString(SigningManager.POST_PARAMS_ALGORITHM, AbstractC2392i.V(bArrDigest, "", null, null, 0, null, new Function1() { // from class: fit.epilog.app.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EpilogPrivatePhotosModule.normalize$lambda$10$lambda$9(((Byte) obj).byteValue());
            }
        }, 30, null));
        writableMapCreateMap.putInt("width", bitmapCreateScaledBitmap.getWidth());
        writableMapCreateMap.putInt("height", bitmapCreateScaledBitmap.getHeight());
        bitmapCreateScaledBitmap.recycle();
        kotlin.jvm.internal.q.d(writableMapCreateMap);
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence normalize$lambda$10$lambda$9(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        kotlin.jvm.internal.q.f(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reject(Promise promise, String str) {
        promise.reject(str, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void revoke(Uri uri) {
        if (uri != null) {
            this.context.revokeUriPermission(uri, 3);
        }
    }

    @ReactMethod
    public final void acquire(final String key, final String source, final Promise promise) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(promise, "promise");
        if (current(key)) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: fit.epilog.app.s
                @Override // java.lang.Runnable
                public final void run() {
                    EpilogPrivatePhotosModule.acquire$lambda$13(this.f28169a, key, promise, source);
                }
            });
        } else {
            reject(promise, "PHOTO_SESSION_CHANGED");
        }
    }

    @ReactMethod
    public final void activateSession(String key) {
        kotlin.jvm.internal.q.g(key, "key");
        if (kotlin.jvm.internal.q.b(key, this.sessionKey)) {
            return;
        }
        this.sessionKey = key;
        p pVar = p.f28158a;
        pVar.h(key);
        pVar.b();
        Collection<InterfaceC2235e> collectionValues = this.jobs.values();
        kotlin.jvm.internal.q.f(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((InterfaceC2235e) it.next()).cancel();
        }
        EpilogPhotoProvider.f28121a.b();
        Promise promise = this.pickerPromise;
        if (promise != null) {
            reject(promise, "PHOTO_SESSION_CHANGED");
        }
        this.pickerPromise = null;
        this.pickerSession = null;
        File file = this.cameraFile;
        if (file != null) {
            file.delete();
        }
        revoke(this.cameraUri);
        this.cameraFile = null;
        this.cameraUri = null;
    }

    @ReactMethod
    public final void cancel(String requestId) {
        kotlin.jvm.internal.q.g(requestId, "requestId");
        InterfaceC2235e interfaceC2235e = this.jobs.get(requestId);
        if (interfaceC2235e != null) {
            interfaceC2235e.cancel();
        }
    }

    @ReactMethod
    public final void clearPixels() {
        p.f28158a.b();
    }

    @ReactMethod
    public final void exportImage(final String key, final String base64, final Promise promise) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(base64, "base64");
        kotlin.jvm.internal.q.g(promise, "promise");
        if (current(key)) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: fit.epilog.app.u
                @Override // java.lang.Runnable
                public final void run() {
                    EpilogPrivatePhotosModule.exportImage$lambda$15(this.f28173a, key, promise, base64);
                }
            });
        } else {
            reject(promise, "PHOTO_SESSION_CHANGED");
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "EpilogPrivatePhotos";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        onHostDestroy();
        this.executor.shutdownNow();
        this.client.m().a();
        this.context.removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        activateSession("");
        Gb.j.o(this.cameraDirectory);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.foreground = false;
        p pVar = p.f28158a;
        pVar.g(false);
        pVar.b();
        Collection<InterfaceC2235e> collectionValues = this.jobs.values();
        kotlin.jvm.internal.q.f(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((InterfaceC2235e) it.next()).cancel();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.foreground = true;
        p.f28158a.g(true);
    }

    @ReactMethod
    public final void put(String key, String requestId, String url, String base64, Promise promise) {
        String host;
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(requestId, "requestId");
        kotlin.jvm.internal.q.g(url, "url");
        kotlin.jvm.internal.q.g(base64, "base64");
        kotlin.jvm.internal.q.g(promise, "promise");
        if (EpilogNetworkEnvironmentModule.Companion.b() == null) {
            reject(promise, "PHOTO_REQUEST_INVALID");
            return;
        }
        try {
            URI uri = new URI(url);
            byte[] bArrDecode = Base64.decode(base64, 2);
            try {
                if (kotlin.jvm.internal.q.b(uri.getScheme(), "https") && (host = uri.getHost()) != null && host.length() != 0 && uri.getUserInfo() == null && uri.getFragment() == null && (uri.getPort() == -1 || uri.getPort() == 443)) {
                    kotlin.jvm.internal.q.d(bArrDecode);
                    if (bArrDecode.length != 0 && bArrDecode.length <= MAX_BYTES) {
                        execute(key, requestId, new nc.B.a().m(url).e("If-None-Match", "*").i(nc.C.a.o(nc.C.Companion, bArrDecode, nc.x.f32992e.a("image/jpeg"), 0, 0, 6, null)).b(), false, promise);
                        return;
                    }
                }
                throw new IllegalStateException();
            } catch (Throwable unused) {
                reject(promise, "PHOTO_REQUEST_INVALID");
            }
        } catch (Throwable unused2) {
        }
    }

    @ReactMethod
    public final void read(String key, String requestId, String path, String token, Promise promise) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(requestId, "requestId");
        kotlin.jvm.internal.q.g(path, "path");
        kotlin.jvm.internal.q.g(token, "token");
        kotlin.jvm.internal.q.g(promise, "promise");
        if (!new Rb.j("^/v3/photos/(library/[0-9a-f]{24}/(content\\?variant=(preview|full)|export)|documents/(intake|checkin)/[0-9a-f]{24}/[0-9a-f]{24}/content\\?variant=(preview|full))$").d(path) || token.length() == 0 || Rb.m.M(token, '\n', false, 2, null) || Rb.m.M(token, '\r', false, 2, null)) {
            reject(promise, "PHOTO_REQUEST_INVALID");
            return;
        }
        String strB = EpilogNetworkEnvironmentModule.Companion.b();
        if (strB == null) {
            reject(promise, "PHOTO_REQUEST_INVALID");
            return;
        }
        execute(key, requestId, new nc.B.a().m(strB + path).e("Authorization", "Bearer " + token).e("X-Epilog-Photo-Contract", "1").e("Cache-Control", "no-store").d().b(), true, promise);
    }
}
