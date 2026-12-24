package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class u0 implements w0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final u0 f1599s = new u0();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final u0 f1600t = new u0();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static u0 f1601u;

    @Override // androidx.lifecycle.w0
    public t0 a(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            v4.d.l(objNewInstance, "{\n                modelC…wInstance()\n            }");
            return (t0) objNewInstance;
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        }
    }

    @Override // androidx.lifecycle.w0
    public t0 d(Class cls, h3.d dVar) {
        return a(cls);
    }
}
