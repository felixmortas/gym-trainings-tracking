package com.google.android.gms.internal.play_billing;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1647h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f21710a;

    static {
        char[] cArr = new char[80];
        f21710a = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String a(InterfaceC1637f2 interfaceC1637f2, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        d(interfaceC1637f2, sb2, 0);
        return sb2.toString();
    }

    static void b(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        c(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            AbstractC1681o1 abstractC1681o1 = AbstractC1681o1.f21763b;
            sb2.append(AbstractC1706t2.a(new C1671m1(((String) obj).getBytes(P1.f21489a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC1681o1) {
            sb2.append(": \"");
            sb2.append(AbstractC1706t2.a((AbstractC1681o1) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof J1) {
            sb2.append(" {");
            d((J1) obj, sb2, i10 + 2);
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            c(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        int i12 = i10 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        b(sb2, i12, SubscriberAttributeKt.JSON_NAME_KEY, entry.getKey());
        b(sb2, i12, "value", entry.getValue());
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        c(i10, sb2);
        sb2.append("}");
    }

    private static void c(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f21710a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    private static void d(InterfaceC1637f2 interfaceC1637f2, StringBuilder sb2, int i10) {
        int i11;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC1637f2.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith(com.amazon.a.a.o.b.au)) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), J1.v(method2, interfaceC1637f2, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), J1.v(method, interfaceC1637f2, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey(com.amazon.a.a.o.b.au.concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objV = J1.v(method4, interfaceC1637f2, new Object[0]);
                    if (method5 == null) {
                        if (objV instanceof Boolean) {
                            if (((Boolean) objV).booleanValue()) {
                                b(sb2, i10, strSubstring, objV);
                            }
                        } else if (objV instanceof Integer) {
                            if (((Integer) objV).intValue() != 0) {
                                b(sb2, i10, strSubstring, objV);
                            }
                        } else if (objV instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objV).floatValue()) != 0) {
                                b(sb2, i10, strSubstring, objV);
                            }
                        } else if (!(objV instanceof Double)) {
                            if (objV instanceof String) {
                                zEquals = objV.equals("");
                            } else if (objV instanceof AbstractC1681o1) {
                                zEquals = objV.equals(AbstractC1681o1.f21763b);
                            } else if (objV instanceof InterfaceC1637f2) {
                                if (objV != ((InterfaceC1637f2) objV).a()) {
                                    b(sb2, i10, strSubstring, objV);
                                }
                            } else if (!(objV instanceof Enum) || ((Enum) objV).ordinal() != 0) {
                                b(sb2, i10, strSubstring, objV);
                            }
                            if (!zEquals) {
                                b(sb2, i10, strSubstring, objV);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objV).doubleValue()) != 0) {
                            b(sb2, i10, strSubstring, objV);
                        }
                    } else if (((Boolean) J1.v(method5, interfaceC1637f2, new Object[0])).booleanValue()) {
                        b(sb2, i10, strSubstring, objV);
                    }
                }
            }
            i11 = 3;
        }
        C1720w2 c1720w2 = ((J1) interfaceC1637f2).zzc;
        if (c1720w2 != null) {
            c1720w2.i(sb2, i10);
        }
    }
}
