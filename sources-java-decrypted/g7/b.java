package g7;

import java.lang.reflect.InvocationTargetException;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public class b extends f7.b {
    @Override // f7.b
    public final void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        d.m(th, "cause");
        d.m(th2, "exception");
        Integer num = a.f4692a;
        if (num == null || num.intValue() >= 19) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
