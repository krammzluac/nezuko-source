// [reconstructed] Original obfuscated name: s0.z
// [reconstructed] Recovered name: recovered.s0.GraphicsShapeHolderCanvas (confidence: Tinggi (bucket))
// [reconstructed] Evidence: field `f8414a` = RectangleShape; string `insertReorderBarrier`, `canvas`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s0;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import androidx.compose.ui.graphics.RectangleShape;

/* JADX INFO: loaded from: classes.dex */
public abstract class GraphicsShapeHolderCanvas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f8414a = new l0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f8415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f8416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f8417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f8418e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f8419f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f8420g = 0;

    public static void a(Canvas canvas, boolean z) {
        Method method;
        Method declaredMethod;
        recovered.v4.DiDalamnyaXLong.m(canvas, "canvas");
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            q.f8396a.a(canvas, z);
            return;
        }
        if (!f8417d) {
            try {
                if (i9 == 28) {
                    Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f8415b = (Method) declaredMethod2.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    declaredMethod = (Method) declaredMethod2.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f8415b = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                    declaredMethod = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                }
                f8416c = declaredMethod;
                Method method2 = f8415b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f8416c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f8417d = true;
        }
        if (z) {
            try {
                Method method4 = f8415b;
                if (method4 != null) {
                    method4.invoke(canvas, new Object[0]);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = f8416c) == null) {
            return;
        }
        methorecovered.d.AndroidxAppcompatAppAlertDialognvoke(canvas, new Object[0]);
    }

    public static final boolean b(int i9, int i10) {
        return i9 == i10;
    }

    public static final boolean c(int i9, int i10) {
        return i9 == i10;
    }

    public static final long d(float[] fArr, long j5) {
        float fC = r0.c.c(j5);
        float fD = r0.c.d(j5);
        float f9 = 1 / (((fArr[7] * fD) + (fArr[3] * fC)) + fArr[15]);
        if (Float.isInfinite(f9) || Float.isNaN(f9)) {
            f9 = 0.0f;
        }
        return recovered.s7.KBCoroutinesJobChannel.f(((fArr[4] * fD) + (fArr[0] * fC) + fArr[12]) * f9, ((fArr[5] * fD) + (fArr[1] * fC) + fArr[13]) * f9);
    }

    public static final void e(float[] fArr, r0.b bVar) {
        long jD = d(fArr, recovered.s7.KBCoroutinesJobChannel.f(bVar.f7779a, bVar.f7780b));
        long jD2 = d(fArr, recovered.s7.KBCoroutinesJobChannel.f(bVar.f7779a, bVar.f7782d));
        long jD3 = d(fArr, recovered.s7.KBCoroutinesJobChannel.f(bVar.f7781c, bVar.f7780b));
        long jD4 = d(fArr, recovered.s7.KBCoroutinesJobChannel.f(bVar.f7781c, bVar.f7782d));
        bVar.f7779a = Math.min(Math.min(r0.c.c(jD), r0.c.c(jD2)), Math.min(r0.c.c(jD3), r0.c.c(jD4)));
        bVar.f7780b = Math.min(Math.min(r0.c.d(jD), r0.c.d(jD2)), Math.min(r0.c.d(jD3), r0.c.d(jD4)));
        bVar.f7781c = Math.max(Math.max(r0.c.c(jD), r0.c.c(jD2)), Math.max(r0.c.c(jD3), r0.c.c(jD4)));
        bVar.f7782d = Math.max(Math.max(r0.c.d(jD), r0.c.d(jD2)), Math.max(r0.c.d(jD3), r0.c.d(jD4)));
    }

    public static final void f(float[] fArr) {
        int i9 = 0;
        while (i9 < 4) {
            int i10 = 0;
            while (i10 < 4) {
                fArr[(i10 * 4) + i9] = i9 == i10 ? 1.0f : 0.0f;
                i10++;
            }
            i9++;
        }
    }

    public static void g(float[] fArr, float f9, float f10) {
        float f11 = (fArr[8] * 0.0f) + (fArr[4] * f10) + (fArr[0] * f9) + fArr[12];
        float f12 = (fArr[9] * 0.0f) + (fArr[5] * f10) + (fArr[1] * f9) + fArr[13];
        float f13 = (fArr[10] * 0.0f) + (fArr[6] * f10) + (fArr[2] * f9) + fArr[14];
        float f14 = (fArr[11] * 0.0f) + (fArr[7] * f10) + (fArr[3] * f9) + fArr[15];
        fArr[12] = f11;
        fArr[13] = f12;
        fArr[14] = f13;
        fArr[15] = f14;
    }
}
