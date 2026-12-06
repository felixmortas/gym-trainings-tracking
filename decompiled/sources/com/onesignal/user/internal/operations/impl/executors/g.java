package com.onesignal.user.internal.operations.impl.executors;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;
import p010a9.k;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f26091a = new g();

    private g() {
    }

    public final W8.f a(p010a9.d operation, W8.f propertiesObject) {
        q.g(operation, "operation");
        q.g(propertiesObject, "propertiesObject");
        Map mapF = propertiesObject.f();
        Map mapZ = mapF != null ? L.z(mapF) : null;
        if (mapZ == null) {
            mapZ = new LinkedHashMap();
        }
        Map map = mapZ;
        map.put(operation.getKey(), null);
        return new W8.f(map, propertiesObject.c(), propertiesObject.g(), propertiesObject.a(), propertiesObject.d(), propertiesObject.e());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final W8.f b(p010a9.j operation, W8.f propertiesObject) {
        String string;
        String string2;
        q.g(operation, "operation");
        q.g(propertiesObject, "propertiesObject");
        String property = operation.getProperty();
        Object objValueOf = null;
        switch (property.hashCode()) {
            case -2076227591:
                if (property.equals("timezone")) {
                    Map mapF = propertiesObject.f();
                    String strC = propertiesObject.c();
                    Object value = operation.getValue();
                    return new W8.f(mapF, strC, value != null ? value.toString() : null, propertiesObject.a(), propertiesObject.d(), propertiesObject.e());
                }
                break;
            case -1613589672:
                if (property.equals("language")) {
                    Map mapF2 = propertiesObject.f();
                    Object value2 = operation.getValue();
                    return new W8.f(mapF2, value2 != null ? value2.toString() : null, propertiesObject.g(), propertiesObject.a(), propertiesObject.d(), propertiesObject.e());
                }
                break;
            case -1247204543:
                if (property.equals("locationLatitude")) {
                    Map mapF3 = propertiesObject.f();
                    String strC2 = propertiesObject.c();
                    String strG = propertiesObject.g();
                    String strA = propertiesObject.a();
                    Object value3 = operation.getValue();
                    if (value3 != null && (string = value3.toString()) != null) {
                        objValueOf = Double.valueOf(Double.parseDouble(string));
                    }
                    return new W8.f(mapF3, strC2, strG, strA, objValueOf, propertiesObject.e());
                }
                break;
            case 957831062:
                if (property.equals("country")) {
                    Map mapF4 = propertiesObject.f();
                    String strC3 = propertiesObject.c();
                    String strG2 = propertiesObject.g();
                    Object value4 = operation.getValue();
                    return new W8.f(mapF4, strC3, strG2, value4 != null ? value4.toString() : null, propertiesObject.d(), propertiesObject.e());
                }
                break;
            case 1818387834:
                if (property.equals("locationLongitude")) {
                    Map mapF5 = propertiesObject.f();
                    String strC4 = propertiesObject.c();
                    String strG3 = propertiesObject.g();
                    String strA2 = propertiesObject.a();
                    Double d10 = propertiesObject.d();
                    Object value5 = operation.getValue();
                    if (value5 != null && (string2 = value5.toString()) != null) {
                        objValueOf = Double.valueOf(Double.parseDouble(string2));
                    }
                    return new W8.f(mapF5, strC4, strG3, strA2, d10, objValueOf);
                }
                break;
        }
        return new W8.f(propertiesObject.f(), propertiesObject.c(), propertiesObject.g(), propertiesObject.a(), propertiesObject.d(), propertiesObject.e());
    }

    public final W8.f c(k operation, W8.f propertiesObject) {
        q.g(operation, "operation");
        q.g(propertiesObject, "propertiesObject");
        Map mapF = propertiesObject.f();
        Map mapZ = mapF != null ? L.z(mapF) : null;
        if (mapZ == null) {
            mapZ = new LinkedHashMap();
        }
        Map map = mapZ;
        map.put(operation.getKey(), operation.getValue());
        return new W8.f(map, propertiesObject.c(), propertiesObject.g(), propertiesObject.a(), propertiesObject.d(), propertiesObject.e());
    }
}
