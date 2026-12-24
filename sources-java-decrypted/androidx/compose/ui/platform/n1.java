package androidx.compose.ui.platform;

import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class n1 implements c7.i, p1.c, e2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ n1 f1050s = new n1();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ n1 f1051t = new n1();

    public static final boolean a() {
        Class cls = AndroidComposeView.H0;
        try {
            if (AndroidComposeView.H0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                AndroidComposeView.H0 = cls2;
                AndroidComposeView.I0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = AndroidComposeView.I0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void b(View view) {
        Field declaredField;
        v4.d.m(view, "view");
        try {
            if (!k2.J) {
                k2.J = true;
                if (Build.VERSION.SDK_INT < 28) {
                    k2.H = View.class.getDeclaredMethod("updateDisplayListIfDirty", new Class[0]);
                    declaredField = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    k2.H = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    declaredField = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                k2.I = declaredField;
                Method method = k2.H;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = k2.I;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = k2.I;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = k2.H;
            if (method2 != null) {
                method2.invoke(view, new Object[0]);
            }
        } catch (Throwable unused) {
            k2.K = true;
        }
    }
}
