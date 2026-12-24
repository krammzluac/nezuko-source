package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends u0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static v0 f1602w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Application f1603v;

    public v0(Application application) {
        this.f1603v = application;
    }

    @Override // androidx.lifecycle.u0, androidx.lifecycle.w0
    public final t0 a(Class cls) {
        Application application = this.f1603v;
        if (application != null) {
            return b(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    public final t0 b(Class cls, Application application) {
        if (!b.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        try {
            t0 t0Var = (t0) cls.getConstructor(Application.class).newInstance(application);
            v4.d.l(t0Var, "{\n                try {\n…          }\n            }");
            return t0Var;
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        }
    }

    @Override // androidx.lifecycle.u0, androidx.lifecycle.w0
    public final t0 d(Class cls, h3.d dVar) {
        if (this.f1603v != null) {
            return a(cls);
        }
        Application application = (Application) dVar.f4814a.get(u0.f1599s);
        if (application != null) {
            return b(cls, application);
        }
        if (b.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.a(cls);
    }
}
