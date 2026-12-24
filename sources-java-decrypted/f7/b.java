package f7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        d.m(th, "cause");
        d.m(th2, "exception");
        Method method = a.f4409a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public m7.d b() {
        return new m7.b();
    }
}
