package com.reactnative.ivpusic.imagepicker;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.PromiseImpl;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
class f implements ActivityEventListener {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ReactApplicationContext f26214B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ReadableMap f26230p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Uri f26238x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f26239y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26215a = "any";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26216b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26217c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26218d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26219e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26220f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f26221g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f26222h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26223i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f26224j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f26225k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26226l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f26227m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26228n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f26229o = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f26231q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f26232r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f26233s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f26234t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f26235u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f26236v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f26237w = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private h f26240z = new h();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private com.reactnative.ivpusic.imagepicker.a f26213A = new com.reactnative.ivpusic.imagepicker.a();

    class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f26241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f26242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Promise f26243c;

        a(f fVar, Activity activity, Promise promise) {
            this.f26241a = fVar;
            this.f26242b = activity;
            this.f26243c = promise;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                File file = new File(this.f26241a.y(this.f26242b));
                if (!file.exists()) {
                    throw new Exception("File does not exist");
                }
                this.f26241a.q(file);
                this.f26243c.resolve(null);
                return null;
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f26243c.reject("E_ERROR_WHILE_CLEANING_FILES", e10.getMessage());
            }
        }
    }

    class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f26246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Promise f26247c;

        b(String str, f fVar, Promise promise) {
            this.f26245a = str;
            this.f26246b = fVar;
            this.f26247c = promise;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                String strSubstring = this.f26245a;
                if (strSubstring.startsWith("file://")) {
                    strSubstring = strSubstring.substring(7);
                }
                File file = new File(strSubstring);
                if (file.exists()) {
                    this.f26246b.q(file);
                    this.f26247c.resolve(null);
                    return null;
                }
                throw new Exception("File does not exist. Path: " + strSubstring);
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f26247c.reject("E_ERROR_WHILE_CLEANING_FILES", e10.getMessage());
            }
        }
    }

    class c implements PermissionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f26249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callable f26250b;

        c(Promise promise, Callable callable) {
            this.f26249a = promise;
            this.f26250b = callable;
        }

        @Override // com.facebook.react.modules.core.PermissionListener
        public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
            if (i10 == 1) {
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    String str = strArr[i11];
                    if (iArr[i11] == -1) {
                        if (str.equals("android.permission.CAMERA")) {
                            this.f26249a.reject("E_NO_CAMERA_PERMISSION", "User did not grant camera permission.");
                        } else if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            this.f26249a.reject("E_NO_LIBRARY_PERMISSION", "User did not grant library permission.");
                        } else {
                            this.f26249a.reject("E_NO_LIBRARY_PERMISSION", "Required permission missing");
                        }
                        return true;
                    }
                }
                try {
                    this.f26250b.call();
                } catch (Exception e10) {
                    this.f26249a.reject("E_CALLBACK_ERROR", "Unknown error", e10);
                }
            }
            return true;
        }
    }

    class d implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f26252a;

        d(Activity activity) {
            this.f26252a = activity;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            f.this.C(this.f26252a);
            return null;
        }
    }

    class e implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f26254a;

        e(Activity activity) {
            this.f26254a = activity;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            f.this.D(this.f26254a);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.reactnative.ivpusic.imagepicker.f$f, reason: collision with other inner class name */
    class CallableC0481f implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f26256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Uri f26257b;

        CallableC0481f(Activity activity, Uri uri) {
            this.f26256a = activity;
            this.f26257b = uri;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            f.this.O(this.f26256a, this.f26257b);
            return null;
        }
    }

    f(ReactApplicationContext reactApplicationContext) {
        this.f26214B = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    private static Long A(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Long.valueOf(Long.parseLong(mediaMetadataRetriever.extractMetadata(9)));
        } catch (Exception unused) {
            return -1L;
        }
    }

    private void B(Activity activity, int i10, int i11, Intent intent) {
        ClipData clipData;
        if (i11 == 0) {
            this.f26240z.b("E_PICKER_CANCELLED", "User cancelled image selection");
            return;
        }
        if (i11 == -1) {
            if (this.f26216b) {
                ClipData clipData2 = intent.getClipData();
                try {
                    if (clipData2 == null) {
                        this.f26240z.e(1);
                        r(activity, intent.getData(), false);
                        return;
                    }
                    this.f26240z.e(clipData2.getItemCount());
                    for (int i12 = 0; i12 < clipData2.getItemCount(); i12++) {
                        r(activity, clipData2.getItemAt(i12).getUri(), false);
                    }
                    return;
                } catch (Exception e10) {
                    this.f26240z.b("E_NO_IMAGE_DATA_FOUND", e10.getMessage());
                    return;
                }
            }
            Uri data = intent.getData();
            if (data == null && (clipData = intent.getClipData()) != null && clipData.getItemCount() > 0) {
                data = clipData.getItemAt(0).getUri();
            }
            if (data == null) {
                this.f26240z.b("E_NO_IMAGE_DATA_FOUND", "Cannot resolve image url");
                return;
            }
            if (this.f26219e) {
                O(activity, data);
                return;
            }
            try {
                r(activity, data, false);
            } catch (Exception e11) {
                this.f26240z.b("E_NO_IMAGE_DATA_FOUND", e11.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Activity activity) {
        String str;
        File fileN;
        try {
            if (this.f26215a.equals(RRWebVideoEvent.EVENT_TAG)) {
                str = "android.media.action.VIDEO_CAPTURE";
                fileN = o();
            } else {
                str = "android.media.action.IMAGE_CAPTURE";
                fileN = n();
            }
            Intent intent = new Intent(str);
            Uri uriForFile = androidx.core.content.d.getUriForFile(activity, activity.getApplicationContext().getPackageName() + ".provider", fileN);
            this.f26238x = uriForFile;
            intent.putExtra("output", uriForFile);
            if (this.f26227m) {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
                intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
            }
            if (intent.resolveActivity(activity.getPackageManager()) == null) {
                this.f26240z.b("E_CANNOT_LAUNCH_CAMERA", "Cannot launch camera");
            } else {
                activity.startActivityForResult(intent, 61111);
            }
        } catch (Exception e10) {
            this.f26240z.c("E_FAILED_TO_OPEN_CAMERA", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Activity activity) {
        try {
            f.h.a aVar = new f.h.a();
            if (this.f26215a.equals(RRWebVideoEvent.EVENT_TAG)) {
                aVar.b(g.f.e.f28242a);
            } else if (this.f26215a.equals("photo") || this.f26219e) {
                aVar.b(g.f.d.f28241a);
            } else {
                aVar.b(g.f.c.f28240a);
            }
            activity.startActivityForResult((!this.f26216b || this.f26237w <= 1) ? new p084g.f().a(activity, aVar.a()) : new p084g.d(this.f26237w).a(activity, aVar.a()), 61110);
        } catch (Exception e10) {
            this.f26240z.c("E_FAILED_TO_SHOW_PICKER", e10);
        }
    }

    private boolean E(Activity activity) {
        return activity.getPackageManager().hasSystemFeature("android.hardware.camera") || activity.getPackageManager().hasSystemFeature("android.hardware.camera.any");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(String str, Object[] objArr) {
        String str2 = (String) objArr[0];
        try {
            Bitmap bitmapQ = Q(Uri.fromFile(new File(str2)));
            long jLastModified = new File(str2).lastModified();
            long jLongValue = A(str2).longValue();
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putInt("width", bitmapQ.getWidth());
            writableNativeMap.putInt("height", bitmapQ.getHeight());
            writableNativeMap.putString("mime", str);
            writableNativeMap.putInt(RRWebVideoEvent.JsonKeys.SIZE, (int) new File(str2).length());
            writableNativeMap.putInt("duration", (int) jLongValue);
            writableNativeMap.putString("path", "file://" + str2);
            writableNativeMap.putString("modificationDate", String.valueOf(jLastModified));
            this.f26240z.d(writableNativeMap);
        } catch (Exception e10) {
            this.f26240z.c("E_NO_IMAGE_DATA_FOUND", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(Object[] objArr) {
        WritableNativeMap writableNativeMap = (WritableNativeMap) objArr[0];
        this.f26240z.b(writableNativeMap.getString("code"), writableNativeMap.getString("message"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Activity activity, String str, String str2, final String str3) {
        this.f26213A.d(activity, this.f26230p, str, str2, new PromiseImpl(new Callback() { // from class: com.reactnative.ivpusic.imagepicker.d
            @Override // com.facebook.react.bridge.Callback
            public final void invoke(Object[] objArr) {
                this.f26210a.F(str3, objArr);
            }
        }, new Callback() { // from class: com.reactnative.ivpusic.imagepicker.e
            @Override // com.facebook.react.bridge.Callback
            public final void invoke(Object[] objArr) {
                this.f26212a.G(objArr);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L(Activity activity, Promise promise, List list, Callable callable) {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList(list);
        if (Build.VERSION.SDK_INT > 29) {
            arrayList2.remove("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        for (String str : arrayList2) {
            if (androidx.core.content.c.a(activity, str) != 0) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            ((PermissionAwareActivity) activity).requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 1, new c(promise, callable));
            return;
        }
        try {
            callable.call();
        } catch (Exception e10) {
            promise.reject("E_CALLBACK_ERROR", "Unknown error", e10);
        }
    }

    private String M(Activity activity, Uri uri, boolean z10) {
        String path = z10 ? Uri.parse(this.f26239y).getPath() : g.b(activity, uri);
        if (Build.VERSION.SDK_INT >= 29) {
            String type = activity.getContentResolver().getType(uri);
            if (type != null && type.startsWith("video/")) {
                return g.b(activity, uri);
            }
            String path2 = Uri.fromFile(activity.getExternalCacheDir()).getPath();
            String path3 = Uri.fromFile(activity.getExternalFilesDir(null)).getPath();
            String path4 = Uri.fromFile(activity.getCacheDir()).getPath();
            String path5 = Uri.fromFile(activity.getFilesDir()).getPath();
            if (!path.startsWith(path2) && !path.startsWith(path3) && !path.startsWith(path4) && !path.startsWith(path5)) {
                return g.b(activity, Uri.fromFile(m(activity, uri)));
            }
        }
        return path;
    }

    private void N(ReadableMap readableMap) {
        this.f26215a = readableMap.hasKey("mediaType") ? readableMap.getString("mediaType") : "any";
        this.f26216b = readableMap.hasKey("multiple") && readableMap.getBoolean("multiple");
        this.f26217c = readableMap.hasKey("includeBase64") && readableMap.getBoolean("includeBase64");
        this.f26218d = readableMap.hasKey("includeExif") && readableMap.getBoolean("includeExif");
        this.f26235u = readableMap.hasKey("width") ? readableMap.getInt("width") : 0;
        this.f26236v = readableMap.hasKey("height") ? readableMap.getInt("height") : 0;
        this.f26237w = readableMap.hasKey("maxFiles") ? readableMap.getInt("maxFiles") : this.f26237w;
        this.f26219e = readableMap.hasKey("cropping") && readableMap.getBoolean("cropping");
        this.f26231q = readableMap.hasKey("cropperActiveWidgetColor") ? readableMap.getString("cropperActiveWidgetColor") : null;
        this.f26232r = readableMap.hasKey("cropperToolbarColor") ? readableMap.getString("cropperToolbarColor") : null;
        this.f26233s = readableMap.hasKey("cropperToolbarTitle") ? readableMap.getString("cropperToolbarTitle") : null;
        this.f26234t = readableMap.hasKey("cropperToolbarWidgetColor") ? readableMap.getString("cropperToolbarWidgetColor") : null;
        this.f26220f = readableMap.hasKey("cropperCircleOverlay") && readableMap.getBoolean("cropperCircleOverlay");
        this.f26221g = readableMap.hasKey("freeStyleCropEnabled") && readableMap.getBoolean("freeStyleCropEnabled");
        this.f26222h = !readableMap.hasKey("showCropGuidelines") || readableMap.getBoolean("showCropGuidelines");
        this.f26223i = !readableMap.hasKey("showCropFrame") || readableMap.getBoolean("showCropFrame");
        this.f26224j = readableMap.hasKey("hideBottomControls") && readableMap.getBoolean("hideBottomControls");
        this.f26225k = readableMap.hasKey("enableRotationGesture") && readableMap.getBoolean("enableRotationGesture");
        this.f26226l = readableMap.hasKey("disableCropperColorSetters") && readableMap.getBoolean("disableCropperColorSetters");
        this.f26227m = readableMap.hasKey("useFrontCamera") && readableMap.getBoolean("useFrontCamera");
        this.f26228n = readableMap.hasKey("cropperStatusBarLight") ? readableMap.getBoolean("cropperStatusBarLight") : true;
        this.f26229o = readableMap.hasKey("cropperNavigationBarLight") ? readableMap.getBoolean("cropperNavigationBarLight") : false;
        this.f26230p = readableMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(Activity activity, Uri uri) {
        int i10;
        com.yalantis.ucrop.a.C0514a c0514a = new com.yalantis.ucrop.a.C0514a();
        c0514a.e(Bitmap.CompressFormat.JPEG);
        c0514a.f(100);
        c0514a.d(this.f26220f);
        c0514a.g(this.f26221g);
        c0514a.k(this.f26222h);
        c0514a.j(this.f26223i);
        c0514a.h(this.f26224j);
        String str = this.f26233s;
        if (str != null) {
            c0514a.n(str);
        }
        if (this.f26225k) {
            c0514a.c(3, 3, 3);
        }
        if (!this.f26226l) {
            l(c0514a);
        }
        com.yalantis.ucrop.a aVarG = com.yalantis.ucrop.a.c(uri, Uri.fromFile(new File(y(activity), UUID.randomUUID().toString() + ".jpg"))).g(c0514a);
        int i11 = this.f26235u;
        if (i11 > 0 && (i10 = this.f26236v) > 0) {
            aVarG.f(i11, i10);
        }
        aVarG.d(activity);
    }

    private BitmapFactory.Options P(String str) throws Exception {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inDither = true;
        BitmapFactory.decodeFile(str, options);
        if (options.outMimeType == null || options.outWidth == 0 || options.outHeight == 0) {
            throw new Exception("Invalid image selected");
        }
        return options;
    }

    private Bitmap Q(Uri uri) throws Exception {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.f26214B.getCurrentActivity(), uri);
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
        if (frameAtTime == null) {
            throw new Exception("Cannot retrieve video data");
        }
        mediaMetadataRetriever.release();
        return frameAtTime;
    }

    private void i(Activity activity, int i10, int i11, Intent intent) {
        if (i11 == 0) {
            this.f26240z.b("E_PICKER_CANCELLED", "User cancelled image selection");
            return;
        }
        if (i11 == -1) {
            Uri uri = this.f26238x;
            if (uri == null) {
                this.f26240z.b("E_NO_IMAGE_DATA_FOUND", "Cannot resolve image url");
                return;
            }
            if (this.f26219e) {
                new com.yalantis.ucrop.a.C0514a().e(Bitmap.CompressFormat.JPEG);
                O(activity, uri);
                return;
            }
            try {
                this.f26240z.e(1);
                WritableMap writableMapX = x(activity, uri, true);
                if (writableMapX != null) {
                    this.f26240z.d(writableMapX);
                }
            } catch (Exception e10) {
                this.f26240z.b("E_NO_IMAGE_DATA_FOUND", e10.getMessage());
            }
        }
    }

    private void l(com.yalantis.ucrop.a.C0514a c0514a) {
        String str = this.f26231q;
        if (str != null) {
            c0514a.b(Color.parseColor(str));
        }
        String str2 = this.f26232r;
        if (str2 != null) {
            c0514a.m(Color.parseColor(str2));
        }
        String str3 = this.f26234t;
        if (str3 != null) {
            c0514a.o(Color.parseColor(str3));
        }
        c0514a.l(this.f26228n);
        c0514a.i(this.f26229o);
    }

    private File m(Context context, Uri uri) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        String strU = u(context, uri);
        File file = new File(context.getExternalCacheDir(), "/temp/" + System.currentTimeMillis() + "." + strU);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[inputStreamOpenInputStream.available()];
            inputStreamOpenInputStream.read(bArr);
            fileOutputStream.write(bArr);
            inputStreamOpenInputStream.close();
            fileOutputStream.close();
            return file;
        } catch (IOException e10) {
            Log.w("image-crop-picker", "Error writing " + file, e10);
            return file;
        }
    }

    private File n() throws IOException {
        String str = "image-" + UUID.randomUUID().toString();
        File externalFilesDir = this.f26214B.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (!externalFilesDir.exists() && !externalFilesDir.isDirectory()) {
            externalFilesDir.mkdirs();
        }
        File fileCreateTempFile = File.createTempFile(str, ".jpg", externalFilesDir);
        this.f26239y = "file:" + fileCreateTempFile.getAbsolutePath();
        return fileCreateTempFile;
    }

    private File o() throws IOException {
        String str = "video-" + UUID.randomUUID().toString();
        File externalFilesDir = this.f26214B.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (!externalFilesDir.exists() && !externalFilesDir.isDirectory()) {
            externalFilesDir.mkdirs();
        }
        File fileCreateTempFile = File.createTempFile(str, ".mp4", externalFilesDir);
        this.f26239y = "file:" + fileCreateTempFile.getAbsolutePath();
        return fileCreateTempFile;
    }

    private void p(Activity activity, int i10, int i11, Intent intent) {
        File fileE;
        if (intent == null) {
            this.f26240z.b("E_PICKER_CANCELLED", "User cancelled image selection");
            return;
        }
        Uri uriB = com.yalantis.ucrop.a.b(intent);
        if (uriB == null) {
            this.f26240z.b("E_NO_IMAGE_DATA_FOUND", "Cannot find image data");
            return;
        }
        try {
            if (this.f26235u > 0 && this.f26236v > 0) {
                try {
                    com.reactnative.ivpusic.imagepicker.a aVar = this.f26213A;
                    ReactApplicationContext reactApplicationContext = this.f26214B;
                    String path = uriB.getPath();
                    int i12 = this.f26235u;
                    int i13 = this.f26236v;
                    fileE = aVar.e(reactApplicationContext, path, i12, i13, i12, i13, 100);
                } catch (OutOfMemoryError e10) {
                    this.f26240z.b("E_LOW_MEMORY_ERROR", e10.getMessage());
                    fileE = null;
                }
                uriB = Uri.fromFile(fileE);
            }
            WritableMap writableMapX = x(activity, uriB, false);
            if (writableMapX == null) {
                throw new Exception("Cannot crop video files");
            }
            writableMapX.putMap("cropRect", t(intent));
            this.f26240z.e(1);
            this.f26240z.d(writableMapX);
        } catch (Exception e11) {
            this.f26240z.b("E_NO_IMAGE_DATA_FOUND", e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                q(file2);
            }
        }
        file.delete();
    }

    private void r(Activity activity, Uri uri, boolean z10) throws Exception {
        String strM = M(activity, uri, z10);
        if (strM == null || strM.isEmpty()) {
            this.f26240z.b("E_NO_IMAGE_DATA_FOUND", "Cannot resolve asset path.");
            return;
        }
        String strW = w(strM);
        if (strW == null || !strW.startsWith("video/")) {
            this.f26240z.d(v(activity, strM));
        } else {
            z(activity, strM, strW);
        }
    }

    private String s(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[8192];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private static WritableMap t(Intent intent) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("x", intent.getIntExtra("com.yalantis.ucrop.OffsetX", -1));
        writableNativeMap.putInt("y", intent.getIntExtra("com.yalantis.ucrop.OffsetY", -1));
        writableNativeMap.putInt("width", intent.getIntExtra("com.yalantis.ucrop.ImageWidth", -1));
        writableNativeMap.putInt("height", intent.getIntExtra("com.yalantis.ucrop.ImageHeight", -1));
        return writableNativeMap;
    }

    private WritableMap v(Activity activity, String str) throws Exception {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (str.startsWith("http://") || str.startsWith("https://")) {
            throw new Exception("Cannot select remote files");
        }
        BitmapFactory.Options optionsP = P(str);
        boolean z10 = true;
        int i10 = new p043d0.a(str).i("Orientation", 1);
        if (i10 != 6 && i10 != 8 && i10 != 5 && i10 != 7) {
            z10 = false;
        }
        String path = this.f26213A.c(this.f26214B, this.f26230p, str, optionsP).getPath();
        BitmapFactory.Options optionsP2 = P(path);
        long jLastModified = new File(str).lastModified();
        writableNativeMap.putString("path", "file://" + path);
        writableNativeMap.putInt("width", z10 ? optionsP2.outHeight : optionsP2.outWidth);
        writableNativeMap.putInt("height", z10 ? optionsP2.outWidth : optionsP2.outHeight);
        writableNativeMap.putString("mime", optionsP2.outMimeType);
        writableNativeMap.putInt(RRWebVideoEvent.JsonKeys.SIZE, (int) new File(path).length());
        writableNativeMap.putString("modificationDate", String.valueOf(jLastModified));
        writableNativeMap.putString("filename", new File(str).getName());
        if (this.f26217c) {
            writableNativeMap.putString("data", s(path));
        }
        if (this.f26218d) {
            try {
                writableNativeMap.putMap("exif", com.reactnative.ivpusic.imagepicker.b.a(str));
                return writableNativeMap;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return writableNativeMap;
    }

    private String w(String str) {
        Uri uriFromFile = Uri.fromFile(new File(str));
        if (uriFromFile.getScheme().equals("content")) {
            return this.f26214B.getContentResolver().getType(uriFromFile);
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uriFromFile.toString());
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl.toLowerCase());
        }
        return null;
    }

    private WritableMap x(Activity activity, Uri uri, boolean z10) throws Exception {
        String strM = M(activity, uri, z10);
        if (strM == null || strM.isEmpty()) {
            throw new Exception("Cannot resolve asset path.");
        }
        String strW = w(strM);
        if (strW == null || !strW.startsWith("video/")) {
            return v(activity, strM);
        }
        z(activity, strM, strW);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String y(Activity activity) {
        String str = activity.getCacheDir() + "/react-native-image-crop-picker";
        new File(str).mkdir();
        return str;
    }

    private void z(final Activity activity, final String str, final String str2) throws Exception {
        Q(Uri.parse(str));
        final String str3 = y(activity) + "/" + UUID.randomUUID().toString() + ".mp4";
        new Thread(new Runnable() { // from class: com.reactnative.ivpusic.imagepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f26205a.H(activity, str, str3, str2);
            }
        }).start();
    }

    public void I(ReadableMap readableMap, Promise promise) {
        Activity currentActivity = this.f26214B.getCurrentActivity();
        if (currentActivity == null) {
            promise.reject("E_ACTIVITY_DOES_NOT_EXIST", "Activity doesn't exist");
        } else {
            if (!E(currentActivity)) {
                promise.reject("E_CAMERA_IS_NOT_AVAILABLE", "Camera not available");
                return;
            }
            N(readableMap);
            this.f26240z.f(promise, false);
            L(currentActivity, promise, Arrays.asList("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"), new d(currentActivity));
        }
    }

    public void J(ReadableMap readableMap, Promise promise) {
        Activity currentActivity = this.f26214B.getCurrentActivity();
        if (currentActivity == null) {
            promise.reject("E_ACTIVITY_DOES_NOT_EXIST", "Activity doesn't exist");
            return;
        }
        N(readableMap);
        this.f26240z.f(promise, false);
        L(currentActivity, promise, Collections.singletonList("android.permission.WRITE_EXTERNAL_STORAGE"), new CallableC0481f(currentActivity, Uri.parse(readableMap.getString("path"))));
    }

    public void K(ReadableMap readableMap, Promise promise) {
        Activity currentActivity = this.f26214B.getCurrentActivity();
        if (currentActivity == null) {
            promise.reject("E_ACTIVITY_DOES_NOT_EXIST", "Activity doesn't exist");
            return;
        }
        N(readableMap);
        this.f26240z.f(promise, this.f26216b);
        L(currentActivity, promise, Collections.singletonList("android.permission.WRITE_EXTERNAL_STORAGE"), new e(currentActivity));
    }

    public void j(Promise promise) {
        Activity currentActivity = this.f26214B.getCurrentActivity();
        if (currentActivity == null) {
            promise.reject("E_ACTIVITY_DOES_NOT_EXIST", "Activity doesn't exist");
        } else {
            L(currentActivity, promise, Collections.singletonList("android.permission.WRITE_EXTERNAL_STORAGE"), new a(this, currentActivity, promise));
        }
    }

    public void k(String str, Promise promise) {
        if (str == null) {
            promise.reject("E_ERROR_WHILE_CLEANING_FILES", "Cannot cleanup empty path");
            return;
        }
        Activity currentActivity = this.f26214B.getCurrentActivity();
        if (currentActivity == null) {
            promise.reject("E_ACTIVITY_DOES_NOT_EXIST", "Activity doesn't exist");
        } else {
            L(currentActivity, promise, Collections.singletonList("android.permission.WRITE_EXTERNAL_STORAGE"), new b(str, this, promise));
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        Log.d("RESULT", "onActivityResult");
        if (i10 == 61110) {
            B(activity, i10, i11, intent);
        } else if (i10 == 61111) {
            i(activity, i10, i11, intent);
        } else if (i10 == 69) {
            p(activity, i10, i11, intent);
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }

    public String u(Context context, Uri uri) {
        return uri.getScheme().equals("content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
    }
}
