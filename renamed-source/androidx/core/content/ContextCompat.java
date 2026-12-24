// [reconstructed] Original obfuscated name: i2.h
// [reconstructed] Recovered name: androidx.core.content.ContextCompat (confidence: Tinggi)
// [reconstructed] Evidence: `a(Context,String)->int` checkSelfPermission; string `checkOpNoThrow`, `OP_POST_NOTIFICATION`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.core.content;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import h2.p;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ContextCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f5223a = new Object();

    public static int a(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (recovered.q4.KBComposeRuntimeAndroidX.b0() || !TextUtils.equals("androiandroidx.appcompat.app.AppCompatActivityermission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        p pVar = new p(context);
        if (Build.VERSION.SDK_INT < 24) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i9 = applicationInfo.uid;
            try {
                Class<?> cls = Class.forName(AppOpsManager.class.getName());
                Class<?> cls2 = Integer.TYPE;
                if (((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i9), packageName)).intValue() == 0) {
                    return 0;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
                return 0;
            }
        } else if (pVar.f4809a.areNotificationsEnabled()) {
            return 0;
        }
        return -1;
    }

    public static int b(Context context, int i9) {
        return Build.VERSION.SDK_INT >= 23 ? d.a(context, i9) : context.getResources().getColor(i9);
    }

    public static ColorStateList c(Context context, int i9) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        j2.k kVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        j2.l lVar = new j2.l(resources, theme);
        synchronized (j2.p.f5654c) {
            try {
                SparseArray sparseArray = (SparseArray) j2.p.f5653b.get(lVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (kVar = (j2.k) sparseArray.get(i9)) == null) {
                    colorStateList = null;
                } else {
                    if (kVar.f5642b.equals(resources.getConfiguration())) {
                        if (theme != null || kVar.f5643c != 0) {
                            if (theme == null || kVar.f5643c != theme.hashCode()) {
                            }
                        }
                        colorStateList = kVar.f5641a;
                    }
                    sparseArray.remove(i9);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = j2.p.f5652a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i9, typedValue, true);
        int i10 = typedValue.type;
        if (i10 < 28 || i10 > 31) {
            try {
                colorStateListA = j2.c.a(resources, resources.getXml(i9), theme);
            } catch (Exception e9) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e9);
            }
        }
        if (colorStateListA == null) {
            return Build.VERSION.SDK_INT >= 23 ? j2.j.b(resources, i9, theme) : resources.getColorStateList(i9);
        }
        j2.p.a(lVar, i9, colorStateListA, theme);
        return colorStateListA;
    }
}
