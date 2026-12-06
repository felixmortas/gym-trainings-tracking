package S3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.drawee.drawable.RunnableC1383b;
import com.facebook.drawee.drawable.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Drawable a(Context context, TypedArray typedArray, int i10) {
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getDrawable(resourceId);
    }

    private static e b(b bVar) {
        if (bVar.s() == null) {
            bVar.J(new e());
        }
        return bVar.s();
    }

    public static q c(TypedArray typedArray, int i10) {
        switch (typedArray.getInt(i10, -2)) {
            case -1:
                return null;
            case 0:
                return q.f19517a;
            case 1:
                return q.f19520d;
            case 2:
                return q.f19521e;
            case 3:
                return q.f19522f;
            case 4:
                return q.f19523g;
            case 5:
                return q.f19524h;
            case 6:
                return q.f19525i;
            case 7:
                return q.f19526j;
            case 8:
                return q.f19527k;
            default:
                throw new RuntimeException("XML attribute not specified!");
        }
    }

    public static b d(Context context, AttributeSet attributeSet) throws Throwable {
        if (p221q4.b.d()) {
            p221q4.b.a("GenericDraweeHierarchyBuilder#inflateBuilder");
        }
        b bVarE = e(new b(context.getResources()), context, attributeSet);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
        return bVarE;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01c6 A[PHI: r1 r2 r3
      0x01c6: PHI (r1v18 boolean) = (r1v14 boolean), (r1v20 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r2v13 boolean) = (r2v10 boolean), (r2v15 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r3v9 boolean) = (r3v6 boolean), (r3v11 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    public static b e(b bVar, Context context, AttributeSet attributeSet) throws Throwable {
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i11;
        boolean z14;
        Context context2 = context;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, K3.a.f4239a);
            try {
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                int integer = 0;
                int i12 = 0;
                boolean z15 = true;
                boolean z16 = true;
                boolean z17 = true;
                boolean z18 = true;
                boolean z19 = true;
                boolean z20 = true;
                boolean z21 = true;
                boolean z22 = true;
                int dimensionPixelSize = 0;
                while (i12 < indexCount) {
                    try {
                        int index = typedArrayObtainStyledAttributes.getIndex(i12);
                        if (index == K3.a.f4240b) {
                            bVar.v(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4246h) {
                            bVar.C(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4248j) {
                            bVar.E(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4250l) {
                            bVar.F(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4242d) {
                            bVar.y(typedArrayObtainStyledAttributes.getInt(index, 0));
                        } else if (index == K3.a.f4237D) {
                            bVar.x(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                        } else if (index == K3.a.f4247i) {
                            bVar.D(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4252n) {
                            bVar.H(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4253o) {
                            bVar.I(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4243e) {
                            bVar.z(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4244f) {
                            bVar.A(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4251m) {
                            bVar.G(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4249k) {
                            integer = typedArrayObtainStyledAttributes.getInteger(index, integer);
                        } else if (index == K3.a.f4241c) {
                            bVar.w(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4245g) {
                            bVar.B(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == K3.a.f4254p) {
                            b(bVar).t(typedArrayObtainStyledAttributes.getBoolean(index, false));
                        } else if (index == K3.a.f4264z) {
                            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dimensionPixelSize);
                        } else {
                            int i13 = dimensionPixelSize;
                            if (index == K3.a.f4260v) {
                                z15 = typedArrayObtainStyledAttributes.getBoolean(index, z15);
                            } else if (index == K3.a.f4261w) {
                                z17 = typedArrayObtainStyledAttributes.getBoolean(index, z17);
                            } else if (index == K3.a.f4256r) {
                                z21 = typedArrayObtainStyledAttributes.getBoolean(index, z21);
                            } else if (index == K3.a.f4257s) {
                                z19 = typedArrayObtainStyledAttributes.getBoolean(index, z19);
                            } else if (index == K3.a.f4262x) {
                                z16 = typedArrayObtainStyledAttributes.getBoolean(index, z16);
                            } else if (index == K3.a.f4259u) {
                                z18 = typedArrayObtainStyledAttributes.getBoolean(index, z18);
                            } else if (index == K3.a.f4258t) {
                                z22 = typedArrayObtainStyledAttributes.getBoolean(index, z22);
                            } else {
                                if (index == K3.a.f4255q) {
                                    z20 = typedArrayObtainStyledAttributes.getBoolean(index, z20);
                                } else if (index == K3.a.f4263y) {
                                    dimensionPixelSize = i13;
                                    b(bVar).q(typedArrayObtainStyledAttributes.getColor(index, 0));
                                } else {
                                    dimensionPixelSize = i13;
                                    if (index == K3.a.f4236C) {
                                        b(bVar).n(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                                    } else if (index == K3.a.f4234A) {
                                        b(bVar).m(typedArrayObtainStyledAttributes.getColor(index, 0));
                                    } else if (index == K3.a.f4235B) {
                                        b(bVar).r(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                                    }
                                }
                                i12++;
                                context2 = context;
                            }
                            dimensionPixelSize = i13;
                        }
                        i12++;
                        context2 = context;
                    } catch (Throwable th) {
                        th = th;
                        typedArrayObtainStyledAttributes.recycle();
                        context.getResources().getConfiguration().getLayoutDirection();
                        throw th;
                    }
                }
                boolean z23 = false;
                typedArrayObtainStyledAttributes.recycle();
                if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
                    z14 = z15 && z18;
                    z10 = z17 && z16;
                    z11 = z19 && z22;
                    if (z21 && z20) {
                        z23 = true;
                    }
                } else {
                    z14 = z15 && z16;
                    z10 = z17 && z18;
                    z11 = z19 && z20;
                    if (z21 && z22) {
                        z23 = true;
                    }
                }
                z13 = z23;
                i10 = integer;
                z12 = z14;
                i11 = dimensionPixelSize;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            z10 = true;
            i10 = 0;
            z11 = true;
            z12 = true;
            z13 = true;
            i11 = 0;
        }
        if (bVar.n() != null && i10 > 0) {
            bVar.F(new RunnableC1383b(bVar.n(), i10));
        }
        if (i11 > 0) {
            b(bVar).o(z12 ? i11 : 0.0f, z10 ? i11 : 0.0f, z11 ? i11 : 0.0f, z13 ? i11 : 0.0f);
        }
        return bVar;
    }
}
