// [reconstructed] Original obfuscated name: s4.h
// [reconstructed] Recovered name: recovered.s4.ComposeUnitParcelFirebase (confidence: Tinggi (bucket))
// [reconstructed] Evidence: pemakaian `h.K(9.5d)`/`h.L(11)` = sp/dp factory; isi file campuran SQLite/Parcel/XmlPullParser
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s4;

import a8.t;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import recovered.b1.PointerInputChange;
import com.google.android.gms.internal.measuremenkotlinx.coroutines.sync.MutexImpl0;
import com.google.android.gms.internal.measurement.n0;
import com.nezukosamp.game.R;
import g1.i0;
import g1.q1;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import k1.p;
import k1.y;
import k1.z;
import l1.r;
import n0.n;
import org.xmlpull.v1.XmlPullParser;
import s7.d0;
import w4.p4;
import w4.r4;
import z6.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class ComposeUnitParcelFirebase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ClassLoader f8488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Thread f8489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f8490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f8491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f8492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f8493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f8494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f8495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f8496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Boolean f8497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Boolean f8498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static androidx.compose.ui.graphics.vector.ImageVector f8499l;

    public static final void A(i0 i0Var, List list) {
        d0.h hVarL = i0Var.l();
        int i9 = hVarL.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarL.f3807s;
            int i10 = 0;
            do {
                i0 i0Var2 = (i0) objArr[i10];
                q1 q1VarJ = J(i0Var2);
                if (q1VarJ != null) {
                    list.add(q1VarJ);
                } else {
                    A(i0Var2, list);
                }
                i10++;
            } while (i10 < i9);
        }
    }

    public static void A0(Parcel parcel, int i9, int i10) {
        int iB0 = b0(parcel, i9);
        if (iB0 == i10) {
            return;
        }
        String hexString = Integer.toHexString(iB0);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i10);
        sb.append(" got ");
        sb.append(iB0);
        sb.append(" (0x");
        throw new n4.b(recovered.a2.StringBuilderConstraintLayoutCompose.q(sb, hexString, ")"), parcel);
    }

    public static t B(String str) {
        Matcher matcher = t.f478c.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }
        String strGroup = matcher.group(1);
        recovered.v4.DiDalamnyaXLong.l(strGroup, "typeSubtype.group(1)");
        Locale locale = Locale.US;
        recovered.v4.DiDalamnyaXLong.l(locale, "Locale.US");
        recovered.v4.DiDalamnyaXLong.l(strGroup.toLowerCase(locale), "(this as java.lang.String).toLowerCase(locale)");
        String strGroup2 = matcher.group(2);
        recovered.v4.DiDalamnyaXLong.l(strGroup2, "typeSubtype.group(2)");
        recovered.v4.DiDalamnyaXLong.l(strGroup2.toLowerCase(locale), "(this as java.lang.String).toLowerCase(locale)");
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = t.f479androidx.appcompat.app.AppCompatDialogatcher(str);
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                String strSubstring = standroidx.compose.foundation.BorderStrokeubstring(iEnd);
                recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                sb.append("\" for: \"");
                sb.append(str);
                sb.append('\"');
                throw new IllegalArgumentException(sb.toString().toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 != null) {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (r7.i.U0(strGroup4, "'", false) && strGroup4.endsWith("'") && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                    recovered.v4.DiDalamnyaXLong.l(strGroup4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new t(str, (String[]) array);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static Drawable C(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return v2.d.a(compoundButton);
        }
        if (!f8495h) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f8494g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e9) {
                Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e9);
            }
            f8495h = true;
        }
        Field field = f8494g;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e10) {
                Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e10);
                f8494g = null;
            }
        }
        return null;
    }

    public static final float D(Layout layout, int i9, Paint paint) {
        float fAbs;
        float width;
        recovered.v4.DiDalamnyaXLong.m(layout, "<this>");
        recovered.v4.DiDalamnyaXLong.m(paint, "paint");
        float lineLeft = layout.getLineLeft(i9);
        r rVar = l1.t.f6317a;
        if (!(layout.getEllipsisCount(i9) > 0) || layout.getParagraphDirection(i9) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = painkotlinx.coroutines.sync.MutexImpleasureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i9) + layout.getLineStart(i9)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i9);
        if (paragraphAlignment != null && n1.d.f6650a[paragraphAlignment.ordinal()] == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float E(Layout layout, int i9, Paint paint) {
        float width;
        float width2;
        recovered.v4.DiDalamnyaXLong.m(layout, "<this>");
        recovered.v4.DiDalamnyaXLong.m(paint, "paint");
        r rVar = l1.t.f6317a;
        if (layout.getEllipsisCount(i9) <= 0 || layout.getParagraphDirection(i9) != -1 || layout.getWidth() >= layout.getLineRight(i9)) {
            return 0.0f;
        }
        float fMeasureText = painkotlinx.coroutines.sync.MutexImpleasureText("…") + (layout.getLineRight(i9) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i9) + layout.getLineStart(i9)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i9);
        if (paragraphAlignment != null && n1.d.f6650a[paragraphAlignment.ordinal()] == 1) {
            width = layout.getWidth() - layout.getLineRight(i9);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i9);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static int F(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return l2.c.a(drawable);
        }
        if (!f8493f) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                f8492e = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e9) {
                Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e9);
            }
            f8493f = true;
        }
        Method method = f8492e;
        if (method != null) {
            try {
                return ((Integer) methorecovered.d.AndroidxAppcompatAppAlertDialognvoke(drawable, new Object[0])).intValue();
            } catch (Exception e10) {
                Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e10);
                f8492e = null;
            }
        }
        return 0;
    }

    public static d0.b G(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i9) {
        d0.b bVarA;
        if (M(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i9, typedValue);
            int i10 = typedValue.type;
            if (i10 >= 28 && i10 <= 31) {
                return new d0.b(null, null, typedValue.data);
            }
            try {
                bVarA = d0.b.a(typedArray.getResources(), typedArray.getResourceId(i9, 0), theme);
            } catch (Exception e9) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e9);
                bVarA = null;
            }
            if (bVarA != null) {
                return bVarA;
            }
        }
        return new d0.b(null, null, 0);
    }

    public static String H(TypedArray typedArray, XmlResourceParser xmlResourceParser, String str, int i9) {
        if (M(xmlResourceParser, str)) {
            return typedArray.getString(i9);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [n0.n] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final q1 I(i0 i0Var) {
        recovered.v4.DiDalamnyaXLong.m(i0Var, "<this>");
        n nVar = i0Var.P.f4611e;
        int i9 = nVar.f6641u & 8;
        ?? r8 = nVar;
        if (i9 != 0) {
            while (r8 != 0) {
                if ((r8.f6640t & 8) == 0 || !(r8 instanceof q1) || !((q1) r8).h().f5173t) {
                    if ((r8.f6641u & 8) == 0) {
                        break;
                    }
                    r8 = r8.f6643w;
                }
            }
            r8 = 0;
        } else {
            r8 = 0;
        }
        return (q1) r8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [n0.n] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final q1 J(i0 i0Var) {
        recovered.v4.DiDalamnyaXLong.m(i0Var, "<this>");
        n nVar = i0Var.P.f4611e;
        int i9 = nVar.f6641u & 8;
        ?? r8 = nVar;
        if (i9 != 0) {
            while (r8 != 0) {
                if ((r8.f6640t & 8) == 0 || !(r8 instanceof q1)) {
                    if ((r8.f6641u & 8) == 0) {
                        break;
                    }
                    r8 = r8.f6643w;
                }
            }
            r8 = 0;
        } else {
            r8 = 0;
        }
        return (q1) r8;
    }

    public static final long K(double d9) {
        return U((float) d9, 4294967296L);
    }

    public static final long L(int i9) {
        return U(i9, 4294967296L);
    }

    public static boolean M(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static final boolean N(i1.k kVar) {
        return (recovered.a6.OkHttpHeadersComposeText.w(kVar.g(), i1.n.f5200f) == null && recovered.a6.OkHttpHeadersComposeText.w(kVar.g(), i1.n.f5199e) == null) ? false : true;
    }

    public static int O(int i9) {
        if (i9 == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 1;
        }
        if (i9 == 4) {
            return 2;
        }
        if (i9 == 8) {
            return 3;
        }
        if (i9 == 16) {
            return 4;
        }
        if (i9 == 32) {
            return 5;
        }
        if (i9 == 64) {
            return 6;
        }
        if (i9 == 128) {
            return 7;
        }
        if (i9 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(recovered.a2.StringBuilderConstraintLayoutCompose.k("type needs to be >= FIRST and <= LAST, type=", i9));
    }

    public static boolean P(Context context, int i9) {
        if (q0(i9, context, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                k4.g gVarA = k4.g.a(context);
                gVarA.getClass();
                if (packageInfo == null) {
                    return false;
                }
                if (!k4.g.d(packageInfo, false)) {
                    if (!k4.g.d(packageInfo, true)) {
                        return false;
                    }
                    if (!k4.f.a(gVarA.f6088a)) {
                        Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                        return false;
                    }
                }
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    public static final boolean Q(q qVar, long j5) {
        recovered.v4.DiDalamnyaXLong.m(qVar, "$this$isOutOfBounds");
        long j9 = qVar.f2216c;
        float fC = r0.c.c(j9);
        float fD = r0.c.d(j9);
        return fC < 0.0f || fC > ((float) ((int) (j5 >> 32))) || fD < 0.0f || fD > ((float) ((int) (j5 & 4294967295L)));
    }

    public static final boolean R(q qVar, long j5, long j9) {
        recovered.v4.DiDalamnyaXLong.m(qVar, "$this$isOutOfBounds");
        if (!recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.x(qVar.f2221h, 1)) {
            return Q(qVar, j5);
        }
        long j10 = qVar.f2216c;
        float fC = r0.c.c(j10);
        float fD = r0.c.d(j10);
        return fC < (-r0.f.d(j9)) || fC > r0.f.d(j9) + ((float) ((int) (j5 >> 32))) || fD < (-r0.f.b(j9)) || fD > r0.f.b(j9) + ((float) ((int) (j5 & 4294967295L)));
    }

    public static final boolean S(long j5) {
        w1.k[] kVarArr = w1.j.f9616b;
        return (j5 & 1095216660480L) == 0;
    }

    public static TypedArray T(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static final long U(float f9, long j5) {
        long jFloatToIntBits = j5 | (((long) Float.floatToIntBits(f9)) & 4294967295L);
        w1.k[] kVarArr = w1.j.f9616b;
        return jFloatToIntBits;
    }

    public static final boolean V(String str) {
        recovered.v4.DiDalamnyaXLong.m(str, "method");
        return (recovered.v4.DiDalamnyaXLong.c(str, "GET") || recovered.v4.DiDalamnyaXLong.c(str, "HEAD")) ? false : true;
    }

    public static final long W(q qVar, boolean z) {
        long jE = r0.c.e(qVar.f2216c, qVar.f2219f);
        if (z || !qVar.b()) {
            return jE;
        }
        int i9 = r0.c.f7786e;
        return r0.c.f7783b;
    }

    public static boolean X(Parcel parcel, int i9) {
        A0(parcel, i9, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder Y(Parcel parcel, int i9) {
        int iB0 = b0(parcel, i9);
        int iDataPosition = parcel.dataPosition();
        if (iB0 == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iB0);
        return strongBinder;
    }

    public static int Z(Parcel parcel, int i9) {
        A0(parcel, i9, 4);
        return parcel.readInt();
    }

    public static final w1.c a(Context context) {
        recovered.v4.DiDalamnyaXLong.m(context, "context");
        return new w1.c(context.getResources().getDisplayMetrics().density, context.getResources().getConfiguration().fontScale);
    }

    public static long a0(Parcel parcel, int i9) {
        A0(parcel, i9, 8);
        return parcel.readLong();
    }

    public static final long b(float f9, float f10) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f10)) & 4294967295L) | (Float.floatToIntBits(f9) << 32);
        int i9 = w1.e.f9604c;
        return jFloatToIntBits;
    }

    public static int b0(Parcel parcel, int i9) {
        return (i9 & (-65536)) != -65536 ? (char) (i9 >> 16) : parcel.readInt();
    }

    public static final long c(float f9, float f10) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f10)) & 4294967295L) | (Float.floatToIntBits(f9) << 32);
        int i9 = w1.f.f9608c;
        return jFloatToIntBits;
    }

    public static final float c0(long j5, float f9, androidx.compose.ui.unit.Density bVar) {
        long jB = w1.j.b(j5);
        if (w1.k.a(jB, 4294967296L)) {
            return bVaandroidx.compose.foundation.BorderStroke(j5);
        }
        if (w1.k.a(jB, 8589934592L)) {
            return w1.j.c(j5) * f9;
        }
        return Float.NaN;
    }

    public static final long d(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i9 + ", end: " + i10 + ']').toString());
        }
        if (i10 >= 0) {
            long j5 = (((long) i10) & 4294967295L) | (((long) i9) << 32);
            int i11 = y.f5890c;
            return j5;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i9 + ", end: " + i10 + ']').toString());
    }

    public static final void d0(View view, t3.e eVar) {
        recovered.v4.DiDalamnyaXLong.m(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, eVar);
    }

    public static final boolean e(z zVar) {
        p pVar = zVar.f5895c;
        boolean z = false;
        k1.f fVar = (pVar == null || pVar.f5818a == null) ? null : new k1.f(0);
        if (fVar != null && fVar.f5777a == 1) {
            z = true;
        }
        return !z;
    }

    public static final void e0(s2.k kVar, i1.k kVar2) {
        recovered.a2.StringBuilderConstraintLayoutCompose.v(recovered.a6.OkHttpHeadersComposeText.w(kVar2.g(), i1.n.f5200f));
        ArrayList arrayList = new ArrayList();
        if (recovered.a6.OkHttpHeadersComposeText.w(kVar2.g(), i1.n.f5199e) != null) {
            List listF = kVar2.f(false, true);
            int size = listF.size();
            for (int i9 = 0; i9 < size; i9++) {
                i1.k kVar3 = (i1.k) listF.get(i9);
                if (kVar3.g().b(i1.n.f5215u)) {
                    arrayList.add(kVar3);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            boolean zI = i(arrayList);
            kVar.f8467a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zI ? 1 : arrayList.size(), zI ? arrayList.size() : 1, false, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:185:0x0284  */
    /* JADX WARN: Code duplicated, block: B:202:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:204:0x02db  */
    /* JADX WARN: Code duplicated, block: B:206:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:208:0x0302  */
    /* JADX WARN: Code duplicated, block: B:301:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:316:0x0504  */
    /* JADX WARN: Code duplicated, block: B:318:0x050b  */
    /* JADX WARN: Code duplicated, block: B:321:0x0514  */
    /* JADX WARN: Code duplicated, block: B:324:0x051c  */
    /* JADX WARN: Code duplicated, block: B:327:0x052d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:412:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:413:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:416:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:417:0x06be  */
    /* JADX WARN: Code duplicated, block: B:420:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:421:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:423:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:425:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:428:0x06db  */
    /* JADX WARN: Code duplicated, block: B:430:0x06df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:440:0x06fc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:72:0x010a  */
    public static void f(a2.f fVar, y1.d dVar, ArrayList arrayList, int i9) {
        int i10;
        a2.c[] cVarArr;
        int i11;
        int i12;
        boolean z;
        boolean z8;
        boolean z9;
        a2.d[] dVarArr;
        int i13;
        a2.c[] cVarArr2;
        a2.e eVar;
        int i14;
        int i15;
        int i16;
        int i17;
        a2.e eVar2;
        y1.g gVar;
        y1.g gVar2;
        a2.d dVar2;
        a2.d dVar3;
        int i18;
        int iE;
        a2.d dVar4;
        y1.g gVar3;
        a2.e eVar3;
        a2.d[] dVarArr2;
        a2.e eVar4;
        int i19;
        a2.d dVar5;
        a2.d dVar6;
        y1.g gVar4;
        a2.d dVar7;
        y1.g gVar5;
        int size;
        y1.b bVar;
        a2.d dVar8;
        a2.e eVar5;
        int i20;
        a2.e eVar6;
        a2.f fVar2 = fVar;
        int i21 = 2;
        if (i9 == 0) {
            i10 = fVar2.f215y0;
            cVarArr = fVar2.B0;
            i11 = 0;
        } else {
            i10 = fVar2.f216z0;
            cVarArr = fVar2.A0;
            i11 = 2;
        }
        int i22 = 0;
        while (i22 < i10) {
            a2.c cVar = cVarArr[i22];
            boolean z10 = cVar.f157q;
            a2.e eVar7 = cVar.f141a;
            int i23 = 3;
            int i24 = 1;
            int i25 = 8;
            if (z10) {
                i12 = i22;
            } else {
                int i26 = cVar.f152l;
                int i27 = i26 * 2;
                a2.e eVar8 = eVar7;
                a2.e eVar9 = eVar8;
                boolean z11 = false;
                while (!z11) {
                    cVar.f149i += i24;
                    eVar8.f190l0[i26] = null;
                    eVar8.f188k0[i26] = null;
                    int i28 = eVar8.f178f0;
                    a2.d[] dVarArr3 = eVar8.P;
                    if (i28 != i25) {
                        eVar8.k(i26);
                        dVarArr3[i27].e();
                        int i29 = i27 + 1;
                        dVarArr3[i29].e();
                        dVarArr3[i27].e();
                        dVarArr3[i29].e();
                        if (cVar.f142b == null) {
                            cVar.f142b = eVar8;
                        }
                        cVar.f144d = eVar8;
                        int i30 = eVar8.f196o0[i26];
                        if (i30 == i23) {
                            int i31 = eVar8.f200s[i26];
                            if (i31 == 0 || i31 == i23 || i31 == i21) {
                                cVar.f150j++;
                                float f9 = eVar8.f186j0[i26];
                                if (f9 > 0.0f) {
                                    cVar.f151k += f9;
                                }
                                if (eVar8.f178f0 != 8 && i30 == 3 && (i31 == 0 || i31 == 3)) {
                                    if (f9 < 0.0f) {
                                        cVar.f154n = true;
                                    } else {
                                        cVar.f155o = true;
                                    }
                                    if (cVar.f148h == null) {
                                        cVar.f148h = new ArrayList();
                                    }
                                    cVar.f148h.add(eVar8);
                                }
                                if (cVar.f146f == null) {
                                    cVar.f146f = eVar8;
                                }
                                a2.e eVar10 = cVar.f147g;
                                if (eVar10 != null) {
                                    eVar10.f188k0[i26] = eVar8;
                                }
                                cVar.f147g = eVar8;
                            }
                            if (i26 == 0) {
                                if (eVar8.f198q == 0 && eVar8.f201t == 0) {
                                    int i32 = eVar8.f202u;
                                }
                            } else if (eVar8.f199r == 0 && eVar8.f204w == 0) {
                                int i33 = eVar8.f205x;
                            }
                        } else {
                            i22 = i22;
                        }
                    } else {
                        i22 = i22;
                    }
                    a2.e eVar11 = eVar9;
                    if (eVar11 != eVar8) {
                        eVar11.f190l0[i26] = eVar8;
                    }
                    a2.d dVar9 = dVarArr3[i27 + 1].f163f;
                    if (dVar9 != null) {
                        eVar6 = dVar9.f161d;
                        a2.d dVar10 = eVar6.P[i27].f163f;
                        if (dVar10 == null || dVar10.f161d != eVar8) {
                            eVar6 = null;
                        }
                    } else {
                        eVar6 = null;
                    }
                    if (eVar6 == null) {
                        eVar6 = eVar8;
                        z11 = true;
                    }
                    eVar9 = eVar8;
                    i22 = i22;
                    i24 = 1;
                    i25 = 8;
                    i21 = 2;
                    eVar8 = eVar6;
                    i23 = 3;
                }
                i12 = i22;
                a2.e eVar12 = cVar.f142b;
                if (eVar12 != null) {
                    eVar12.P[i27].e();
                }
                a2.e eVar13 = cVar.f144d;
                if (eVar13 != null) {
                    eVar13.P[i27 + 1].e();
                }
                cVar.f143c = eVar8;
                if (i26 == 0 && cVar.f153m) {
                    cVar.f145e = eVar8;
                } else {
                    cVar.f145e = eVar7;
                }
                cVar.f156p = cVar.f155o && cVar.f154n;
            }
            cVar.f157q = true;
            if (arrayList == 0 || arrayList.contains(eVar7)) {
                a2.e eVar14 = cVar.f143c;
                a2.e eVar15 = cVar.f142b;
                a2.e eVar16 = cVar.f144d;
                a2.e eVar17 = cVar.f145e;
                float f10 = cVar.f151k;
                boolean z12 = fVar2.f196o0[i9] == 2;
                if (i9 == 0) {
                    int i34 = eVar17.f182h0;
                    boolean z13 = i34 == 0;
                    z9 = i34 == 1;
                    z = i34 == 2;
                    z8 = z13;
                } else {
                    int i35 = eVar17.f184i0;
                    boolean z14 = i35 == 0;
                    boolean z15 = i35 == 1;
                    z = i35 == 2;
                    z8 = z14;
                    z9 = z15;
                }
                boolean z16 = false;
                while (true) {
                    dVarArr = fVar2.P;
                    if (z16) {
                        break;
                    }
                    a2.d dVar11 = eVar7.P[i11];
                    int i36 = z ? 1 : 4;
                    int iE2 = dVar11.e();
                    boolean z17 = z16;
                    int[] iArr = eVar7.f196o0;
                    int i37 = i10;
                    a2.c[] cVarArr3 = cVarArr;
                    boolean z18 = iArr[i9] == 3 && eVar7.f200s[i9] == 0;
                    a2.d dVar12 = dVar11.f163f;
                    if (dVar12 != null && eVar7 != eVar7) {
                        iE2 = dVar12.e() + iE2;
                    }
                    int i38 = iE2;
                    if (z && eVar7 != eVar7 && eVar7 != eVar15) {
                        i36 = 8;
                    }
                    a2.d dVar13 = dVar11.f163f;
                    if (dVar13 != null) {
                        if (eVar7 == eVar15) {
                            dVar.f(dVar11.f166i, dVar13.f166i, i38, 6);
                        } else {
                            dVar.f(dVar11.f166i, dVar13.f166i, i38, 8);
                        }
                        if (z18 && !z) {
                            i36 = 5;
                        }
                        dVar.e(dVar11.f166i, dVar11.f163f.f166i, i38, (eVar7 == eVar15 && z && eVar7.R[i9]) ? 5 : i36);
                    } else {
                        cVar = cVar;
                        eVar7 = eVar7;
                    }
                    a2.d[] dVarArr4 = eVar7.P;
                    if (z12) {
                        if (eVar7.f178f0 == 8 || iArr[i9] != 3) {
                            i20 = 0;
                        } else {
                            i20 = 0;
                            dVar.f(dVarArr4[i11 + 1].f166i, dVarArr4[i11].f166i, 0, 5);
                        }
                        dVar.f(dVarArr4[i11].f166i, dVarArr[i11].f166i, i20, 8);
                    }
                    a2.d dVar14 = dVarArr4[i11 + 1].f163f;
                    if (dVar14 != null) {
                        eVar5 = dVar14.f161d;
                        a2.d dVar15 = eVar5.P[i11].f163f;
                        if (dVar15 == null || dVar15.f161d != eVar7) {
                            eVar5 = null;
                        }
                    } else {
                        eVar5 = null;
                    }
                    if (eVar5 != null) {
                        eVar7 = eVar5;
                        z16 = z17;
                    } else {
                        z16 = true;
                    }
                    eVar17 = eVar17;
                    i10 = i37;
                    cVarArr = cVarArr3;
                    eVar7 = eVar7;
                    cVar = cVar;
                }
                a2.c cVar2 = cVar;
                a2.e eVar18 = eVar17;
                a2.e eVar19 = eVar7;
                i13 = i10;
                cVarArr2 = cVarArr;
                if (eVar16 != null) {
                    int i39 = i11 + 1;
                    if (eVar14.P[i39].f163f != null) {
                        a2.d dVar16 = eVar16.P[i39];
                        if (eVar16.f196o0[i9] == 3 && eVar16.f200s[i9] == 0 && !z) {
                            a2.d dVar17 = dVar16.f163f;
                            if (dVar17.f161d == fVar2) {
                                dVar.e(dVar16.f166i, dVar17.f166i, -dVar16.e(), 5);
                            } else if (z) {
                                dVar8 = dVar16.f163f;
                                if (dVar8.f161d == fVar2) {
                                    dVar.e(dVar16.f166i, dVar8.f166i, -dVar16.e(), 4);
                                }
                            }
                        } else if (z) {
                            dVar8 = dVar16.f163f;
                            if (dVar8.f161d == fVar2) {
                                dVar.e(dVar16.f166i, dVar8.f166i, -dVar16.e(), 4);
                            }
                        }
                        dVar.g(dVar16.f166i, eVar14.P[i39].f163f.f166i, -dVar16.e(), 6);
                    }
                }
                if (z12) {
                    int i40 = i11 + 1;
                    y1.g gVar6 = dVarArr[i40].f166i;
                    a2.d dVar18 = eVar14.P[i40];
                    dVar.f(gVar6, dVar18.f166i, dVar18.e(), 8);
                }
                a2.c cVar3 = cVar2;
                ArrayList arrayList2 = cVar3.f148h;
                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                    float f11 = (!cVar3.f154n || cVar3.f156p) ? f10 : cVar3.f150j;
                    a2.e eVar20 = null;
                    float f12 = 0.0f;
                    int i41 = 0;
                    while (i41 < size) {
                        a2.e eVar21 = (a2.e) arrayList2.get(i41);
                        float f13 = eVar21.f186j0[i9];
                        a2.d[] dVarArr5 = eVar21.P;
                        if (f13 < 0.0f) {
                            if (cVar3.f156p) {
                                dVar.e(dVarArr5[i11 + 1].f166i, dVarArr5[i11].f166i, 0, 4);
                            } else {
                                f13 = 1.0f;
                            }
                            cVar3 = cVar3;
                            arrayList2 = arrayList2;
                            size = size;
                            i41++;
                            cVar3 = cVar3;
                            size = size;
                            arrayList2 = arrayList2;
                        }
                        if (f13 == 0.0f) {
                            dVar.e(dVarArr5[i11 + 1].f166i, dVarArr5[i11].f166i, 0, 8);
                            cVar3 = cVar3;
                            arrayList2 = arrayList2;
                            size = size;
                        } else {
                            if (eVar20 != null) {
                                a2.d[] dVarArr6 = eVar20.P;
                                y1.g gVar7 = dVarArr6[i11].f166i;
                                int i42 = i11 + 1;
                                y1.g gVar8 = dVarArr6[i42].f166i;
                                y1.g gVar9 = dVarArr5[i11].f166i;
                                y1.g gVar10 = dVarArr5[i42].f166i;
                                y1.c cVarL = dVar.l();
                                cVarL.f10707b = 0.0f;
                                float f14 = -1.0f;
                                if (f11 == 0.0f || f12 == f13) {
                                    cVarL.f10709d.g(gVar7, 1.0f);
                                    cVarL.f10709d.g(gVar8, -1.0f);
                                    cVarL.f10709d.g(gVar10, 1.0f);
                                    bVar = cVarL.f10709d;
                                } else {
                                    if (f12 == 0.0f) {
                                        cVarL.f10709d.g(gVar7, 1.0f);
                                        cVarL.f10709d.g(gVar8, -1.0f);
                                    } else if (f13 == 0.0f) {
                                        cVarL.f10709d.g(gVar9, 1.0f);
                                        cVarL.f10709d.g(gVar10, -1.0f);
                                    } else {
                                        float f15 = (f12 / f11) / (f13 / f11);
                                        cVarL.f10709d.g(gVar7, 1.0f);
                                        cVarL.f10709d.g(gVar8, -1.0f);
                                        cVarL.f10709d.g(gVar10, f15);
                                        bVar = cVarL.f10709d;
                                        f14 = -f15;
                                    }
                                    dVar.c(cVarL);
                                }
                                bVar.g(gVar9, f14);
                                dVar.c(cVarL);
                            }
                            f12 = f13;
                            eVar20 = eVar21;
                        }
                        i41++;
                        cVar3 = cVar3;
                        size = size;
                        arrayList2 = arrayList2;
                    }
                }
                a2.c cVar4 = cVar3;
                if (eVar15 == null || !(eVar15 == eVar16 || z)) {
                    eVar = eVar16;
                    i14 = i12;
                    if (!z8 || eVar15 == null) {
                        int i43 = 8;
                        if (z9 && eVar15 != null) {
                            int i44 = cVar4.f150j;
                            boolean z19 = i44 > 0 && cVar4.f149i == i44;
                            a2.e eVar22 = eVar15;
                            a2.e eVar23 = eVar22;
                            while (eVar23 != null) {
                                a2.e eVar24 = eVar23.f190l0[i9];
                                while (eVar24 != null && eVar24.f178f0 == i43) {
                                    eVar24 = eVar24.f190l0[i9];
                                }
                                if (eVar23 == eVar15 || eVar23 == eVar || eVar24 == null) {
                                    eVar22 = eVar22;
                                    i14 = i14;
                                    i17 = 8;
                                } else {
                                    a2.e eVar25 = eVar24 == eVar ? null : eVar24;
                                    a2.d[] dVarArr7 = eVar23.P;
                                    a2.d dVar19 = dVarArr7[i11];
                                    y1.g gVar11 = dVar19.f166i;
                                    int i45 = i11 + 1;
                                    y1.g gVar12 = eVar22.P[i45].f166i;
                                    int iE3 = dVar19.e();
                                    int iE4 = dVarArr7[i45].e();
                                    if (eVar25 != null) {
                                        dVar2 = eVar25.P[i11];
                                        gVar = dVar2.f166i;
                                        eVar2 = eVar25;
                                        a2.d dVar20 = dVar2.f163f;
                                        gVar2 = dVar20 != null ? dVar20.f166i : null;
                                    } else {
                                        eVar2 = eVar25;
                                        a2.d dVar21 = eVar.P[i11];
                                        gVar = dVar21 != null ? dVar21.f166i : null;
                                        gVar2 = dVarArr7[i45].f166i;
                                        dVar2 = dVar21;
                                    }
                                    int iE5 = dVar2 != null ? dVar2.e() + iE4 : iE4;
                                    int iE6 = eVar22.P[i45].e() + iE3;
                                    int i46 = z19 ? 8 : 4;
                                    if (gVar11 == null || gVar12 == null || gVar == null || gVar2 == null) {
                                        i17 = 8;
                                    } else {
                                        i17 = 8;
                                        dVar.b(gVar11, gVar12, iE6, 0.5f, gVar, gVar2, iE5, i46);
                                    }
                                    eVar24 = eVar2;
                                }
                                eVar22 = eVar23.f178f0 != i17 ? eVar23 : eVar22;
                                eVar23 = eVar24;
                                i14 = i14;
                                i43 = 8;
                            }
                            i15 = i14;
                            a2.d dVar22 = eVar15.P[i11];
                            a2.d dVar23 = eVar19.P[i11].f163f;
                            int i47 = i11 + 1;
                            a2.d dVar24 = eVar.P[i47];
                            a2.d dVar25 = eVar14.P[i47].f163f;
                            if (dVar23 == null) {
                                i16 = 5;
                            } else {
                                if (eVar15 != eVar) {
                                    dVar.e(dVar22.f166i, dVar23.f166i, dVar22.e(), 5);
                                } else if (dVar25 != null) {
                                    i16 = 5;
                                    dVar.b(dVar22.f166i, dVar23.f166i, dVar22.e(), 0.5f, dVar24.f166i, dVar25.f166i, dVar24.e(), 5);
                                }
                                i16 = 5;
                            }
                            if (dVar25 != null && eVar15 != eVar) {
                                dVar.e(dVar24.f166i, dVar25.f166i, -dVar24.e(), i16);
                            }
                        }
                        if ((z8 || z9) && eVar15 != null && eVar15 != eVar) {
                            dVarArr2 = eVar15.P;
                            a2.d dVar26 = dVarArr2[i11];
                            if (eVar == null) {
                                eVar4 = eVar15;
                            } else {
                                eVar4 = eVar;
                            }
                            i19 = i11 + 1;
                            a2.d[] dVarArr8 = eVar4.P;
                            dVar5 = dVarArr8[i19];
                            dVar6 = dVar26.f163f;
                            if (dVar6 != null) {
                                gVar4 = dVar6.f166i;
                            } else {
                                gVar4 = null;
                            }
                            dVar7 = dVar5.f163f;
                            if (dVar7 != null) {
                                gVar5 = dVar7.f166i;
                            } else {
                                gVar5 = null;
                            }
                            if (eVar14 != eVar4) {
                                a2.d dVar27 = eVar14.P[i19].f163f;
                                gVar5 = dVar27 != null ? dVar27.f166i : null;
                            }
                            if (eVar15 == eVar4) {
                                dVar5 = dVarArr2[i19];
                            }
                            if (gVar4 == null && gVar5 != null) {
                                dVar.b(dVar26.f166i, gVar4, dVar26.e(), 0.5f, gVar5, dVar5.f166i, dVarArr8[i19].e(), 5);
                            }
                        }
                    } else {
                        int i48 = cVar4.f150j;
                        boolean z20 = i48 > 0 && cVar4.f149i == i48;
                        a2.e eVar26 = eVar15;
                        a2.e eVar27 = eVar26;
                        while (eVar27 != null) {
                            a2.e eVar28 = eVar27.f190l0[i9];
                            while (eVar28 != null && eVar28.f178f0 == 8) {
                                eVar28 = eVar28.f190l0[i9];
                            }
                            if (eVar28 != null || eVar27 == eVar) {
                                a2.d[] dVarArr9 = eVar27.P;
                                a2.d dVar28 = dVarArr9[i11];
                                y1.g gVar13 = dVar28.f166i;
                                a2.d dVar29 = dVar28.f163f;
                                y1.g gVar14 = dVar29 != null ? dVar29.f166i : null;
                                if (eVar26 != eVar27) {
                                    dVar3 = eVar26.P[i11 + 1];
                                } else {
                                    if (eVar27 == eVar15) {
                                        dVar3 = eVar19.P[i11].f163f;
                                        if (dVar3 == null) {
                                            gVar14 = null;
                                        }
                                    }
                                    int iE7 = dVar28.e();
                                    i18 = i11 + 1;
                                    iE = dVarArr9[i18].e();
                                    if (eVar28 != null) {
                                        dVar4 = eVar28.P[i11];
                                    } else {
                                        dVar4 = eVar14.P[i18].f163f;
                                        if (dVar4 != null) {
                                            gVar3 = null;
                                        }
                                        y1.g gVar15 = dVarArr9[i18].f166i;
                                        if (dVar4 != null) {
                                            iE = dVar4.e() + iE;
                                        }
                                        int iE8 = eVar26.P[i18].e() + iE7;
                                        if (gVar13 != null || gVar14 == null || gVar3 == null || gVar15 == null) {
                                            eVar3 = eVar28;
                                        } else {
                                            if (eVar27 == eVar15) {
                                                iE8 = eVar15.P[i11].e();
                                            }
                                            if (eVar27 == eVar) {
                                                iE = eVar.P[i18].e();
                                            }
                                            int i49 = iE;
                                            eVar3 = eVar28;
                                            dVar.b(gVar13, gVar14, iE8, 0.5f, gVar3, gVar15, i49, z20 ? 8 : 5);
                                        }
                                    }
                                    gVar3 = dVar4.f166i;
                                    y1.g gVar16 = dVarArr9[i18].f166i;
                                    if (dVar4 != null) {
                                        iE = dVar4.e() + iE;
                                    }
                                    int iE9 = eVar26.P[i18].e() + iE7;
                                    if (gVar13 != null) {
                                        eVar3 = eVar28;
                                    } else {
                                        eVar3 = eVar28;
                                    }
                                }
                                gVar14 = dVar3.f166i;
                                int iE10 = dVar28.e();
                                i18 = i11 + 1;
                                iE = dVarArr9[i18].e();
                                if (eVar28 != null) {
                                    dVar4 = eVar28.P[i11];
                                } else {
                                    dVar4 = eVar14.P[i18].f163f;
                                    if (dVar4 != null) {
                                        gVar3 = null;
                                    }
                                    y1.g gVar17 = dVarArr9[i18].f166i;
                                    if (dVar4 != null) {
                                        iE = dVar4.e() + iE;
                                    }
                                    int iE11 = eVar26.P[i18].e() + iE10;
                                    if (gVar13 != null) {
                                        eVar3 = eVar28;
                                    } else {
                                        eVar3 = eVar28;
                                    }
                                }
                                gVar3 = dVar4.f166i;
                                y1.g gVar18 = dVarArr9[i18].f166i;
                                if (dVar4 != null) {
                                    iE = dVar4.e() + iE;
                                }
                                int iE12 = eVar26.P[i18].e() + iE10;
                                if (gVar13 != null) {
                                    eVar3 = eVar28;
                                } else {
                                    eVar3 = eVar28;
                                }
                            } else {
                                eVar3 = eVar28;
                            }
                            eVar26 = eVar27.f178f0 != 8 ? eVar27 : eVar26;
                            eVar27 = eVar3;
                        }
                    }
                } else {
                    a2.d dVar30 = eVar19.P[i11];
                    int i50 = i11 + 1;
                    a2.d dVar31 = eVar14.P[i50];
                    a2.d dVar32 = dVar30.f163f;
                    y1.g gVar19 = dVar32 != null ? dVar32.f166i : null;
                    a2.d dVar33 = dVar31.f163f;
                    y1.g gVar20 = dVar33 != null ? dVar33.f166i : null;
                    a2.d dVar34 = eVar15.P[i11];
                    if (eVar16 != null) {
                        dVar31 = eVar16.P[i50];
                    }
                    if (gVar19 == null || gVar20 == null) {
                        eVar = eVar16;
                        i14 = i12;
                    } else {
                        eVar = eVar16;
                        i14 = i12;
                        dVar.b(dVar34.f166i, gVar19, dVar34.e(), i9 == 0 ? eVar18.f172c0 : eVar18.f174d0, gVar20, dVar31.f166i, dVar31.e(), 7);
                    }
                }
                i15 = i14;
                if (z8) {
                    dVarArr2 = eVar15.P;
                    a2.d dVar210 = dVarArr2[i11];
                    if (eVar == null) {
                        eVar4 = eVar15;
                    } else {
                        eVar4 = eVar;
                    }
                    i19 = i11 + 1;
                    a2.d[] dVarArr10 = eVar4.P;
                    dVar5 = dVarArr10[i19];
                    dVar6 = dVar210.f163f;
                    if (dVar6 != null) {
                        gVar4 = dVar6.f166i;
                    } else {
                        gVar4 = null;
                    }
                    dVar7 = dVar5.f163f;
                    if (dVar7 != null) {
                        gVar5 = dVar7.f166i;
                    } else {
                        gVar5 = null;
                    }
                    if (eVar14 != eVar4) {
                        a2.d dVar211 = eVar14.P[i19].f163f;
                        gVar5 = dVar211 != null ? dVar211.f166i : null;
                    }
                    if (eVar15 == eVar4) {
                        dVar5 = dVarArr2[i19];
                    }
                    if (gVar4 == null) {
                    }
                } else {
                    dVarArr2 = eVar15.P;
                    a2.d dVar212 = dVarArr2[i11];
                    if (eVar == null) {
                        eVar4 = eVar15;
                    } else {
                        eVar4 = eVar;
                    }
                    i19 = i11 + 1;
                    a2.d[] dVarArr11 = eVar4.P;
                    dVar5 = dVarArr11[i19];
                    dVar6 = dVar212.f163f;
                    if (dVar6 != null) {
                        gVar4 = dVar6.f166i;
                    } else {
                        gVar4 = null;
                    }
                    dVar7 = dVar5.f163f;
                    if (dVar7 != null) {
                        gVar5 = dVar7.f166i;
                    } else {
                        gVar5 = null;
                    }
                    if (eVar14 != eVar4) {
                        a2.d dVar213 = eVar14.P[i19].f163f;
                        gVar5 = dVar213 != null ? dVar213.f166i : null;
                    }
                    if (eVar15 == eVar4) {
                        dVar5 = dVarArr2[i19];
                    }
                    if (gVar4 == null) {
                    }
                }
            } else {
                i13 = i10;
                cVarArr2 = cVarArr;
                i15 = i12;
            }
            i22 = i15 + 1;
            i21 = 2;
            fVar2 = fVar;
            i10 = i13;
            cVarArr = cVarArr2;
        }
    }

    public static final void f0(s2.k kVar, i1.k kVar2) {
        recovered.a2.StringBuilderConstraintLayoutCompose.v(recovered.a6.OkHttpHeadersComposeText.w(kVar2.g(), i1.n.f5201g));
        i1.k kVarH = kVar2.h();
        if (kVarH == null || recovered.a6.OkHttpHeadersComposeText.w(kVarH.g(), i1.n.f5199e) == null) {
            return;
        }
        recovered.a2.StringBuilderConstraintLayoutCompose.v(recovered.a6.OkHttpHeadersComposeText.w(kVarH.g(), i1.n.f5200f));
        if (kVar2.g().b(i1.n.f5215u)) {
            ArrayList arrayList = new ArrayList();
            List listF = kVarH.f(false, true);
            int size = listF.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                i1.k kVar3 = (i1.k) listF.get(i10);
                if (kVar3.g().b(i1.n.f5215u)) {
                    arrayList.add(kVar3);
                    if (kVar3.f5182c.L < kVar2.f5182c.L) {
                        i9++;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                boolean zI = i(arrayList);
                int i11 = zI ? 0 : i9;
                int i12 = zI ? i9 : 0;
                i1.f fVarG = kVar2.g();
                i1.q qVar = i1.n.f5215u;
                fVarG.getClass();
                recovered.v4.DiDalamnyaXLong.m(qVar, "key");
                Object obj = fVarG.f5172s.get(qVar);
                if (obj == null) {
                    obj = Boolean.FALSE;
                }
                kVar.k(s2.j.a(i11, 1, i12, 1, ((Boolean) obj).booleanValue()));
            }
        }
    }

    public static x1.k g(d0 d0Var) {
        x1.i iVar = new x1.i();
        iVar.f10570c = new x1.l();
        x1.k kVar = new x1.k(iVar);
        iVar.f10569b = kVar;
        iVar.f10568a = o3.a.class;
        try {
            d0Var.Q(false, true, new r.p(iVar, 22, d0Var));
            iVar.f10568a = "Deferred.asListenableFuture";
        } catch (Exception e9) {
            kVar.f10573t.j(e9);
        }
        return kVar;
    }

    public static final void g0(Spannable spannable, long j5, int i9, int i10) {
        if (j5 != recovered.s0.AndroidxComposeUiGraphics.f8402g) {
            k0(spannable, new ForegroundColorSpan(androidx.compose.ui.graphics.a.l(j5)), i9, i10);
        }
    }

    public static final Bundle ComposeUnitParcelFirebase(y6.e... eVarArr) {
        Bundle bundle = new Bundle(eVarArr.length);
        for (y6.e eVar : eVarArr) {
            String str = (String) eVar.f10885s;
            Object obj = eVar.f10886t;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                recovered.v4.DiDalamnyaXLong.j(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                n2.a.a(bundle, str, (IBinder) obj);
            } else if (obj instanceof Size) {
                n2.b.a(bundle, str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                n2.b.b(bundle, str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final void h0(Spannable spannable, long j5, androidx.compose.ui.unit.Density bVar, int i9, int i10) {
        recovered.v4.DiDalamnyaXLong.m(bVar, "density");
        long jB = w1.j.b(j5);
        if (w1.k.a(jB, 4294967296L)) {
            k0(spannable, new AbsoluteSizeSpan(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(bVaandroidx.compose.foundation.BorderStroke(j5)), false), i9, i10);
        } else if (w1.k.a(jB, 8589934592L)) {
            k0(spannable, new RelativeSizeSpan(w1.j.c(j5)), i9, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [z6.q] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v1 */
    public static final boolean i(ArrayList arrayList) {
        ?? arrayList2;
        Object objE0;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            arrayList2 = z6.q.f11103s;
        } else {
            arrayList2 = new ArrayList();
            Object obj = arrayList.get(0);
            int iK = recovered.v4.DiDalamnyaXLong.K(arrayList);
            int i9 = 0;
            while (i9 < iK) {
                i9++;
                Object obj2 = arrayList.get(i9);
                i1.k kVar = (i1.k) obj2;
                i1.k kVar2 = (i1.k) obj;
                arrayList2.add(new r0.c(recovered.s7.KBCoroutinesJobChannel.f(Math.abs(r0.c.c(kVar2.d().a()) - r0.c.c(kVar.d().a())), Math.abs(r0.c.d(kVar2.d().a()) - r0.c.d(kVar.d().a())))));
                obj = obj2;
            }
        }
        if (((Collection) arrayList2).size() == 1) {
            objE0 = o.E0(arrayList2);
        } else if (!arrayList2.isEmpty()) {
            objE0 = o.E0(arrayList2);
            int iK2 = recovered.v4.DiDalamnyaXLong.K(arrayList2);
            if (1 <= iK2) {
                int i10 = 1;
                while (true) {
                    objE0 = new r0.c(r0.c.f(((r0.c) objE0).f7787a, ((r0.c) arrayList2.get(i10)).f7787a));
                    if (i10 == iK2) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        long j5 = ((r0.c) objE0).f7787a;
        return r0.c.d(j5) < r0.c.c(j5);
    }

    public static boolean i0(Drawable drawable, int i9) {
        if (Build.VERSION.SDK_INT >= 23) {
            return l2.c.b(drawable, i9);
        }
        if (!f8491d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f8490c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e9) {
                Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e9);
            }
            f8491d = true;
        }
        Method method = f8490c;
        if (method != null) {
            try {
                methorecovered.d.AndroidxAppcompatAppAlertDialognvoke(drawable, Integer.valueOf(i9));
                return true;
            } catch (Exception e10) {
                Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e10);
                f8490c = null;
            }
        }
        return false;
    }

    public static final boolean j(q qVar) {
        recovered.v4.DiDalamnyaXLong.m(qVar, "<this>");
        return !qVar.f2220g && qVar.f2217d;
    }

    public static final void j0(Spannable spannable, r1.d dVar, int i9, int i10) {
        Object localeSpan;
        if (dVar != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                localeSpan = t1.a.f8786a.a(dVar);
            } else {
                localeSpan = new LocaleSpan(recovered.a6.OkHttpHeadersComposeText.K(dVar.f7810s.isEmpty() ? r1.f.f7812a.a().b() : dVar.b()));
            }
            k0(spannable, localeSpan, i9, i10);
        }
    }

    public static final boolean k(q qVar) {
        recovered.v4.DiDalamnyaXLong.m(qVar, "<this>");
        return qVar.f2220g && !qVar.f2217d;
    }

    public static final void k0(Spannable spannable, Object obj, int i9, int i10) {
        recovered.v4.DiDalamnyaXLong.m(spannable, "<this>");
        recovered.v4.DiDalamnyaXLong.m(obj, "span");
        spannable.setSpan(obj, i9, i10, 33);
    }

    public static void l(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void l0(Drawable drawable, int i9) {
        l2.b.g(drawable, i9);
    }

    public static void m(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void m0(Drawable drawable, ColorStateList colorStateList) {
        l2.b.h(drawable, colorStateList);
    }

    public static void n(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void n0(Drawable drawable, PorterDuff.Mode mode) {
        l2.b.i(drawable, mode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        if (r2 == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int o(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        int i9 = Build.VERSION.SDK_INT;
        String strD = i9 >= 23 ? h2.j.d(str) : null;
        if (strD != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int iMyUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (iMyUid2 == iMyUid && q2.b.a(packageName2, packageName)) {
                if (i9 >= 29) {
                    AppOpsManager appOpsManagerC = h2.k.c(context);
                    iC = h2.k.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                    if (iC == 0) {
                        iC = h2.k.a(appOpsManagerC, strD, iMyUid, h2.k.b(context));
                    }
                } else if (i9 >= 23) {
                    iC = h2.j.c((AppOpsManager) h2.j.a(context, AppOpsManager.class), strD, packageName);
                }
            } else if (i9 >= 23) {
                iC = h2.j.c((AppOpsManager) h2.j.a(context, AppOpsManager.class), strD, packageName);
            }
            return -2;
        }
        return 0;
    }

    public static void o0(Parcel parcel, int i9) {
        parcel.setDataPosition(parcel.dataPosition() + b0(parcel, i9));
    }

    public static int p0(Context context, int i9) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i9});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void q(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        int i9 = Build.VERSION.SDK_INT;
        drawable.clearColorFilter();
        if (i9 >= 23) {
            return;
        }
        if (drawable instanceof InsetDrawable) {
            q(l2.a.c((InsetDrawable) drawable));
            return;
        }
        if (drawable instanceof l2.f) {
            q(((l2.g) ((l2.f) drawable)).f6325x);
            return;
        }
        if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
            return;
        }
        int childCount = drawableContainerState.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            Drawable drawableB = l2.a.b(drawableContainerState, i10);
            if (drawableB != null) {
                q(drawableB);
            }
        }
    }

    public static boolean q0(int i9, Context context, String str) {
        h.a aVarA = q4.b.a(context);
        aVarA.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) aVarA.f4718a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i9, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static Bundle r(Parcel parcel, int i9) {
        int iB0 = b0(parcel, i9);
        int iDataPosition = parcel.dataPosition();
        if (iB0 == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iB0);
        return bundle;
    }

    public static int r0(Parcel parcel) {
        int i9 = parcel.readInt();
        int iB0 = b0(parcel, i9);
        char c9 = (char) i9;
        int iDataPosition = parcel.dataPosition();
        if (c9 != 20293) {
            throw new n4.b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i9))), parcel);
        }
        int i10 = iB0 + iDataPosition;
        if (i10 < iDataPosition || i10 > parcel.dataSize()) {
            throw new n4.b(recovered.a2.StringBuilderConstraintLayoutCompose.m("Size read is invalid start=", iDataPosition, " end=", i10), parcel);
        }
        return i10;
    }

    public static Parcelable s(Parcel parcel, int i9, Parcelable.Creator creator) {
        int iB0 = b0(parcel, i9);
        int iDataPosition = parcel.dataPosition();
        if (iB0 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iB0);
        return parcelable;
    }

    public static Drawable s0(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23 || (drawable instanceof l2.e)) {
            return drawable;
        }
        l2.h hVar = new l2.h(drawable);
        l2.h.e();
        return hVar;
    }

    public static String t(Parcel parcel, int i9) {
        int iB0 = b0(parcel, i9);
        int iDataPosition = parcel.dataPosition();
        if (iB0 == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iB0);
        return string;
    }

    public static int t0(int i9) {
        int[] iArr = {1, 2, 3};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr[i10];
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            if (i12 == i9) {
                return i11;
            }
        }
        return 1;
    }

    public static Object[] u(Parcel parcel, int i9, Parcelable.Creator creator) {
        int iB0 = b0(parcel, i9);
        int iDataPosition = parcel.dataPosition();
        if (iB0 == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iB0);
        return objArrCreateTypedArray;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a8 A[Catch: all -> 0x00a4, PHI: r1
      0x00a8: PHI (r1v4 java.lang.Thread) = (r1v3 java.lang.Thread), (r1v15 java.lang.Thread) binds: [B:7:0x000a, B:46:0x00a1] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000c, B:45:0x009f, B:60:0x00ce, B:12:0x001f, B:51:0x00a7, B:52:0x00a8, B:63:0x00d2, B:64:0x00d3, B:53:0x00a9, B:59:0x00cd, B:58:0x00b3, B:13:0x0020, B:15:0x002d, B:25:0x0047, B:26:0x004e, B:28:0x0059, B:34:0x006e, B:35:0x0073, B:42:0x0083, B:43:0x009d, B:18:0x003c), top: B:74:0x0003, inners: #0, #6 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader u0() {
        SecurityException e9;
        Thread thread;
        ThreadGroup threadGroup;
        if (f8488a == null) {
            Thread thread2 = f8489b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = f8489b.getContextClassLoader();
                    } catch (SecurityException e10) {
                        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e10.getMessage());
                    }
                }
                f8488a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i9 = 0;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i10];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i10++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i9 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i9];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i9++;
                                }
                                if (thread == null) {
                                    try {
                                        g gVar = new g(threadGroup);
                                        try {
                                            gVaandroidx.compose.foundation.BorderStrokeetContextClassLoader(null);
                                            gVaandroidx.compose.foundation.BorderStroketart();
                                            thread = gVar;
                                        } catch (SecurityException e11) {
                                            e9 = e11;
                                            thread = gVar;
                                            Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e9.getMessage());
                                        }
                                    } catch (SecurityException e12) {
                                        e9 = e12;
                                    }
                                }
                            } catch (SecurityException e13) {
                                e9 = e13;
                                thread = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    thread2 = thread;
                }
                f8489b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = f8489b.getContextClassLoader();
                    }
                }
                f8488a = contextClassLoader;
            }
        }
        return f8488a;
    }

    public static boolean v(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = v(file2) && z;
        }
        return z;
    }

    public static HashSet v0(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static void w(Parcel parcel, int i9) {
        if (parcel.dataPosition() != i9) {
            throw new n4.b(recovered.a2.StringBuilderConstraintLayoutCompose.k("Overread allowed size end=", i9), parcel);
        }
    }

    public static void w0(Parcel parcel, int i9, int i10) {
        if (i9 == i10) {
            return;
        }
        String hexString = Integer.toHexString(i9);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i10);
        sb.append(" got ");
        sb.append(i9);
        sb.append(" (0x");
        throw new n4.b(recovered.a2.StringBuilderConstraintLayoutCompose.q(sb, hexString, ")"), parcel);
    }

    public static final boolean x(int i9, int i10) {
        return i9 == i10;
    }

    public static void x0(p4 p4Var, SQLiteDatabase sQLiteDatabase) {
        synchronized (n0.class) {
        }
        String path = sQLiteDatabase.getPath();
        int i9 = m0.f3023a;
        File file = new File(path);
        boolean readable = file.setReadable(false, false);
        r4 r4Var = p4Var.f10085i;
        if (!readable) {
            r4Var.d("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            r4Var.d("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            r4Var.d("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        r4Var.d("Failed to turn on database write permission for owner");
    }

    public static final boolean y(int i9, int i10) {
        return i9 == i10;
    }

    public static void y0(p4 p4Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) {
        r4 r4Var = p4Var.f10085i;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                boolean zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
                if (!zMoveToFirst) {
                    sQLiteDatabase.execSQL(str2);
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e9) {
            r4Var.b(str, e9, "Error querying for table");
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        try {
            HashSet hashSetV0 = v0(sQLiteDatabase, str);
            for (String str4 : str3.split(",")) {
                if (!hashSetV0.remove(str4)) {
                    throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                }
            }
            if (strArr != null) {
                for (int i9 = 0; i9 < strArr.length; i9 += 2) {
                    if (!hashSetV0.remove(strArr[i9])) {
                        sQLiteDatabase.execSQL(strArr[i9 + 1]);
                    }
                }
            }
            if (hashSetV0.isEmpty()) {
                return;
            }
            r4Var.b(str, TextUtils.join(", ", hashSetV0), "Table has extra columns. table, columns");
        } catch (SQLiteException e10) {
            p4Var.f10082f.c(str, "Failed to verify columns on table that was just created");
            throw e10;
        }
    }

    public static final i0 z(i0 i0Var, i1.j jVar) {
        recovered.v4.DiDalamnyaXLong.m(i0Var, "<this>");
        do {
            i0Var = i0Var.k();
            if (i0Var == null) {
                return null;
            }
        } while (!((Boolean) jVar.invoke(i0Var)).booleanValue());
        return i0Var;
    }

    public static int z0(int i9) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i10 = 0; i10 < 6; i10++) {
            int i11 = iArr[i10];
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            if (i12 == i9) {
                return i11;
            }
        }
        return 1;
    }

    public abstract List p(String str, List list);
}
