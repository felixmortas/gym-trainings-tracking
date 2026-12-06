package p182n4;

import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import com.facebook.imagepipeline.memory.c;
import com.facebook.imagepipeline.memory.e;
import java.lang.reflect.InvocationTargetException;
import p285v3.k;
import p324y3.a;
import p324y3.d;
import p324y3.i;
import p324y3.l;

/* JADX INFO: loaded from: classes.dex */
public class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f32491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f32492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f32493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f32494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f32495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f32496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f32497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f32498h;

    public E(C c10) {
        this.f32491a = (C) k.g(c10);
    }

    private e a() {
        if (this.f32492b == null) {
            try {
                this.f32492b = (e) AshmemMemoryChunkPool.class.getConstructor(d.class, F.class, G.class).newInstance(this.f32491a.i(), this.f32491a.g(), this.f32491a.h());
            } catch (ClassNotFoundException unused) {
                this.f32492b = null;
            } catch (IllegalAccessException unused2) {
                this.f32492b = null;
            } catch (InstantiationException unused3) {
                this.f32492b = null;
            } catch (NoSuchMethodException unused4) {
                this.f32492b = null;
            } catch (InvocationTargetException unused5) {
                this.f32492b = null;
            }
        }
        return this.f32492b;
    }

    private e e(int i10) {
        if (i10 == 0) {
            return f();
        }
        if (i10 == 1) {
            return c();
        }
        if (i10 == 2) {
            return a();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    public i b() {
        byte b10;
        if (this.f32493c == null) {
            switch (this.f32491a.e()) {
                case "legacy_default_params":
                    b10 = 3;
                    break;
                case "legacy":
                    b10 = 4;
                    break;
                case "experimental":
                    b10 = 2;
                    break;
                case "dummy_with_tracking":
                    b10 = 1;
                    break;
                case "dummy":
                    b10 = 0;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                this.f32493c = new r();
            } else if (b10 == 1) {
                this.f32493c = new s();
            } else if (b10 == 2) {
                this.f32493c = new u(this.f32491a.b(), this.f32491a.a(), A.h(), this.f32491a.m() ? this.f32491a.i() : null);
            } else if (b10 != 3) {
                this.f32493c = new c(this.f32491a.i(), this.f32491a.c(), this.f32491a.d(), this.f32491a.l());
            } else {
                this.f32493c = new c(this.f32491a.i(), n.a(), this.f32491a.d(), this.f32491a.l());
            }
        }
        return this.f32493c;
    }

    public e c() {
        if (this.f32494d == null) {
            try {
                this.f32494d = (e) BufferMemoryChunkPool.class.getConstructor(d.class, F.class, G.class).newInstance(this.f32491a.i(), this.f32491a.g(), this.f32491a.h());
            } catch (ClassNotFoundException unused) {
                this.f32494d = null;
            } catch (IllegalAccessException unused2) {
                this.f32494d = null;
            } catch (InstantiationException unused3) {
                this.f32494d = null;
            } catch (NoSuchMethodException unused4) {
                this.f32494d = null;
            } catch (InvocationTargetException unused5) {
                this.f32494d = null;
            }
        }
        return this.f32494d;
    }

    public int d() {
        return this.f32491a.f().f32505g;
    }

    public e f() {
        if (this.f32495e == null) {
            try {
                this.f32495e = (e) NativeMemoryChunkPool.class.getConstructor(d.class, F.class, G.class).newInstance(this.f32491a.i(), this.f32491a.g(), this.f32491a.h());
            } catch (ClassNotFoundException e10) {
                p298w3.a.n("PoolFactory", "", e10);
                this.f32495e = null;
            } catch (IllegalAccessException e11) {
                p298w3.a.n("PoolFactory", "", e11);
                this.f32495e = null;
            } catch (InstantiationException e12) {
                p298w3.a.n("PoolFactory", "", e12);
                this.f32495e = null;
            } catch (NoSuchMethodException e13) {
                p298w3.a.n("PoolFactory", "", e13);
                this.f32495e = null;
            } catch (InvocationTargetException e14) {
                p298w3.a.n("PoolFactory", "", e14);
                this.f32495e = null;
            }
        }
        return this.f32495e;
    }

    public i g(int i10) {
        if (this.f32496f == null) {
            e eVarE = e(i10);
            k.h(eVarE, "failed to get pool for chunk type: " + i10);
            this.f32496f = new z(eVarE, h());
        }
        return this.f32496f;
    }

    public l h() {
        if (this.f32497g == null) {
            this.f32497g = new l(i());
        }
        return this.f32497g;
    }

    public a i() {
        if (this.f32498h == null) {
            this.f32498h = new com.facebook.imagepipeline.memory.d(this.f32491a.i(), this.f32491a.j(), this.f32491a.k());
        }
        return this.f32498h;
    }
}
