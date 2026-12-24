package t7;

import android.os.Build;
import c7.j;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import s7.v;
import s7.w;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c7.a implements w {
    private volatile Object _preHandler;

    public b() {
        super(v.f8669s);
        this._preHandler = this;
    }

    @Override // s7.w
    public void e(j jVar, Throwable th) {
        Method declaredMethod;
        int i9 = Build.VERSION.SDK_INT;
        if (26 > i9 || i9 >= 28) {
            return;
        }
        Object obj = this._preHandler;
        if (obj != this) {
            declaredMethod = (Method) obj;
        } else {
            try {
                declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", new Class[0]);
                if (!Modifier.isPublic(declaredMethod.getModifiers()) || !Modifier.isStatic(declaredMethod.getModifiers())) {
                    declaredMethod = null;
                }
            } catch (Throwable unused) {
            }
            this._preHandler = declaredMethod;
        }
        Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, new Object[0]) : null;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
    }
}
