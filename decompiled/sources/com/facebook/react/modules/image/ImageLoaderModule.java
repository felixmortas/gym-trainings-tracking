package com.facebook.react.modules.image;

import F3.c;
import L3.d;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec;
import com.facebook.imagepipeline.request.b;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.fresco.ReactNetworkImageRequest;
import com.facebook.react.views.image.ReactCallerContextFactory;
import com.facebook.react.views.imagehelper.ImageSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p089g4.C2015t;
import p293vb.H;
import p337z3.a;

/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "ImageLoader")
public final class ImageLoaderModule extends NativeImageLoaderAndroidSpec implements LifecycleEventListener {
    public static final Companion Companion = new Companion(null);
    private static final String ERROR_GET_SIZE_FAILURE = "E_GET_SIZE_FAILURE";
    private static final String ERROR_INVALID_URI = "E_INVALID_URI";
    private static final String ERROR_PREFETCH_FAILURE = "E_PREFETCH_FAILURE";
    public static final String NAME = "ImageLoader";
    private C2015t _imagePipeline;
    private final Object callerContext;
    private ReactCallerContextFactory callerContextFactory;
    private final Object enqueuedRequestMonitor;
    private final SparseArray<c> enqueuedRequests;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = this;
    }

    private final Object getCallerContext() {
        Object orCreateCallerContext;
        ReactCallerContextFactory reactCallerContextFactory = this.callerContextFactory;
        return (reactCallerContextFactory == null || (orCreateCallerContext = reactCallerContextFactory.getOrCreateCallerContext("", "")) == null) ? this.callerContext : orCreateCallerContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2015t getImagePipeline() {
        C2015t c2015t = this._imagePipeline;
        if (c2015t != null) {
            return c2015t;
        }
        C2015t c2015tA = d.a();
        q.f(c2015tA, "getImagePipeline(...)");
        return c2015tA;
    }

    private final void registerRequest(int i10, c cVar) {
        synchronized (this.enqueuedRequestMonitor) {
            this.enqueuedRequests.put(i10, cVar);
            H h10 = H.f36859a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c removeRequest(int i10) {
        c cVar;
        synchronized (this.enqueuedRequestMonitor) {
            cVar = this.enqueuedRequests.get(i10);
            this.enqueuedRequests.remove(i10);
        }
        return cVar;
    }

    private final void setImagePipeline(C2015t c2015t) {
        this._imagePipeline = c2015t;
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void abortRequest(double d10) {
        c cVarRemoveRequest = removeRequest((int) d10);
        if (cVarRemoveRequest != null) {
            cVarRemoveRequest.close();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSize(String str, final Promise promise) {
        q.g(promise, "promise");
        if (str == null || str.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        q.f(reactApplicationContext, "getReactApplicationContext(...)");
        b bVarA = com.facebook.imagepipeline.request.c.x(new ImageSource(reactApplicationContext, str, 0.0d, 0.0d, null, 28, null).getUri()).a();
        q.f(bVarA, "build(...)");
        getImagePipeline().k(bVarA, getCallerContext()).c(new F3.b() { // from class: com.facebook.react.modules.image.ImageLoaderModule$getSize$dataSubscriber$1
            @Override // F3.b
            protected void onFailureImpl(c dataSource) {
                q.g(dataSource, "dataSource");
                promise.reject("E_GET_SIZE_FAILURE", dataSource.b());
            }

            @Override // F3.b
            protected void onNewResultImpl(c dataSource) {
                q.g(dataSource, "dataSource");
                if (dataSource.isFinished()) {
                    a aVar = (a) dataSource.getResult();
                    try {
                        if (aVar == null) {
                            promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        Object objV = aVar.v();
                        q.f(objV, "get(...)");
                        com.facebook.imagepipeline.image.d dVar = (com.facebook.imagepipeline.image.d) objV;
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        q.f(writableMapCreateMap, "createMap(...)");
                        writableMapCreateMap.putInt("width", dVar.getWidth());
                        writableMapCreateMap.putInt("height", dVar.getHeight());
                        promise.resolve(writableMapCreateMap);
                    } catch (Exception e10) {
                        promise.reject("E_GET_SIZE_FAILURE", e10);
                    } finally {
                        a.o(aVar);
                    }
                }
            }
        }, p259t3.a.a());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSizeWithHeaders(String str, ReadableMap readableMap, final Promise promise) {
        q.g(promise, "promise");
        if (str == null || str.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        q.f(reactApplicationContext, "getReactApplicationContext(...)");
        com.facebook.imagepipeline.request.c cVarX = com.facebook.imagepipeline.request.c.x(new ImageSource(reactApplicationContext, str, 0.0d, 0.0d, null, 28, null).getUri());
        q.f(cVarX, "newBuilderWithSource(...)");
        getImagePipeline().k(ReactNetworkImageRequest.Companion.fromBuilderWithHeaders$default(ReactNetworkImageRequest.Companion, cVarX, readableMap, null, 4, null), getCallerContext()).c(new F3.b() { // from class: com.facebook.react.modules.image.ImageLoaderModule$getSizeWithHeaders$dataSubscriber$1
            @Override // F3.b
            protected void onFailureImpl(c dataSource) {
                q.g(dataSource, "dataSource");
                promise.reject("E_GET_SIZE_FAILURE", dataSource.b());
            }

            @Override // F3.b
            protected void onNewResultImpl(c dataSource) {
                q.g(dataSource, "dataSource");
                if (dataSource.isFinished()) {
                    a aVar = (a) dataSource.getResult();
                    try {
                        if (aVar == null) {
                            promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        Object objV = aVar.v();
                        q.f(objV, "get(...)");
                        com.facebook.imagepipeline.image.d dVar = (com.facebook.imagepipeline.image.d) objV;
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        q.f(writableMapCreateMap, "createMap(...)");
                        writableMapCreateMap.putInt("width", dVar.getWidth());
                        writableMapCreateMap.putInt("height", dVar.getHeight());
                        promise.resolve(writableMapCreateMap);
                    } catch (Exception e10) {
                        promise.reject("E_GET_SIZE_FAILURE", e10);
                    } finally {
                        a.o(aVar);
                    }
                }
            }
        }, p259t3.a.a());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        synchronized (this.enqueuedRequestMonitor) {
            try {
                int size = this.enqueuedRequests.size();
                for (int i10 = 0; i10 < size; i10++) {
                    c cVarValueAt = this.enqueuedRequests.valueAt(i10);
                    q.f(cVarValueAt, "valueAt(...)");
                    cVarValueAt.close();
                }
                this.enqueuedRequests.clear();
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void prefetchImage(String str, double d10, final Promise promise) {
        q.g(promise, "promise");
        final int i10 = (int) d10;
        if (str == null || str.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot prefetch an image for an empty URI");
            return;
        }
        b bVarA = com.facebook.imagepipeline.request.c.x(Uri.parse(str)).a();
        q.f(bVarA, "build(...)");
        c cVarB = getImagePipeline().B(bVarA, getCallerContext());
        F3.b bVar = new F3.b() { // from class: com.facebook.react.modules.image.ImageLoaderModule$prefetchImage$prefetchSubscriber$1
            @Override // F3.b
            protected void onFailureImpl(c dataSource) {
                q.g(dataSource, "dataSource");
                try {
                    this.this$0.removeRequest(i10);
                    promise.reject("E_PREFETCH_FAILURE", dataSource.b());
                } finally {
                    dataSource.close();
                }
            }

            @Override // F3.b
            protected void onNewResultImpl(c dataSource) {
                q.g(dataSource, "dataSource");
                if (dataSource.isFinished()) {
                    try {
                        this.this$0.removeRequest(i10);
                        promise.resolve(Boolean.TRUE);
                    } catch (Exception e10) {
                        promise.reject("E_PREFETCH_FAILURE", e10);
                    } finally {
                        dataSource.close();
                    }
                }
            }
        };
        registerRequest(i10, cVarB);
        cVarB.c(bVar, p259t3.a.a());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void queryCache(final ReadableArray uris, final Promise promise) {
        q.g(uris, "uris");
        q.g(promise, "promise");
        new GuardedAsyncTask<Void, Void>(getReactApplicationContext()) { // from class: com.facebook.react.modules.image.ImageLoaderModule.queryCache.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.react.bridge.GuardedAsyncTask
            public void doInBackgroundGuarded(Void... params) {
                q.g(params, "params");
                WritableMap writableMapCreateMap = Arguments.createMap();
                q.f(writableMapCreateMap, "createMap(...)");
                C2015t imagePipeline = ImageLoaderModule.this.getImagePipeline();
                int size = uris.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String string = uris.getString(i10);
                    if (string != null && string.length() != 0) {
                        Uri uri = Uri.parse(string);
                        if (imagePipeline.t(uri)) {
                            writableMapCreateMap.putString(string, "memory");
                        } else if (imagePipeline.v(uri)) {
                            writableMapCreateMap.putString(string, "disk");
                        }
                    }
                }
                promise.resolve(writableMapCreateMap);
            }
        }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext, Object obj) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext, C2015t imagePipeline, ReactCallerContextFactory callerContextFactory) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        q.g(imagePipeline, "imagePipeline");
        q.g(callerContextFactory, "callerContextFactory");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContextFactory = callerContextFactory;
        setImagePipeline(imagePipeline);
        this.callerContext = null;
    }
}
