package f7;

import java.lang.reflect.Method;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f4409a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        d.l(methods, "throwableMethods");
        int length = methods.length;
        int i9 = 0;
        while (true) {
            method = null;
            if (i9 >= length) {
                break;
            }
            Method method2 = methods[i9];
            if (d.c(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                d.l(parameterTypes, "it.parameterTypes");
                if (d.c(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i9++;
        }
        f4409a = method;
        int length2 = methods.length;
        for (int i10 = 0; i10 < length2 && !d.c(methods[i10].getName(), "getSuppressed"); i10++) {
        }
    }
}
