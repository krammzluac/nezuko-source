// [reconstructed] Original obfuscated name: i8.d
// [reconstructed] Recovered name: recovered.i8.Emoji2ComposeAnimationMaterial (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `androidx.content.action.LOAD_EMOJI_FONT`, `emojicompat-emoji-font`, `cubic-bezier`, `Filled.DisplaySettings`; `d.B()` = ikon DisplaySettings, `d.Z(150,null,6)` = tween
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.i8;

import android.animation.TimeInterpolator;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.compose.ui.platform.n1;
import androidx.emoji2.text.u;
import androidx.emoji2.text.v;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import recovered.c0.PathBuilderVector;
import com.nezukosamp.game.R;
import f6.t;
import j7.s;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n0.p;
import q.c1;
import q.f1;
import recovered.q.AnimateAsStateKt1;
import q.h1;
import q.m0;
import q.n0;
import q.o0;
import q.q;
import q.q0;
import q.r0;
import q.s0;
import q.t0;
import q.v0;
import q.w;
import q.w0;
import q.y;
import q.y0;
import q.z;
import r2.k0;
import r2.x0;
import androidx.compose.ui.graphics.SolidColor;
import recovered.s0.AndroidxComposeUiGraphics;
import recovered.w0.VectorStatikKosong;
import w0.o;
import recovered.w4.FirebaseAnalyticsAndroidXDrawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Emoji2ComposeAnimationMaterial {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f5240a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f5241b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f5242c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f5243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static androidx.compose.ui.graphics.vector.ImageVector f5244e;

    public static int A(View view, int i9) {
        Context context = view.getContext();
        TypedValue typedValueH0 = recovered.v4.DiDalamnyaXLong.h0(i9, view.getContext(), view.getClass().getCanonicalName());
        int i10 = typedValueH0.resourceId;
        return i10 != 0 ? androidx.core.content.ContextCompat.b(context, i10) : typedValueH0.data;
    }

    public static final androidx.compose.ui.graphics.vector.ImageVector B() {
        androidx.compose.ui.graphics.vector.ImageVector eVar = f5244e;
        if (eVar != null) {
            return eVar;
        }
        recovered.w0.ImageVectorBuilder dVar = new recovered.w0.ImageVectorBuilder("Filled.DisplaySettings");
        int i9 = b1.f9434a;
        long j5 = r.f8397b;
        g0 g0Var = new g0(j5);
        r1 r1Var = new r1(0);
        r1Var.i(20.0f, 3.0f);
        r1Var.e(4.0f);
        r1Var.c(2.89f, 3.0f, 2.0f, 3.89f, 2.0f, 5.0f);
        r1Var.m(12.0f);
        r1Var.d(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        r1Var.f(4.0f);
        r1Var.m(2.0f);
        r1Var.f(8.0f);
        r1Var.m(-2.0f);
        r1Var.f(4.0f);
        r1Var.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r1Var.l(5.0f);
        r1Var.c(22.0f, 3.89f, 21.1f, 3.0f, 20.0f, 3.0f);
        r1Var.b();
        r1Var.i(20.0f, 17.0f);
        r1Var.e(4.0f);
        r1Var.l(5.0f);
        r1Var.f(16.0f);
        r1Var.l(17.0f);
        r1Var.b();
        recovered.w0.ImageVectorBuilder.a(dVar, r1Var.f2607a, g0Var);
        g0 g0Var2 = new g0(j5);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new w0.l(6.0f, 8.25f));
        arrayList.add(new o(8.0f));
        arrayList.add(new w0.r(1.5f));
        arrayList.add(new o(-8.0f));
        w0.h hVar = w0.h.f9513b;
        arrayList.add(hVar);
        recovered.w0.ImageVectorBuilder.a(dVar, arrayList, g0Var2);
        g0 g0Var3 = new g0(j5);
        r1 r1Var2 = new r1(0);
        r1Var2.i(16.5f, 9.75f);
        r1Var2.h(1.5f, 0.0f);
        r1Var2.h(0.0f, -1.5f);
        r1Var2.h(-1.5f, 0.0f);
        r1Var2.h(0.0f, -1.25f);
        r1Var2.h(-1.5f, 0.0f);
        r1Var2.h(0.0f, 4.0f);
        r1Var2.h(1.5f, 0.0f);
        r1Var2.b();
        recovered.w0.ImageVectorBuilder.a(dVar, r1Var2.f2607a, g0Var3);
        g0 g0Var4 = new g0(j5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new w0.l(10.0f, 12.25f));
        arrayList2.add(new o(8.0f));
        arrayList2.add(new w0.r(1.5f));
        arrayList2.add(new o(-8.0f));
        arrayList2.add(hVar);
        recovered.w0.ImageVectorBuilder.a(dVar, arrayList2, g0Var4);
        g0 g0Var5 = new g0(j5);
        r1 r1Var3 = new r1(0);
        r1Var3.i(7.5f, 15.0f);
        r1Var3.h(1.5f, 0.0f);
        r1Var3.h(0.0f, -4.0f);
        r1Var3.h(-1.5f, 0.0f);
        r1Var3.h(0.0f, 1.25f);
        r1Var3.h(-1.5f, 0.0f);
        r1Var3.h(0.0f, 1.5f);
        r1Var3.h(1.5f, 0.0f);
        r1Var3.b();
        recovered.w0.ImageVectorBuilder.a(dVar, r1Var3.f2607a, g0Var5);
        androidx.compose.ui.graphics.vector.ImageVector eVarB = dVar.b();
        f5244e = eVarB;
        return eVarB;
    }

    public static final float C(c7.j jVar) {
        recovered.v4.DiDalamnyaXLong.m(jVar, "<this>");
        p pVar = (p) jVar.f(androidx.compose.ui.Alignment_Companion.A);
        float fT = pVar != null ? pVar.t() : 1.0f;
        if (fT >= 0.0f) {
            return fT;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public static Set D() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static float E(String[] strArr, int i9) {
        float f9 = Float.parseFloat(strArr[i9]);
        if (f9 >= 0.0f && f9 <= 1.0f) {
            return f9;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f9);
    }

    public static boolean F(int i9, Rect rect, Rect rect2) {
        if (i9 == 17) {
            int i10 = rect.right;
            int i11 = rect2.right;
            return (i10 > i11 || rect.left >= i11) && rect.left > rect2.left;
        }
        if (i9 == 33) {
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            return (i12 > i13 || rect.top >= i13) && rect.top > rect2.top;
        }
        if (i9 == 66) {
            int i14 = rect.left;
            int i15 = rect2.left;
            return (i14 < i15 || rect.right <= i15) && rect.right < rect2.right;
        }
        if (i9 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        return (i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom;
    }

    public static boolean G(int i9) {
        if (i9 != 0) {
            ThreadLocal threadLocal = k2.a.f5896a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int iRed = Color.red(i9);
            int iGreen = Color.green(i9);
            int iBlue = Color.blue(i9);
            if (dArr.length != 3) {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
            double d9 = ((double) iRed) / 255.0d;
            double dPow = d9 < 0.04045d ? d9 / 12.92d : Math.pow((d9 + 0.055d) / 1.055d, 2.4d);
            double d10 = ((double) iGreen) / 255.0d;
            double dPow2 = d10 < 0.04045d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
            double d11 = ((double) iBlue) / 255.0d;
            double dPow3 = d11 < 0.04045d ? d11 / 12.92d : Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
            dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
            double d12 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
            dArr[1] = d12;
            dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
            if (d12 / 100.0d > 0.5d) {
                return true;
            }
        }
        return false;
    }

    public static boolean H(String str, String str2) {
        return standroidx.compose.foundation.BorderStroketartsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean I() {
        return e.f5245d;
    }

    public static int J(float f9, int i9, int i10) {
        return k2.a.c(k2.a.e(i10, Math.round(Color.alpha(i10) * f9)), i9);
    }

    public static int K(int i9, Rect rect, Rect rect2) {
        int i10;
        int i11;
        if (i9 == 17) {
            i10 = rect.left;
            i11 = rect2.right;
        } else if (i9 == 33) {
            i10 = rect.top;
            i11 = rect2.bottom;
        } else if (i9 == 66) {
            i10 = rect2.left;
            i11 = rect.right;
        } else {
            if (i9 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i10 = rect2.top;
            i11 = rect.bottom;
        }
        return Math.max(0, i10 - i11);
    }

    public static x5.f L(x5.f fVar) {
        if ((fVar instanceof x5.h) || (fVar instanceof x5.g)) {
            return fVar;
        }
        if (fVar instanceof Serializable) {
            return new x5.g(fVar);
        }
        x5.h hVar = new x5.h();
        hVar.f10594s = fVar;
        return hVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public static int M(int i9, Rect rect, Rect rect2) {
        int iHeight;
        int i10;
        int iHeight2;
        if (i9 == 17) {
            iHeight = (rect.height() / 2) + rect.top;
            i10 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i9 != 33) {
                if (i9 == 66) {
                    iHeight = (rect.height() / 2) + rect.top;
                    i10 = rect2.top;
                    iHeight2 = rect2.height();
                } else if (i9 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
            }
            iHeight = (rect.width() / 2) + rect.left;
            i10 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - ((iHeight2 / 2) + i10));
    }

    public static c7.j N(c7.h hVar, c7.i iVar) {
        recovered.v4.DiDalamnyaXLong.m(iVar, "key");
        return recovered.v4.DiDalamnyaXLong.c(hVar.getKey(), iVar) ? c7.k.f2744s : hVar;
    }

    public static final q O(q qVar) {
        recovered.v4.DiDalamnyaXLong.m(qVar, "<this>");
        q qVarC = qVar.c();
        recovered.v4.DiDalamnyaXLong.k(qVarC, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return qVarC;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a6  */
    public static long R(int i9, String str) {
        int iR = r(0, i9, str, false);
        Matcher matcher = a8.j.f441m.matcher(str);
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int iH0 = -1;
        int i13 = -1;
        int i14 = -1;
        while (iR < i9) {
            int iR2 = r(iR + 1, i9, str, true);
            matcher.region(iR, iR2);
            if (i11 == -1 && matcher.usePattern(a8.j.f441m).matches()) {
                String strGroup = matcher.group(1);
                recovered.v4.DiDalamnyaXLong.l(strGroup, "matcher.group(1)");
                i11 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                recovered.v4.DiDalamnyaXLong.l(strGroup2, "matcher.group(2)");
                i13 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                recovered.v4.DiDalamnyaXLong.l(strGroup3, "matcher.group(3)");
                i14 = Integer.parseInt(strGroup3);
            } else if (i12 == -1 && matcher.usePattern(a8.j.f440l).matches()) {
                String strGroup4 = matcher.group(1);
                recovered.v4.DiDalamnyaXLong.l(strGroup4, "matcher.group(1)");
                i12 = Integer.parseInt(strGroup4);
            } else if (iH0 == -1) {
                Pattern pattern = a8.j.f439k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    recovered.v4.DiDalamnyaXLong.l(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    recovered.v4.DiDalamnyaXLong.l(locale, "Locale.US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    recovered.v4.DiDalamnyaXLong.l(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String strPattern = pattern.pattern();
                    recovered.v4.DiDalamnyaXLong.l(strPattern, "MONTH_PATTERN.pattern()");
                    iH0 = r7.i.H0(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i10 != -1 && matcher.usePattern(a8.j.f438j).matches()) {
                    String strGroup6 = matcher.group(1);
                    recovered.v4.DiDalamnyaXLong.l(strGroup6, "matcher.group(1)");
                    i10 = Integer.parseInt(strGroup6);
                }
            } else if (i10 != -1) {
            }
            iR = r(iR2 + 1, i9, str, false);
        }
        if (70 <= i10 && 99 >= i10) {
            i10 += 1900;
        }
        if (i10 >= 0 && 69 >= i10) {
            i10 += 2000;
        }
        if (!(i10 >= 1601)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (iH0 == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (1 > i12 || 31 < i12) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i11 < 0 || 23 < i11) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i13 < 0 || 59 < i13) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i14 < 0 || 59 < i14) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(b8.c.f2350e);
        gregorianCalendaandroidx.compose.foundation.BorderStrokeetLenient(false);
        gregorianCalendaandroidx.compose.foundation.BorderStrokeet(1, i10);
        gregorianCalendaandroidx.compose.foundation.BorderStrokeet(2, iH0 - 1);
        gregorianCalendaandroidx.compose.foundation.BorderStrokeet(5, i12);
        gregorianCalendaandroidx.compose.foundation.BorderStrokeet(11, i11);
        gregorianCalendaandroidx.compose.foundation.BorderStrokeet(12, i13);
        gregorianCalendaandroidx.compose.foundation.BorderStrokeet(13, i14);
        gregorianCalendaandroidx.compose.foundation.BorderStrokeet(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static b3.b U(MappedByteBuffer mappedByteBuffer) throws IOException {
        long jX;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        d.g0 g0Var = new d.g0(byteBufferDuplicate);
        g0Var.z(4);
        int i9 = ((ByteBuffer) g0Var.f3661t).getShort() & 65535;
        if (i9 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        g0Var.z(6);
        int i10 = 0;
        while (true) {
            if (i10 >= i9) {
                jX = -1;
                break;
            }
            int i11 = ((ByteBuffer) g0Var.f3661t).getInt();
            g0Var.z(4);
            jX = g0Var.x();
            g0Var.z(4);
            if (1835365473 == i11) {
                break;
            }
            i10++;
        }
        if (jX != -1) {
            g0Var.z((int) (jX - ((long) ((ByteBuffer) g0Var.f3661t).position())));
            g0Var.z(12);
            long jX2 = g0Var.x();
            for (int i12 = 0; i12 < jX2; i12++) {
                int i13 = ((ByteBuffer) g0Var.f3661t).getInt();
                long jX3 = g0Var.x();
                g0Var.x();
                if (1164798569 == i13 || 1701669481 == i13) {
                    byteBufferDuplicate.position((int) (jX3 + jX));
                    b3.b bVar = new b3.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f2311b = byteBufferDuplicate;
                    bVar.f2310a = iPosition;
                    int i14 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f2312c = i14;
                    bVar.f2313d = bVar.f2311b.getShort(i14);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static int V(Context context, int i9, int i10) {
        TypedValue typedValueF0 = recovered.v4.DiDalamnyaXLong.f0(context, i9);
        return (typedValueF0 == null || typedValueF0.type != 16) ? i10 : typedValueF0.data;
    }

    public static TimeInterpolator W(Context context, int i9, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!H(strValueOf, "cubic-bezier") && !H(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!H(strValueOf, "cubic-bezier")) {
            if (H(strValueOf, "path")) {
                return t2.a.c(recovered.a6.OkHttpHeadersComposeText.n(strValueOf.substring(5, strValueOf.length() - 1)));
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
        if (strArrSplit.length == 4) {
            return t2.a.b(E(strArrSplit, 0), E(strArrSplit, 1), E(strArrSplit, 2), E(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    public static int X(float f9) {
        if (Float.isNaN(f9)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f9);
    }

    public static m0 Y(float f9, Object obj, int i9) {
        float f10 = (i9 & 1) != 0 ? 1.0f : 0.0f;
        if ((i9 & 2) != 0) {
            f9 = 1500.0f;
        }
        if ((i9 & 4) != 0) {
            obj = null;
        }
        return new m0(f10, f9, obj);
    }

    public static f1 Z(int i9, w wVar, int i10) {
        if ((i10 & 1) != 0) {
            i9 = 300;
        }
        if ((i10 & 4) != 0) {
            wVar = y.f7327a;
        }
        recovered.v4.DiDalamnyaXLong.m(wVar, "easing");
        return new f1(i9, 0, wVar);
    }

    public static q.c a() {
        return new q.c(Float.valueOf(0.0f), h1.f7191a, Float.valueOf(0.01f), 8);
    }

    public static final void a0(q.k kVar, q.m mVar) {
        recovered.v4.DiDalamnyaXLong.m(kVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(mVar, "state");
        mVar.f7243t.a(kVar.f7217e.getValue());
        q qVar = mVar.f7244u;
        q qVar2 = kVar.f7218f;
        recovered.v4.DiDalamnyaXLong.m(qVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(qVar2, "source");
        int iB = qVar.b();
        for (int i9 = 0; i9 < iB; i9++) {
            qVar.e(i9, qVar2.a(i9));
        }
        mVar.f7246w = kVar.f7220h;
        mVar.f7245v = kVar.f7219g;
        mVar.f7247x = ((Boolean) kVar.f7221i.getValue()).booleanValue();
    }

    public static void b(Throwable th, Throwable th2) {
        recovered.v4.DiDalamnyaXLong.m(th, "<this>");
        recovered.v4.DiDalamnyaXLong.m(th2, "exception");
        if (th != th2) {
            f7.c.f4410a.a(th, th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:53:0x0130  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object c(q.m mVar, q.h hVar, long j5, kotlin.jvm.functions.Function1 cVar, kotlin.coroutines.Continuation eVar) {
        o0 o0Var;
        s sVar;
        kotlin.jvm.functions.Function1 cVar2;
        q.m mVar2;
        s sVar2;
        q.k kVar;
        q.k kVar2;
        s0 s0Var;
        q.m mVar3 = mVar;
        q.h hVar2 = hVar;
        if (eVar instanceof o0) {
            o0Var = (o0) eVar;
            int i9 = o0Var.f7266x;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                o0Var.f7266x = i9 - Integer.MIN_VALUE;
            } else {
                o0Var = new o0(eVar);
            }
        } else {
            o0Var = new o0(eVar);
        }
        o0 o0Var2 = o0Var;
        Object obj = o0Var2.f7265w;
        kotlin.coroutines.intrinsics.CoroutineSingletons aVar = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s;
        int i10 = o0Var2.f7266x;
        int i11 = 1;
        if (i10 == 0) {
            c6.w(obj);
            Object objB = hVar2.b(0L);
            q qVarG = hVar2.g(0L);
            s sVar3 = new s();
            if (j5 == Long.MIN_VALUE) {
                try {
                    r0 r0Var = new r0(sVar3, objB, hVar, qVarG, mVar, C(o0Var2.getContext()), cVar);
                    o0Var2.f7261s = mVar3;
                    o0Var2.f7262t = hVar2;
                    cVar2 = cVar;
                    o0Var2.f7263u = cVar2;
                    o0Var2.f7264v = sVar3;
                    o0Var2.f7266x = 1;
                    if (f(hVar2, r0Var, o0Var2) == aVar) {
                        return aVar;
                    }
                    mVar2 = mVar3;
                    sVar = sVar3;
                } catch (CancellationException e9) {
                    e = e9;
                    sVar = sVar3;
                    kVar = (q.k) sVar.f5715s;
                    if (kVar != null) {
                        kVar.f7221i.a(Boolean.FALSE);
                    }
                    kVar2 = (q.k) sVar.f5715s;
                    if (kVar2 != null && kVar2.f7219g == mVar3.f7245v) {
                        mVar3.f7247x = false;
                    }
                    throw e;
                }
            } else {
                cVar2 = cVar;
                try {
                    g1 g1VarD = hVar.d();
                    Object objE = hVar.e();
                    q0 q0Var = new q0(mVar3, i11);
                    sVar2 = sVar3;
                    try {
                        q.k kVar3 = new q.k(objB, g1VarD, qVarG, j5, objE, j5, q0Var);
                        v(kVar3, j5, C(o0Var2.getContext()), hVar, mVar, cVar);
                        sVar2.f5715s = kVar3;
                        mVar2 = mVar3;
                        sVar = sVar2;
                    } catch (CancellationException e10) {
                        e = e10;
                        sVar = sVar2;
                        kVar = (q.k) sVar.f5715s;
                        if (kVar != null) {
                            kVar.f7221i.a(Boolean.FALSE);
                        }
                        kVar2 = (q.k) sVar.f5715s;
                        if (kVar2 != null) {
                            mVar3.f7247x = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e11) {
                    e = e11;
                    sVar2 = sVar3;
                }
            }
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = o0Var2.f7264v;
            kotlin.jvm.functions.Function1 cVar3 = o0Var2.f7263u;
            q.h hVar3 = o0Var2.f7262t;
            mVar2 = o0Var2.f7261s;
            try {
                c6.w(obj);
                cVar2 = cVar3;
                hVar2 = hVar3;
            } catch (CancellationException e12) {
                e = e12;
                mVar3 = mVar2;
                kVar = (q.k) sVar.f5715s;
                if (kVar != null) {
                    kVar.f7221i.a(Boolean.FALSE);
                }
                kVar2 = (q.k) sVar.f5715s;
                if (kVar2 != null) {
                    mVar3.f7247x = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = sVar.f5715s;
            recovered.v4.DiDalamnyaXLong.j(obj2);
            if (!((Boolean) ((q.k) obj2).f7221i.getValue()).booleanValue()) {
                return kotlin.Unit.f10897a;
            }
            s0Var = new s0(sVar, C(o0Var2.getContext()), hVar2, mVar2, cVar2);
            o0Var2.f7261s = mVar2;
            o0Var2.f7262t = hVar2;
            o0Var2.f7263u = cVar2;
            o0Var2.f7264v = sVar;
            o0Var2.f7266x = 2;
        } while (f(hVar2, s0Var, o0Var2) != aVar);
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static boolean Emoji2ComposeAnimationMaterial(int i9, Rect rect, Rect rect2, Rect rect3) {
        int iK;
        int i10;
        int i11;
        boolean zE = e(i9, rect, rect2);
        if (e(i9, rect, rect3) || !zE) {
            return false;
        }
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        if (i9 != 17 && i9 != 66) {
                            iK = K(i9, rect, rect2);
                            if (i9 != 17) {
                                i10 = rect.left;
                                i11 = rect3.left;
                            } else if (i9 != 33) {
                                i10 = rect.top;
                                i11 = rect3.top;
                            } else if (i9 != 66) {
                                i10 = rect3.right;
                                i11 = rect.right;
                            } else {
                                if (i9 == 130) {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                                i10 = rect3.bottom;
                                i11 = rect.bottom;
                            }
                            if (iK < Math.max(1, i10 - i11)) {
                                return true;
                            }
                            return false;
                        }
                    }
                } else if (rect.right <= rect3.left) {
                    if (i9 != 17) {
                        iK = K(i9, rect, rect2);
                        if (i9 != 17) {
                            i10 = rect.left;
                            i11 = rect3.left;
                        } else if (i9 != 33) {
                            i10 = rect.top;
                            i11 = rect3.top;
                        } else if (i9 != 66) {
                            i10 = rect3.right;
                            i11 = rect.right;
                        } else {
                            if (i9 == 130) {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i10 = rect3.bottom;
                            i11 = rect.bottom;
                        }
                        if (iK < Math.max(1, i10 - i11)) {
                            return true;
                        }
                        return false;
                    }
                }
            } else if (rect.top >= rect3.bottom) {
                if (i9 != 17) {
                    iK = K(i9, rect, rect2);
                    if (i9 != 17) {
                        i10 = rect.left;
                        i11 = rect3.left;
                    } else if (i9 != 33) {
                        i10 = rect.top;
                        i11 = rect3.top;
                    } else if (i9 != 66) {
                        i10 = rect3.right;
                        i11 = rect.right;
                    } else {
                        if (i9 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i10 = rect3.bottom;
                        i11 = rect.bottom;
                    }
                    if (iK < Math.max(1, i10 - i11)) {
                        return true;
                    }
                    return false;
                }
            }
        } else if (rect.left >= rect3.right) {
            if (i9 != 17) {
                iK = K(i9, rect, rect2);
                if (i9 != 17) {
                    i10 = rect.left;
                    i11 = rect3.left;
                } else if (i9 != 33) {
                    i10 = rect.top;
                    i11 = rect3.top;
                } else if (i9 != 66) {
                    i10 = rect3.right;
                    i11 = rect.right;
                } else {
                    if (i9 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i10 = rect3.bottom;
                    i11 = rect.bottom;
                }
                if (iK < Math.max(1, i10 - i11)) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static boolean e(int i9, Rect rect, Rect rect2) {
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static final Object f(q.h hVar, kotlin.jvm.functions.Function1 cVar, o0 o0Var) {
        if (hVar.a()) {
            q.i.d(o0Var.getContext().f(n1.f1050s));
            return e0.v(o0Var.getContext()).G(cVar, o0Var);
        }
        return e0.v(o0Var.getContext()).G(new t0(cVar, 0), o0Var);
    }

    public static final void l(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                b(th, th2);
            }
        }
    }

    public static int m(int i9, int i10) {
        return k2.a.e(i9, (Color.alpha(i9) * i10) / 255);
    }

    public static final q n(q qVar) {
        recovered.v4.DiDalamnyaXLong.m(qVar, "<this>");
        q qVarO = O(qVar);
        int iB = qVarO.b();
        for (int i9 = 0; i9 < iB; i9++) {
            qVarO.e(i9, qVar.a(i9));
        }
        return qVarO;
    }

    public static v o(Context context) {
        ProviderInfo providerInfo;
        j.r rVar;
        ApplicationInfo applicationInfo;
        v1.s dVar = Build.VERSION.SDK_INT >= 28 ? new androidx.emoji2.text.d() : new androidx.emoji2.text.c();
        PackageManager packageManager = context.getPackageManager();
        recovered.s4.ComposeUnitParcelFirebase.n(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            rVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrQ = dVar.q(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrQ) {
                    arrayList.add(signature.toByteArray());
                }
                rVar = new j.r(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e9) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e9);
                rVar = null;
            }
        }
        if (rVar == null) {
            return null;
        }
        return new v(new u(context, rVar));
    }

    public static final w0 p(c1 c1Var, g1 g1Var, String str, androidx.compose.runtime.Composer mVar) {
        v0 v0Var;
        recovered.v4.DiDalamnyaXLong.m(c1Var, "<this>");
        recovered.v4.DiDalamnyaXLong.m(g1Var, "typeConverter");
        d0 d0Var = (d0) mVar;
        d0Var.U(-1714122528);
        d0Var.U(1157296644);
        boolean zE = d0Var.e(c1Var);
        Object objA = d0Var.A();
        if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
            objA = new w0(c1Var, g1Var, str);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        w0 w0Var = (w0) objA;
        e0.b(w0Var, new n0(c1Var, 2, w0Var), d0Var);
        if (c1Var.d() && (v0Var = (v0) w0Var.f7322c.getValue()) != null) {
            kotlin.jvm.functions.Function1 cVar = v0Var.f7318u;
            c1 c1Var2 = w0Var.f7323d;
            v0Var.f7316s.d(cVar.invoke(c1Var2.c().f7325a), v0Var.f7318u.invoke(c1Var2.c().f7326b), (z) v0Var.f7317t.invoke(c1Var2.c()));
        }
        d0Var.q(false);
        return w0Var;
    }

    public static final y0 q(c1 c1Var, Object obj, Object obj2, z zVar, g1 g1Var, String str, androidx.compose.runtime.Composer mVar) {
        recovered.v4.DiDalamnyaXLong.m(zVar, "animationSpec");
        recovered.v4.DiDalamnyaXLong.m(g1Var, "typeConverter");
        recovered.v4.DiDalamnyaXLong.m(str, "label");
        d0 d0Var = (d0) mVar;
        d0Var.U(-304821198);
        d0Var.U(1157296644);
        boolean zE = d0Var.e(c1Var);
        Object objA = d0Var.A();
        recovered.s5.CaseComposerEmptySentinel eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
        if (zE || objA == eVar) {
            objA = new y0(c1Var, obj, O((q) g1Var.f7187a.invoke(obj2)), g1Var, str);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        y0 y0Var = (y0) objA;
        if (c1Var.d()) {
            y0Var.d(obj, obj2, zVar);
        } else {
            y0Var.e(obj2, zVar);
        }
        d0Var.U(511388516);
        boolean zE2 = d0Var.e(c1Var) | d0Var.e(y0Var);
        Object objA2 = d0Var.A();
        if (zE2 || objA2 == eVar) {
            objA2 = new n0(c1Var, 3, y0Var);
            d0Var.e0(objA2);
        }
        d0Var.q(false);
        e0.b(y0Var, (kotlin.jvm.functions.Function1) objA2, d0Var);
        d0Var.q(false);
        return y0Var;
    }

    public static int r(int i9, int i10, String str, boolean z) {
        while (i9 < i10) {
            char cCharAt = str.charAt(i9);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && '9' >= cCharAt) || (('a' <= cCharAt && 'z' >= cCharAt) || (('A' <= cCharAt && 'Z' >= cCharAt) || cCharAt == ':'))) == (!z)) {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    public static void s(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i9 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (f6.j jVar : (Set) it2.next()) {
                        for (f6.l lVar : jVar.f4388a.f4372c) {
                            if (lVar.f4395c == 0) {
                                Set<f6.j> set = (Set) map.get(new f6.k(lVar.f4393a, lVar.f4394b == 2));
                                if (set != null) {
                                    for (f6.j jVar2 : set) {
                                        jVar.f4389b.add(jVar2);
                                        jVar2.f4390c.add(jVar);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<f6.j> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (f6.j jVar3 : hashSet) {
                    if (jVar3.f4390c.isEmpty()) {
                        hashSet2.add(jVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    f6.j jVar4 = (f6.j) hashSet2.iterator().next();
                    hashSet2.remove(jVar4);
                    i9++;
                    for (f6.j jVar5 : jVar4.f4389b) {
                        jVar5.f4390c.remove(jVar4);
                        if (jVar5.f4390c.isEmpty()) {
                            hashSet2.add(jVar5);
                        }
                    }
                }
                if (i9 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (f6.j jVar6 : hashSet) {
                    if (!jVar6.f4390c.isEmpty() && !jVar6.f4389b.isEmpty()) {
                        arrayList2.add(jVar6.f4388a);
                    }
                }
                throw new f6.m("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            f6.c cVar = (f6.c) it.next();
            f6.j jVar7 = new f6.j(cVar);
            for (t tVar : cVar.f4371b) {
                boolean z = !(cVar.f4374e == 0);
                f6.k kVar = new f6.k(tVar, z);
                if (!map.containsKey(kVar)) {
                    map.put(kVar, new HashSet());
                }
                Set set2 = (Set) map.get(kVar);
                if (!set2.isEmpty() && !z) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", tVar));
                }
                set2.add(jVar7);
            }
        }
    }

    public static boolean t(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = r2.y0.f7923a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = x0.f7918d;
        x0 x0Var = (x0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (x0Var == null) {
            x0Var = new x0();
            x0Var.f7919a = null;
            x0Var.f7920b = null;
            x0Var.f7921c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, x0Var);
        }
        WeakReference weakReference2 = x0Var.f7921c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        x0Var.f7921c = new WeakReference(keyEvent);
        if (x0Var.f7920b == null) {
            x0Var.f7920b = new SparseArray();
        }
        SparseArray sparseArray = x0Var.f7920b;
        if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !androidx.compose.runtime.saveable.SaverScope(view2) || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        recovered.a2.StringBuilderConstraintLayoutCompose.v(arrayList.get(size));
        throw null;
    }

    public static boolean u(r2.l lVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        if (lVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return lVaandroidx.compose.foundation.BorderStrokeuperDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            Activity activity = (Activity) callback;
            activity.onUserInteraction();
            Window window = activity.getWindow();
            if (window.hasFeature(8)) {
                ActionBar actionBar = activity.getActionBar();
                if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                    if (!f5240a) {
                        try {
                            f5241b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                        } catch (NoSuchMethodException unused) {
                        }
                        f5240a = true;
                    }
                    Method method = f5241b;
                    if (method != null) {
                        try {
                            Object objInvoke = methorecovered.d.AndroidxAppcompatAppAlertDialognvoke(actionBar, keyEvent);
                            if (objInvoke != null && ((Boolean) objInvoke).booleanValue()) {
                                return true;
                            }
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                }
            }
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (r2.y0.b(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
        }
        if (!(callback instanceof Dialog)) {
            return (view != null && r2.y0.b(view, keyEvent)) || lVaandroidx.compose.foundation.BorderStrokeuperDispatchKeyEvent(keyEvent);
        }
        Dialog dialog = (Dialog) callback;
        if (!f5242c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f5243d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            f5242c = true;
        }
        Field field = f5243d;
        if (field != null) {
            try {
                onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
            } catch (IllegalAccessException unused4) {
                onKeyListener = null;
            }
        } else {
            onKeyListener = null;
        }
        if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window2 = dialog.getWindow();
        if (window2.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window2.getDecorView();
        if (r2.y0.b(decorView2, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
    }

    public static final void v(q.k kVar, long j5, float f9, q.h hVar, q.m mVar, kotlin.jvm.functions.Function1 cVar) {
        long jC = f9 == 0.0f ? hVar.c() : (long) ((j5 - kVar.f7215c) / f9);
        kVar.f7219g = j5;
        kVar.f7217e.a(hVar.b(jC));
        q qVarG = hVar.g(jC);
        recovered.v4.DiDalamnyaXLong.m(qVarG, "<set-?>");
        kVar.f7218f = qVarG;
        if (hVar.f(jC)) {
            kVar.f7220h = kVar.f7219g;
            kVar.f7221i.a(Boolean.FALSE);
        }
        a0(kVar, mVar);
        cVar.invoke(kVar);
    }

    public static boolean w(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static final boolean x(int i9, int i10) {
        return i9 == i10;
    }

    public static c7.h y(c7.h hVar, c7.i iVar) {
        recovered.v4.DiDalamnyaXLong.m(iVar, "key");
        if (recovered.v4.DiDalamnyaXLong.c(hVar.getKey(), iVar)) {
            return hVar;
        }
        return null;
    }

    public static int z(Context context, int i9, int i10) {
        TypedValue typedValueF0 = recovered.v4.DiDalamnyaXLong.f0(context, i9);
        if (typedValueF0 == null) {
            return i10;
        }
        int i11 = typedValueF0.resourceId;
        return i11 != 0 ? androidx.core.content.ContextCompat.b(context, i11) : typedValueF0.data;
    }

    public abstract void P(int i9);

    public abstract void Q(Typeface typeface);

    public abstract void S(x1.g gVar, x1.g gVar2);

    public abstract void T(x1.g gVar, Thread thread);

    public void g(int i9) {
        new Handler(Looper.getMainLooper()).post(new j2.m(i9, 0, this));
    }

    public void h(Typeface typeface) {
        new Handler(Looper.getMainLooper()).post(new recovered.q1.RunnableMerged(this, 1, typeface));
    }

    public abstract boolean i(x1.h hVar, x1.d dVar, x1.d dVar2);

    public abstract boolean j(x1.h hVar, Object obj, Object obj2);

    public abstract boolean k(x1.h hVar, x1.g gVar, x1.g gVar2);
}
