package Pb;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface b extends a {
    Object call(Object... objArr);

    Object callBy(Map map);

    String getName();

    List getParameters();

    m getReturnType();

    List getTypeParameters();

    n getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
