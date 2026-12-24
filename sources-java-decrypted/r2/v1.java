package r2;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public abstract class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f7906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f7907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f7908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f7909d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f7906a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f7907b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f7908c = declaredField3;
            declaredField3.setAccessible(true);
            f7909d = true;
        } catch (ReflectiveOperationException e9) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e9.getMessage(), e9);
        }
    }
}
