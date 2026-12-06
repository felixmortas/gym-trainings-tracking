package p195o4;

import L.e;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import com.facebook.imagepipeline.image.h;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p047d4.d;
import p182n4.i;
import p182n4.r;
import p285v3.k;
import p337z3.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f33348f = b.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f33349g = {-1, -39};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f33350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PreverificationHelper f33353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final e f33354e;

    public b(i iVar, e eVar, f fVar) {
        this.f33353d = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
        this.f33350a = iVar;
        if (iVar instanceof r) {
            this.f33351b = fVar.a();
            this.f33352c = fVar.b();
        }
        this.f33354e = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7 A[Catch: all -> 0x00a3, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00a8, TRY_LEAVE, TryCatch #8 {IllegalArgumentException -> 0x00a8, RuntimeException -> 0x00a6, blocks: (B:36:0x007d, B:39:0x0087, B:49:0x009f, B:68:0x00c7, B:64:0x00c0, B:65:0x00c3, B:62:0x00ba), top: B:98:0x007d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private p337z3.a c(InputStream inputStream, BitmapFactory.Options options, Rect rect, ColorSpace colorSpace) {
        Bitmap bitmap;
        ByteBuffer byteBufferAllocate;
        Bitmap bitmapDecodeStream;
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        PreverificationHelper preverificationHelper;
        k.g(inputStream);
        int i10 = options.outWidth;
        int iHeight = options.outHeight;
        ?? r10 = i10;
        if (rect != null) {
            int iWidth = rect.width() / options.inSampleSize;
            iHeight = rect.height() / options.inSampleSize;
            r10 = iWidth;
        }
        int i11 = Build.VERSION.SDK_INT;
        boolean z10 = i11 >= 26 && (preverificationHelper = this.f33353d) != null && preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig);
        BitmapRegionDecoder bitmapRegionDecoder = 0;
        try {
            try {
                if (rect != null || !z10) {
                    if (rect != null && z10) {
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    }
                    if (!this.f33351b) {
                        Bitmap bitmap2 = (Bitmap) this.f33350a.get(d(r10, iHeight, options));
                        bitmap = bitmap2;
                        if (bitmap2 == null) {
                            throw new NullPointerException("BitmapPool.get returned null");
                        }
                    }
                    options.inBitmap = bitmap;
                    if (i11 >= 26) {
                        if (colorSpace == null) {
                            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                        }
                        options.inPreferredColorSpace = colorSpace;
                    }
                    byteBufferAllocate = (ByteBuffer) this.f33354e.acquire();
                    if (byteBufferAllocate == null) {
                        byteBufferAllocate = ByteBuffer.allocate(p324y3.b.c());
                    }
                    options.inTempStorage = byteBufferAllocate.array();
                    if (rect != null || bitmap == 0) {
                        bitmapDecodeStream = null;
                    } else {
                        Bitmap.Config config = options.inPreferredConfig;
                        try {
                            if (config != null) {
                                try {
                                    bitmap.reconfigure(r10, iHeight, config);
                                    bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStream, true);
                                    if (bitmapRegionDecoderNewInstance != null) {
                                        try {
                                            bitmapDecodeStream = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
                                        } catch (IOException unused) {
                                            p298w3.a.k(f33348f, "Could not decode region %s, decoding full bitmap instead.", rect);
                                            if (bitmapRegionDecoderNewInstance != null) {
                                                bitmapRegionDecoderNewInstance.recycle();
                                            }
                                            bitmapDecodeStream = null;
                                        }
                                    } else {
                                        bitmapDecodeStream = null;
                                    }
                                    if (bitmapRegionDecoderNewInstance != null) {
                                        bitmapRegionDecoderNewInstance.recycle();
                                    }
                                } catch (IOException unused2) {
                                    bitmapRegionDecoderNewInstance = null;
                                } catch (Throwable th) {
                                    th = th;
                                    if (bitmapRegionDecoder != 0) {
                                        bitmapRegionDecoder.recycle();
                                    }
                                    throw th;
                                }
                            } else {
                                bitmapDecodeStream = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bitmapRegionDecoder = r10;
                        }
                    }
                    if (bitmapDecodeStream == null) {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    }
                    this.f33354e.release(byteBufferAllocate);
                    if (bitmap != 0 || bitmap == bitmapDecodeStream) {
                        return this.f33352c ? p337z3.a.j0(bitmapDecodeStream, a.f33355a) : p337z3.a.j0(bitmapDecodeStream, this.f33350a);
                    }
                    this.f33350a.release(bitmap);
                    if (bitmapDecodeStream != null) {
                        bitmapDecodeStream.recycle();
                    }
                    throw new IllegalStateException();
                }
                options.inMutable = false;
                options.inTempStorage = byteBufferAllocate.array();
                if (rect != null) {
                    bitmapDecodeStream = null;
                } else {
                    bitmapDecodeStream = null;
                }
                if (bitmapDecodeStream == null) {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                }
                this.f33354e.release(byteBufferAllocate);
                if (bitmap != 0) {
                }
                if (this.f33352c) {
                }
            } catch (Throwable th3) {
                this.f33354e.release(byteBufferAllocate);
                throw th3;
            }
        } catch (IllegalArgumentException e10) {
            if (bitmap != 0) {
                this.f33350a.release(bitmap);
            }
            try {
                inputStream.reset();
                Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                if (bitmapDecodeStream2 == null) {
                    throw e10;
                }
                p337z3.a aVarJ0 = p337z3.a.j0(bitmapDecodeStream2, d.a());
                this.f33354e.release(byteBufferAllocate);
                return aVarJ0;
            } catch (IOException unused3) {
                throw e10;
            }
        } catch (RuntimeException e11) {
            if (bitmap != 0) {
                this.f33350a.release(bitmap);
            }
            throw e11;
        }
        bitmap = 0;
        options.inBitmap = bitmap;
        if (i11 >= 26) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
        byteBufferAllocate = (ByteBuffer) this.f33354e.acquire();
        if (byteBufferAllocate == null) {
            byteBufferAllocate = ByteBuffer.allocate(p324y3.b.c());
        }
    }

    private static BitmapFactory.Options e(h hVar, Bitmap.Config config, boolean z10) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = hVar.Y();
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z11 = Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
        if (!z11) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        if (!z10) {
            BitmapFactory.decodeStream(hVar.V(), null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        if (z11) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    @Override // p195o4.d
    public p337z3.a a(h hVar, Bitmap.Config config, Rect rect, int i10, ColorSpace colorSpace) {
        boolean zI0 = hVar.i0(i10);
        BitmapFactory.Options optionsE = e(hVar, config, this.f33351b);
        InputStream inputStreamV = hVar.V();
        k.g(inputStreamV);
        if (hVar.a0() > i10) {
            inputStreamV = new B3.a(inputStreamV, i10);
        }
        if (!zI0) {
            inputStreamV = new B3.b(inputStreamV, f33349g);
        }
        boolean z10 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                p337z3.a aVarC = c(inputStreamV, optionsE, rect, colorSpace);
                try {
                    inputStreamV.close();
                    return aVarC;
                } catch (IOException e10) {
                    e10.printStackTrace();
                    return aVarC;
                }
            } catch (Throwable th) {
                try {
                    inputStreamV.close();
                    throw th;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    throw th;
                }
            }
        } catch (RuntimeException e12) {
            if (!z10) {
                throw e12;
            }
            p337z3.a aVarA = a(hVar, Bitmap.Config.ARGB_8888, rect, i10, colorSpace);
            try {
                inputStreamV.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            return aVarA;
        }
    }

    @Override // p195o4.d
    public p337z3.a b(h hVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsE = e(hVar, config, this.f33351b);
        boolean z10 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return c((InputStream) k.g(hVar.V()), optionsE, rect, colorSpace);
        } catch (RuntimeException e10) {
            if (z10) {
                return b(hVar, Bitmap.Config.ARGB_8888, rect, colorSpace);
            }
            throw e10;
        }
    }

    public abstract int d(int i10, int i11, BitmapFactory.Options options);

    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f33355a = new a();

        private a() {
        }

        @Override // p337z3.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void release(Bitmap bitmap) {
        }
    }
}
