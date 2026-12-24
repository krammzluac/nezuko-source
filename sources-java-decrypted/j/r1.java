package j;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f5477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f5478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f5479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Field f5480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f5481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Field f5482f;

    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z;
        try {
            Class<?> cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", new Class[0]);
            try {
                field = cls.getField("left");
                try {
                    field2 = cls.getField("top");
                    try {
                        field3 = cls.getField("right");
                        try {
                            field4 = cls.getField("bottom");
                            z = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                            field4 = null;
                            z = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                        field3 = null;
                    }
                } catch (ClassNotFoundException unused3) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f5478b = method;
                        f5479c = field;
                        f5480d = field2;
                        f5481e = field3;
                        f5482f = field4;
                        f5477a = true;
                        return;
                    }
                    f5478b = null;
                    f5479c = null;
                    f5480d = null;
                    f5481e = null;
                    f5482f = null;
                    f5477a = false;
                } catch (NoSuchFieldException unused4) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f5478b = method;
                        f5479c = field;
                        f5480d = field2;
                        f5481e = field3;
                        f5482f = field4;
                        f5477a = true;
                        return;
                    }
                    f5478b = null;
                    f5479c = null;
                    f5480d = null;
                    f5481e = null;
                    f5482f = null;
                    f5477a = false;
                } catch (NoSuchMethodException unused5) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f5478b = method;
                        f5479c = field;
                        f5480d = field2;
                        f5481e = field3;
                        f5482f = field4;
                        f5477a = true;
                        return;
                    }
                    f5478b = null;
                    f5479c = null;
                    f5480d = null;
                    f5481e = null;
                    f5482f = null;
                    f5477a = false;
                }
            } catch (ClassNotFoundException unused6) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    f5478b = method;
                    f5479c = field;
                    f5480d = field2;
                    f5481e = field3;
                    f5482f = field4;
                    f5477a = true;
                    return;
                }
                f5478b = null;
                f5479c = null;
                f5480d = null;
                f5481e = null;
                f5482f = null;
                f5477a = false;
            } catch (NoSuchFieldException unused7) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    f5478b = method;
                    f5479c = field;
                    f5480d = field2;
                    f5481e = field3;
                    f5482f = field4;
                    f5477a = true;
                    return;
                }
                f5478b = null;
                f5479c = null;
                f5480d = null;
                f5481e = null;
                f5482f = null;
                f5477a = false;
            } catch (NoSuchMethodException unused8) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    f5478b = method;
                    f5479c = field;
                    f5480d = field2;
                    f5481e = field3;
                    f5482f = field4;
                    f5477a = true;
                    return;
                }
                f5478b = null;
                f5479c = null;
                f5480d = null;
                f5481e = null;
                f5482f = null;
                f5477a = false;
            }
        } catch (ClassNotFoundException unused9) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused10) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused11) {
            method = null;
            field = null;
        }
        if (z) {
            f5478b = method;
            f5479c = field;
            f5480d = field2;
            f5481e = field3;
            f5482f = field4;
            f5477a = true;
            return;
        }
        f5478b = null;
        f5479c = null;
        f5480d = null;
        f5481e = null;
        f5482f = null;
        f5477a = false;
    }
}
