package s4;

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
import b1.q;
import com.google.android.gms.internal.measurement.m0;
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
public abstract class h {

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
    public static w0.e f8499l;

    public static final void A(i0 r8, List r9) {
        d0.h r10 = r8.l();
        int r11 = r10.f3809u;
        if (r11 <= 0) goto L11;
        Object[] r12 = r10.f3807s;
        int r13 = 0;
    L5:
        i0 r14 = (i0) r12[r13];
        q1 r15 = J(r14);
        if (r15 == null) goto L8;
        r9.add(r15);
    L9:
        r13 = r13 + 1;
        if (r13 < r11) goto L5;
        return;
    L8:
        A(r14, r9);
        goto L9
    }

    public static void A0(Parcel r8, int r9, int r10) {
        int r11 = b0(r8, r9);
        if (r11 != r10) goto L5;
        return;
    L5:
        String r12 = Integer.toHexString(r11);
        StringBuilder r13 = new StringBuilder("Expected size ");
        r13.append(r10);
        r13.append(" got ");
        r13.append(r11);
        r13.append(" (0x");
        throw new n4.b(a2.a.q(r13, r12, ")"), r8);
    }

    public static t B(String r9) {
        Matcher r8 = t.f478c.matcher(r9);
        if (r8.lookingAt() == false) goto L32;
        String r10 = r8.group(1);
        v4.d.l(r10, "typeSubtype.group(1)");
        Locale r11 = Locale.US;
        v4.d.l(r11, "Locale.US");
        v4.d.l(r10.toLowerCase(r11), "(this as java.lang.String).toLowerCase(locale)");
        String r12 = r8.group(2);
        v4.d.l(r12, "typeSubtype.group(2)");
        v4.d.l(r12.toLowerCase(r11), "(this as java.lang.String).toLowerCase(locale)");
        ArrayList r13 = new ArrayList();
        Matcher r14 = t.f479d.matcher(r9);
        int r15 = r8.end();
    L6:
        if (r15 >= r9.length()) goto L25;
        r14.region(r15, r9.length());
        if (r14.lookingAt() == false) goto L23;
        String r16 = r14.group(1);
        if (r16 == null) goto L11;
        String r17 = r14.group(2);
        if (r17 != null) goto L16;
        r17 = r14.group(3);
    L22:
        r13.add(r16);
        r13.add(r17);
        goto L11
    L16:
        if (r7.i.U0(r17, "'", false) == false) goto L22;
        if (r17.endsWith("'") == false) goto L22;
        if (r17.length() <= 2) goto L22;
        r17 = r17.substring(1, r17.length() - 1);
        v4.d.l(r17, "(this as java.lang.Strin…ing(startIndex, endIndex)");
    L11:
        r15 = r14.end();
        goto L6
    L23:
        StringBuilder r18 = new StringBuilder("Parameter is not formatted correctly: \"");
        String r19 = r9.substring(r15);
        v4.d.l(r19, "(this as java.lang.String).substring(startIndex)");
        r18.append(r19);
        r18.append("\" for: \"");
        r18.append(r9);
        r18.append('\"');
        throw new IllegalArgumentException(r18.toString().toString());
    L25:
        Object[] r20 = r13.toArray(new String[0]);
        if (r20 == null) goto L30;
        return new t(r9, (String[]) r20);
    L30:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L32:
        throw new IllegalArgumentException(("No subtype found for: \"" + r9 + '\"').toString());
    }

    public static Drawable C(CompoundButton r8) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return v2.d.a(r8);
    L7:
        if (f8495h == false) goto L23;
    L14:
        Field r9 = f8494g;
        if (r9 != null) goto L21;
    L20:
        return null;
    L21:
        return (Drawable) r9.get(r8);
    L18:
        e = move-exception;
        Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e);
        f8494g = null;
        goto L20
    L23:
        Field r10 = CompoundButton.class.getDeclaredField("mButtonDrawable");     // Catch: NoSuchFieldException -> L11
        f8494g = r10;     // Catch: NoSuchFieldException -> L11
        r10.setAccessible(true);     // Catch: NoSuchFieldException -> L11
    L13:
        f8495h = true;
    L11:
        e = move-exception;
        Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e);
        goto L13
    }

    public static final float D(Layout r8, int r9, Paint r10) {
        v4.d.m(r8, "<this>");
        v4.d.m(r10, "paint");
        float r11 = r8.getLineLeft(r9);
        r r12 = l1.t.f6317a;
        if (r8.getEllipsisCount(r9) <= 0) goto L5;
        boolean r13 = true;
    L7:
        if (r13 == true) goto L9;
    L21:
        return 0.0f;
    L9:
        if (r8.getParagraphDirection(r9) != 1) goto L21;
        if (r11 >= 0.0f) goto L21;
        float r14 = r10.measureText("…") + (r8.getPrimaryHorizontal(r8.getEllipsisStart(r9) + r8.getLineStart(r9)) - r11);
        Layout.Alignment r15 = r8.getParagraphAlignment(r9);
        if (r15 != null) goto L16;
    L19:
        float r16 = Math.abs(r11);
        float r17 = r8.getWidth() - r14;
    L20:
        return r17 + r16;
    L16:
        if (n1.d.f6650a[r15.ordinal()] != 1) goto L19;
        r16 = Math.abs(r11);
        r17 = (r8.getWidth() - r14) / 2.0f;
        goto L20
    L5:
        r13 = false;
        goto L7
    }

    public static final float E(Layout r8, int r9, Paint r10) {
        v4.d.m(r8, "<this>");
        v4.d.m(r10, "paint");
        r r11 = l1.t.f6317a;
        if (r8.getEllipsisCount(r9) > 0) goto L5;
        return 0.0f;
    L5:
        if (r8.getParagraphDirection(r9) == (-1)) goto L7;
        return 0.0f;
    L7:
        if (r8.getWidth() >= r8.getLineRight(r9)) goto L20;
        float r12 = r10.measureText("…") + (r8.getLineRight(r9) - r8.getPrimaryHorizontal(r8.getEllipsisStart(r9) + r8.getLineStart(r9)));
        Layout.Alignment r13 = r8.getParagraphAlignment(r9);
        if (r13 != null) goto L12;
    L15:
        float r14 = r8.getWidth() - r8.getLineRight(r9);
        float r15 = r8.getWidth() - r12;
    L16:
        return r14 - r15;
    L12:
        if (n1.d.f6650a[r13.ordinal()] != 1) goto L15;
        r14 = r8.getWidth() - r8.getLineRight(r9);
        r15 = (r8.getWidth() - r12) / 2.0f;
        goto L16
    L20:
        return 0.0f;
    }

    public static int F(Drawable r8) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return l2.c.a(r8);
    L7:
        if (f8493f == false) goto L23;
    L14:
        Method r9 = f8492e;
        if (r9 != null) goto L21;
    L20:
        return 0;
    L21:
        return ((Integer) r9.invoke(r8, new Object[0])).intValue();
    L18:
        e = move-exception;
        Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e);
        f8492e = null;
        goto L20
    L23:
        Method r10 = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);     // Catch: NoSuchMethodException -> L11
        f8492e = r10;     // Catch: NoSuchMethodException -> L11
        r10.setAccessible(true);     // Catch: NoSuchMethodException -> L11
    L13:
        f8493f = true;
    L11:
        e = move-exception;
        Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e);
        goto L13
    }

    public static d0.b G(TypedArray r8, XmlPullParser r9, Resources.Theme r10, String r11, int r12) {
        if (M(r9, r11) == false) goto L18;
        TypedValue r13 = new TypedValue();
        r8.getValue(r12, r13);
        int r14 = r13.type;
        if (r14 < 28) goto L19;
        if (r14 > 31) goto L19;
        return new d0.b(null, null, r13.data);
    L19:
        d0.b r15 = d0.b.a(r8.getResources(), r8.getResourceId(r12, 0), r10);     // Catch: Exception -> L13
    L15:
        if (r15 == null) goto L18;
        return r15;
    L13:
        e = move-exception;
        Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
        r15 = null;
    L18:
        return new d0.b(null, null, 0);
    }

    public static String H(TypedArray r8, XmlResourceParser r9, String r10, int r11) {
        if (M(r9, r10) == true) goto L7;
        return null;
    L7:
        return r8.getString(r11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [n0.n] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final q1 I(i0 r8) {
        v4.d.m(r8, "<this>");
        n r9 = r8.P.f4611e;
        int r10 = r9.f6641u & 8;
        ?? r11 = r9;
        if (r10 == 0) goto L15;
    L4:
        if (r11 == 0) goto L15;
        if ((r11.f6640t & 8) == 0) goto L13;
        if ((r11 instanceof q1) == false) goto L13;
        if (((q1) r11).h().f5173t == false) goto L13;
    L17:
        return (q1) r11;
    L13:
        if ((r11.f6641u & 8) == 0) goto L15;
        r11 = r11.f6643w;
    L15:
        r11 = 0;
        goto L17
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [n0.n] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final q1 J(i0 r8) {
        v4.d.m(r8, "<this>");
        n r9 = r8.P.f4611e;
        int r10 = r9.f6641u & 8;
        ?? r11 = r9;
        if (r10 == 0) goto L13;
    L4:
        if (r11 == 0) goto L13;
        if ((r11.f6640t & 8) == 0) goto L11;
        if ((r11 instanceof q1) == false) goto L11;
    L15:
        return (q1) r11;
    L11:
        if ((r11.f6641u & 8) == 0) goto L13;
        r11 = r11.f6643w;
    L13:
        r11 = 0;
        goto L15
    }

    public static final long K(double r8) {
        return U((float) r8, 4294967296L);
    }

    public static final long L(int r8) {
        return U(r8, 4294967296L);
    }

    public static boolean M(XmlPullParser r8, String r9) {
        if (r8.getAttributeValue("http://schemas.android.com/apk/res/android", r9) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean N(i1.k r8) {
        if (a6.b.w(r8.g(), i1.n.f5200f) == null) goto L5;
    L8:
        return true;
    L5:
        if (a6.b.w(r8.g(), i1.n.f5199e) != null) goto L8;
        return false;
    }

    public static int O(int r8) {
        if (r8 != 1) goto L5;
        return 0;
    L5:
        if (r8 != 2) goto L7;
        return 1;
    L7:
        if (r8 != 4) goto L9;
        return 2;
    L9:
        if (r8 != 8) goto L11;
        return 3;
    L11:
        if (r8 != 16) goto L13;
        return 4;
    L13:
        if (r8 != 32) goto L15;
        return 5;
    L15:
        if (r8 != 64) goto L17;
        return 6;
    L17:
        if (r8 != 128) goto L19;
        return 7;
    L19:
        if (r8 != 256) goto L22;
        return 8;
    L22:
        throw new IllegalArgumentException(a2.a.k("type needs to be >= FIRST and <= LAST, type=", r8));
    }

    public static boolean P(Context r8, int r9) {
        if (q0(r9, r8, "com.google.android.gms") == true) goto L24;
    L23:
        return false;
    L24:
        PackageInfo r10 = r8.getPackageManager().getPackageInfo("com.google.android.gms", 64);     // Catch: PackageManager.NameNotFoundException -> L20
        k4.g r11 = k4.g.a(r8);
        r11.getClass();
        if (r10 != null) goto L11;
        return false;
    L11:
        if (k4.g.d(r10, false) == false) goto L14;
    L12:
        return true;
    L14:
        if (k4.g.d(r10, true) == true) goto L16;
        return false;
    L16:
        if (k4.f.a(r11.f6088a) == true) goto L12;
        Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        return false;
    L21:
        if (Log.isLoggable("UidVerifier", 3) == false) goto L23;
        Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
        goto L23
    }

    public static final boolean Q(q r8, long r9) {
        v4.d.m(r8, "$this$isOutOfBounds");
        long r10 = r8.f2216c;
        float r11 = r0.c.c(r10);
        float r12 = r0.c.d(r10);
        int r13 = (int) (r9 >> 32);
        int r14 = (int) (r9 & 4294967295L);
        if (r11 >= 0.0f) goto L5;
    L12:
        return true;
    L5:
        if (r11 > r13) goto L12;
        if (r12 < 0.0f) goto L12;
        if (r12 > r14) goto L12;
        return false;
    }

    public static final boolean R(q r8, long r9, long r10) {
        v4.d.m(r8, "$this$isOutOfBounds");
        if (i8.d.x(r8.f2221h, 1) == false) goto L5;
        long r11 = r8.f2216c;
        float r12 = r0.c.c(r11);
        float r13 = r0.c.d(r11);
        float r14 = -r0.f.d(r10);
        float r15 = r0.f.d(r10) + ((int) (r9 >> 32));
        float r16 = -r0.f.b(r10);
        float r17 = r0.f.b(r10) + ((int) (r9 & 4294967295L));
        if (r12 >= r14) goto L9;
        return true;
    L9:
        if (r12 <= r15) goto L11;
        return true;
    L11:
        if (r13 >= r16) goto L13;
        return true;
    L13:
        if (r13 > r17) goto L20;
        return false;
    L20:
        return true;
    L5:
        return Q(r8, r9);
    }

    public static final boolean S(long r8) {
        w1.k[] r9 = w1.j.f9616b;
        if ((r8 & 1095216660480L) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static TypedArray T(Resources r8, Resources.Theme r9, AttributeSet r10, int[] r11) {
        if (r9 != null) goto L6;
        return r8.obtainAttributes(r10, r11);
    L6:
        return r9.obtainStyledAttributes(r10, r11, 0, 0);
    }

    public static final long U(float r8, long r9) {
        long r10 = r9 | (((long) Float.floatToIntBits(r8)) & 4294967295L);
        w1.k[] r11 = w1.j.f9616b;
        return r10;
    }

    public static final boolean V(String r8) {
        v4.d.m(r8, "method");
        if (v4.d.c(r8, "GET") == false) goto L5;
    L7:
        return false;
    L5:
        if (v4.d.c(r8, "HEAD") == true) goto L7;
        return true;
    }

    public static final long W(q r8, boolean r9) {
        long r10 = r8.f2219f;
        long r11 = r0.c.e(r8.f2216c, r10);
        if (r9 == false) goto L5;
        return r11;
    L5:
        if (r8.b() == false) goto L9;
        int r12 = r0.c.f7786e;
        return r0.c.f7783b;
    L9:
        return r11;
    }

    public static boolean X(Parcel r8, int r9) {
        A0(r8, r9, 4);
        if (r8.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static IBinder Y(Parcel r8, int r9) {
        int r10 = b0(r8, r9);
        int r11 = r8.dataPosition();
        if (r10 != 0) goto L6;
        return null;
    L6:
        IBinder r12 = r8.readStrongBinder();
        r8.setDataPosition(r11 + r10);
        return r12;
    }

    public static int Z(Parcel r8, int r9) {
        A0(r8, r9, 4);
        return r8.readInt();
    }

    public static final w1.c a(Context r8) {
        v4.d.m(r8, "context");
        return new w1.c(r8.getResources().getDisplayMetrics().density, r8.getResources().getConfiguration().fontScale);
    }

    public static long a0(Parcel r8, int r9) {
        A0(r8, r9, 8);
        return r8.readLong();
    }

    public static final long b(float r8, float r9) {
        long r10 = Float.floatToIntBits(r8);
        long r11 = (((long) Float.floatToIntBits(r9)) & 4294967295L) | (r10 << 32);
        int r12 = w1.e.f9604c;
        return r11;
    }

    public static int b0(Parcel r8, int r9) {
        if ((r9 & (-65536)) == (-65536)) goto L7;
        return (char) (r9 >> 16);
    L7:
        return r8.readInt();
    }

    public static final long c(float r8, float r9) {
        long r10 = Float.floatToIntBits(r8);
        long r11 = (((long) Float.floatToIntBits(r9)) & 4294967295L) | (r10 << 32);
        int r12 = w1.f.f9608c;
        return r11;
    }

    public static final float c0(long r8, float r9, w1.b r10) {
        long r11 = w1.j.b(r8);
        if (w1.k.a(r11, 4294967296L) == false) goto L6;
        return r10.s(r8);
    L6:
        if (w1.k.a(r11, 8589934592L) == true) goto L11;
        return Float.NaN;
    L11:
        return w1.j.c(r8) * r9;
    }

    public static final long d(int r8, int r9) {
        if (r8 < 0) goto L10;
        if (r9 < 0) goto L8;
        long r10 = (((long) r9) & 4294967295L) | (((long) r8) << 32);
        int r11 = y.f5890c;
        return r10;
    L8:
        throw new IllegalArgumentException(("end cannot be negative. [start: " + r8 + ", end: " + r9 + ']').toString());
    L10:
        throw new IllegalArgumentException(("start cannot be negative. [start: " + r8 + ", end: " + r9 + ']').toString());
    }

    public static final void d0(View r8, t3.e r9) {
        v4.d.m(r8, "<this>");
        r8.setTag(R.id.view_tree_saved_state_registry_owner, r9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean e(z r8) {
        p r9 = r8.f5895c;
        int r10 = 0;
        if (r9 != null) goto L5;
    L7:
        k1.f r11 = null;
    L9:
        if (r11 == null) goto L15;
        if (r11.f5777a != 1) goto L15;
        r10 = 1;
    L15:
        return r10 ^ 1;
    L5:
        if (r9.f5818a == null) goto L7;
        r11 = new k1.f(r10);
        goto L9
    }

    public static final void e0(s2.k r8, i1.k r9) {
        a2.a.v(a6.b.w(r9.g(), i1.n.f5200f));
        ArrayList r10 = new ArrayList();
        int r11 = 1;
        if (a6.b.w(r9.g(), i1.n.f5199e) == null) goto L11;
        List r12 = r9.f(false, true);
        int r13 = r12.size();
        int r14 = 0;
    L5:
        if (r14 >= r13) goto L11;
        i1.k r15 = (i1.k) r12.get(r14);
        if (r15.g().b(i1.n.f5215u) == false) goto L9;
        r10.add(r15);
    L9:
        r14 = r14 + 1;
    L11:
        if ((!r10.isEmpty()) == false) goto L23;
        boolean r16 = i(r10);
        if (r16 == false) goto L15;
        int r17 = 1;
    L16:
        if (r16 == false) goto L18;
        r11 = r10.size();
    L18:
        r8.f8467a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(r17, r11, false, 0));
        return;
    L15:
        r17 = r10.size();
        goto L16
    }

    public static void f(a2.f r36, y1.d r37, ArrayList r38, int r39) {
        a2.f r8 = r36;
        int r12 = 2;
        if (r39 != 0) goto L5;
        int r14 = r8.f215y0;
        a2.c[] r15 = r8.B0;
        int r16 = 0;
    L6:
        int r9 = 0;
    L7:
        if (r9 >= r14) goto L433;
        a2.c r10 = r15[r9];
        boolean r11 = r10.f157q;
        a2.e r13 = r10.f141a;
        int r17 = 3;
        int r18 = 1;
        int r19 = 8;
        y1.g r110 = null;
        if (r11 == true) goto L97;
        int r20 = r10.f152l;
        int r21 = r20 * 2;
        a2.e r111 = r13;
        a2.e r22 = r111;
        boolean r112 = false;
    L11:
        if (r112 == true) goto L77;
        r10.f149i += r18;
        r111.f190l0[r20] = null;
        r111.f188k0[r20] = null;
        int r23 = r111.f178f0;
        a2.d[] r24 = r111.P;
        if (r23 == r19) goto L63;
        r111.k(r20);
        r24[r21].e();
        int r25 = r21 + 1;
        r24[r25].e();
        r24[r21].e();
        r24[r25].e();
        if (r10.f142b != null) goto L17;
        r10.f142b = r111;
    L17:
        r10.f144d = r111;
        int r26 = r111.f196o0[r20];
        if (r26 != r17) goto L63;
        int r27 = r111.f200s[r20];
        if (r27 == 0) goto L25;
        if (r27 == r17) goto L25;
        if (r27 == r12) goto L25;
    L49:
        if (r20 != 0) goto L57;
        if (r111.f198q == 0) goto L54;
    L62:
        a2.e r28 = r22;
        if (r28 == r111) goto L66;
        r28.f190l0[r20] = r111;
    L66:
        a2.d r29 = r24[r21 + 1].f163f;
        if (r29 == null) goto L72;
        a2.e r30 = r29.f161d;
        a2.d r31 = r30.P[r21].f163f;
        if (r31 == null) goto L72;
        if (r31.f161d != r111) goto L72;
    L73:
        if (r30 != null) goto L76;
        r30 = r111;
        r112 = true;
    L76:
        r22 = r111;
        r9 = r9;
        r18 = 1;
        r19 = 8;
        r12 = 2;
        r111 = r30;
        r17 = 3;
    L72:
        r30 = null;
        goto L73
    L54:
        if (r111.f201t != 0) goto L62;
        int r32 = r111.f202u;
        goto L62
    L57:
        if (r111.f199r != 0) goto L62;
        if (r111.f204w != 0) goto L62;
        int r33 = r111.f205x;
    L25:
        r10.f150j++;
        float r113 = r111.f186j0[r20];
        if (r113 <= 0.0f) goto L29;
        r10.f151k += r113;
    L29:
        if (r111.f178f0 == 8) goto L43;
        if (r26 != 3) goto L43;
        if (r27 == 0) goto L35;
        if (r27 != 3) goto L43;
    L35:
        if (r113 >= 0.0f) goto L37;
        r10.f154n = true;
    L39:
        if (r10.f148h != null) goto L41;
        r10.f148h = new ArrayList();
    L41:
        r10.f148h.add(r111);
        goto L43
    L37:
        r10.f155o = true;
    L43:
        if (r10.f146f != null) goto L45;
        r10.f146f = r111;
    L45:
        a2.e r34 = r10.f147g;
        if (r34 == null) goto L48;
        r34.f188k0[r20] = r111;
    L48:
        r10.f147g = r111;
    L63:
        r9 = r9;
        goto L62
    L77:
        int r210 = r9;
        a2.e r35 = r10.f142b;
        if (r35 == null) goto L80;
        r35.P[r21].e();
    L80:
        a2.e r40 = r10.f144d;
        if (r40 == null) goto L83;
        r40.P[r21 + 1].e();
    L83:
        r10.f143c = r111;
        if (r20 == 0) goto L86;
    L88:
        r10.f145e = r13;
    L90:
        if (r10.f155o == true) goto L92;
    L94:
        boolean r41 = false;
    L95:
        r10.f156p = r41;
    L98:
        r10.f157q = true;
        if (r38 != 0) goto L101;
    L104:
        a2.e r114 = r10.f143c;
        a2.e r115 = r10.f142b;
        a2.e r42 = r10.f144d;
        a2.e r43 = r10.f145e;
        float r44 = r10.f151k;
        if (r8.f196o0[r39] != 2) goto L107;
        boolean r45 = true;
    L108:
        if (r39 != 0) goto L121;
        int r46 = r43.f182h0;
        if (r46 != 0) goto L112;
        boolean r211 = true;
    L113:
        if (r46 != 1) goto L115;
        boolean r116 = true;
    L116:
        if (r46 != 2) goto L118;
        boolean r47 = true;
    L119:
        boolean r212 = r211;
    L120:
        boolean r48 = false;
    L132:
        a2.d[] r49 = r8.P;
        if (r48 == true) goto L190;
        a2.d r117 = r13.P[r16];
        if (r47 == false) goto L137;
        int r213 = 1;
    L138:
        int r214 = r117.e();
        boolean r215 = r48;
        int[] r50 = r13.f196o0;
        int r310 = r14;
        a2.c[] r311 = r15;
        if (r50[r39] == 3) goto L141;
    L143:
        boolean r118 = false;
    L144:
        a2.d r119 = r117.f163f;
        if (r119 == null) goto L148;
        if (r13 == r13) goto L148;
        r214 = r119.e() + r214;
    L148:
        int r120 = r214;
        if (r47 == false) goto L154;
        if (r13 == r13) goto L154;
        if (r13 == r115) goto L154;
        r213 = 8;
    L154:
        a2.d r51 = r117.f163f;
        if (r51 == null) goto L169;
        if (r13 != r115) goto L158;
        r37.f(r117.f166i, r51.f166i, r120, 6);
    L159:
        if (r118 == false) goto L162;
        if (r47 == true) goto L162;
        r213 = 5;
    L162:
        if (r13 != r115) goto L167;
        if (r47 == false) goto L167;
        if (r13.R[r39] == false) goto L167;
        int r52 = 5;
    L168:
        r37.e(r117.f166i, r117.f163f.f166i, r120, r52);
    L170:
        a2.d[] r53 = r13.P;
        if (r45 == true) goto L173;
    L179:
        a2.d r54 = r53[r16 + 1].f163f;
        if (r54 == null) goto L185;
        a2.e r55 = r54.f161d;
        a2.d r56 = r55.P[r16].f163f;
        if (r56 == null) goto L185;
        if (r56.f161d != r13) goto L185;
    L186:
        if (r55 == null) goto L188;
        r13 = r55;
        r48 = r215;
    L189:
        r43 = r43;
        r14 = r310;
        r15 = r311;
        r13 = r13;
        r10 = r10;
        goto L132
    L188:
        r48 = true;
    L185:
        r55 = null;
        goto L186
    L173:
        if (r13.f178f0 != 8) goto L175;
    L177:
        int r57 = 0;
    L178:
        r37.f(r53[r16].f166i, r49[r16].f166i, r57, 8);
        goto L179
    L175:
        if (r50[r39] != 3) goto L177;
        r57 = 0;
        r37.f(r53[r16 + 1].f166i, r53[r16].f166i, 0, 5);
    L167:
        r52 = r213;
        goto L168
    L158:
        r37.f(r117.f166i, r51.f166i, r120, 8);
        goto L159
    L169:
        r10 = r10;
        r13 = r13;
        goto L170
    L141:
        if (r13.f200s[r39] != 0) goto L143;
        r118 = true;
        goto L144
    L137:
        r213 = 4;
        goto L138
    L190:
        a2.c r312 = r10;
        a2.e r216 = r43;
        a2.e r313 = r13;
        int r314 = r14;
        a2.c[] r315 = r15;
        if (r42 == null) goto L209;
        int r58 = r16 + 1;
        if (r114.P[r58].f163f == null) goto L209;
        a2.d r59 = r42.P[r58];
        if (r42.f196o0[r39] != 3) goto L203;
        if (r42.f200s[r39] != 0) goto L203;
        if (r47 == true) goto L203;
        a2.d r60 = r59.f163f;
        if (r60.f161d != r8) goto L203;
        r37.e(r59.f166i, r60.f166i, -r59.e(), 5);
    L207:
        r37.g(r59.f166i, r114.P[r58].f163f.f166i, -r59.e(), 6);
    L203:
        if (r47 == false) goto L207;
        a2.d r61 = r59.f163f;
        if (r61.f161d != r8) goto L207;
        r37.e(r59.f166i, r61.f166i, -r59.e(), 4);
    L209:
        if (r45 == false) goto L211;
        int r62 = r16 + 1;
        y1.g r63 = r49[r62].f166i;
        a2.d r64 = r114.P[r62];
        r37.f(r63, r64.f166i, r64.e(), 8);
    L211:
        a2.c r65 = r312;
        ArrayList r66 = r65.f148h;
        if (r66 == null) goto L255;
        int r67 = r66.size();
        if (r67 <= 1) goto L255;
        if (r65.f154n == true) goto L218;
    L220:
        float r68 = r44;
    L221:
        a2.e r121 = null;
        float r69 = 0.0f;
        int r70 = 0;
    L222:
        if (r70 >= r67) goto L255;
        a2.e r122 = (a2.e) r66.get(r70);
        float r71 = r122.f186j0[r39];
        a2.d[] r123 = r122.P;
        if (r71 >= 0.0f) goto L232;
        if (r65.f156p == false) goto L228;
        r37.e(r123[r16 + 1].f166i, r123[r16].f166i, 0, 4);
    L234:
        r65 = r65;
        r66 = r66;
        r67 = r67;
    L254:
        r70 = r70 + 1;
        r65 = r65;
        r67 = r67;
        r66 = r66;
        goto L222
    L228:
        r71 = 1.0f;
    L232:
        if (r71 != 0.0f) goto L236;
        r37.e(r123[r16 + 1].f166i, r123[r16].f166i, 0, 8);
        goto L234
    L236:
        if (r121 == null) goto L253;
        a2.d[] r124 = r121.P;
        y1.g r72 = r124[r16].f166i;
        int r217 = r16 + 1;
        y1.g r125 = r124[r217].f166i;
        y1.g r73 = r123[r16].f166i;
        y1.g r126 = r123[r217].f166i;
        y1.c r74 = r37.l();
        r74.f10707b = 0.0f;
        float r75 = -1.0f;
        if (r68 == 0.0f) goto L250;
        if (r69 == r71) goto L250;
        if (r69 != 0.0f) goto L246;
        r74.f10709d.g(r72, 1.0f);
        r74.f10709d.g(r125, -1.0f);
    L251:
        r37.c(r74);
        goto L253
    L246:
        if (r71 != 0.0f) goto L248;
        r74.f10709d.g(r73, 1.0f);
        r74.f10709d.g(r126, -1.0f);
        goto L251
    L248:
        float r76 = (r69 / r68) / (r71 / r68);
        r74.f10709d.g(r72, 1.0f);
        r74.f10709d.g(r125, -1.0f);
        r74.f10709d.g(r126, r76);
        y1.b r77 = r74.f10709d;
        r75 = -r76;
    L249:
        r77.g(r73, r75);
    L250:
        r74.f10709d.g(r72, 1.0f);
        r74.f10709d.g(r125, -1.0f);
        r74.f10709d.g(r126, 1.0f);
        r77 = r74.f10709d;
    L253:
        r69 = r71;
        r121 = r122;
        goto L254
    L218:
        if (r65.f156p == true) goto L220;
        r68 = r65.f150j;
    L255:
        a2.c r218 = r65;
        if (r115 == null) goto L260;
        if (r115 == r42) goto L261;
        if (r47 == false) goto L260;
    L261:
        a2.d r78 = r313.P[r16];
        int r79 = r16 + 1;
        a2.d r80 = r114.P[r79];
        a2.d r81 = r78.f163f;
        if (r81 == null) goto L264;
        y1.g r82 = r81.f166i;
    L265:
        a2.d r83 = r80.f163f;
        if (r83 == null) goto L268;
        y1.g r84 = r83.f166i;
    L269:
        a2.d r85 = r115.P[r16];
        if (r42 == null) goto L272;
        r80 = r42.P[r79];
    L272:
        if (r82 == null) goto L280;
        if (r84 == null) goto L280;
        if (r39 != 0) goto L278;
        float r86 = r216.f172c0;
    L277:
        float r87 = r86;
        a2.e r127 = r42;
        int r128 = r210;
        r37.b(r85.f166i, r82, r85.e(), r87, r84, r80.f166i, r80.e(), 7);
    L281:
        int r219 = r128;
    L406:
        if (r212 == true) goto L408;
        if (r116 == true) goto L408;
    L432:
        r9 = r219 + 1;
        r12 = 2;
        r8 = r36;
        r14 = r314;
        r15 = r315;
    L408:
        if (r115 == null) goto L432;
        if (r115 == r127) goto L432;
        a2.d[] r88 = r115.P;
        a2.d r89 = r88[r16];
        if (r127 != null) goto L413;
        a2.e r90 = r115;
    L414:
        int r91 = r16 + 1;
        a2.d[] r92 = r90.P;
        a2.d r93 = r92[r91];
        a2.d r94 = r89.f163f;
        if (r94 == null) goto L417;
        y1.g r95 = r94.f166i;
    L418:
        a2.d r96 = r93.f163f;
        if (r96 == null) goto L421;
        y1.g r97 = r96.f166i;
    L422:
        if (r114 == r90) goto L427;
        a2.d r98 = r114.P[r91].f163f;
        if (r98 == null) goto L426;
        r110 = r98.f166i;
    L426:
        r97 = r110;
    L427:
        if (r115 != r90) goto L429;
        r93 = r88[r91];
    L429:
        if (r95 == null) goto L432;
        if (r97 == null) goto L432;
        int r99 = r89.e();
        int r100 = r92[r91].e();
        r37.b(r89.f166i, r95, r99, 0.5f, r97, r93.f166i, r100, 5);
        goto L432
    L421:
        r97 = null;
        goto L422
    L417:
        r95 = null;
        goto L418
    L413:
        r90 = r127;
        goto L414
    L278:
        r86 = r216.f174d0;
    L280:
        r127 = r42;
        r128 = r210;
        goto L281
    L268:
        r84 = null;
        goto L269
    L264:
        r82 = null;
    L260:
        r127 = r42;
        r128 = r210;
        if (r212 == false) goto L343;
        if (r115 == null) goto L343;
        int r101 = r218.f150j;
        if (r101 > 0) goto L287;
    L289:
        boolean r220 = false;
    L290:
        a2.e r102 = r115;
        a2.e r103 = r102;
    L291:
        if (r103 == null) goto L281;
        a2.e r104 = r103.f190l0[r39];
    L293:
        if (r104 == null) goto L298;
        if (r104.f178f0 != 8) goto L298;
        r104 = r104.f190l0[r39];
    L298:
        if (r104 != null) goto L302;
        if (r103 == r127) goto L302;
    L301:
        a2.e r221 = r104;
    L339:
        if (r103.f178f0 == 8) goto L341;
        r102 = r103;
    L342:
        r103 = r221;
        goto L291
    L341:
        r102 = r102;
    L302:
        a2.d[] r105 = r103.P;
        a2.d r106 = r105[r16];
        y1.g r107 = r106.f166i;
        a2.d r108 = r106.f163f;
        if (r108 == null) goto L305;
        y1.g r109 = r108.f166i;
    L306:
        if (r102 == r103) goto L309;
        a2.d r129 = r102.P[r16 + 1];
    L308:
        r109 = r129.f166i;
    L314:
        int r130 = r106.e();
        int r131 = r16 + 1;
        int r222 = r105[r131].e();
        if (r104 == null) goto L318;
        a2.d r132 = r104.P[r16];
    L317:
        y1.g r133 = r132.f166i;
    L322:
        y1.g r134 = r105[r131].f166i;
        if (r132 == null) goto L325;
        r222 = r132.e() + r222;
    L325:
        int r135 = r102.P[r131].e() + r130;
        if (r107 == null) goto L301;
        if (r109 == null) goto L301;
        if (r133 == null) goto L301;
        if (r134 == null) goto L301;
        if (r103 != r115) goto L332;
        r135 = r115.P[r16].e();
    L332:
        if (r103 != r127) goto L334;
        r222 = r127.P[r131].e();
    L334:
        if (r220 == false) goto L336;
        int r223 = 8;
    L337:
        int r136 = r222;
        r221 = r104;
        r37.b(r107, r109, r135, 0.5f, r133, r134, r136, r223);
        goto L339
    L336:
        r223 = 5;
        goto L337
    L318:
        r132 = r114.P[r131].f163f;
        if (r132 != null) goto L317;
        r133 = null;
        goto L322
    L309:
        if (r103 != r115) goto L314;
        r129 = r313.P[r16].f163f;
        if (r129 != null) goto L308;
        r109 = null;
        goto L314
    L305:
        r109 = null;
        goto L306
    L287:
        if (r218.f149i != r101) goto L289;
        r220 = true;
    L343:
        int r137 = 8;
        if (r116 == false) goto L281;
        if (r115 == null) goto L281;
        int r138 = r218.f150j;
        if (r138 > 0) goto L349;
    L351:
        boolean r224 = false;
    L352:
        a2.e r139 = r115;
        a2.e r140 = r139;
    L353:
        if (r140 == null) goto L396;
        a2.e r141 = r140.f190l0[r39];
    L355:
        if (r141 == null) goto L359;
        if (r141.f178f0 != r137) goto L359;
        r141 = r141.f190l0[r39];
    L359:
        if (r140 == r115) goto L390;
        if (r140 == r127) goto L390;
        if (r141 == null) goto L390;
        if (r141 != r127) goto L364;
        a2.e r142 = null;
    L365:
        a2.d[] r143 = r140.P;
        a2.d r144 = r143[r16];
        y1.g r145 = r144.f166i;
        int r146 = r16 + 1;
        y1.g r147 = r139.P[r146].f166i;
        int r148 = r144.e();
        int r149 = r143[r146].e();
        if (r142 == null) goto L371;
        a2.d r150 = r142.P[r16];
        y1.g r151 = r150.f166i;
        a2.e r225 = r142;
        a2.d r152 = r150.f163f;
        if (r152 == null) goto L370;
        y1.g r153 = r152.f166i;
    L376:
        if (r150 == null) goto L378;
        int r226 = r150.e() + r149;
    L379:
        int r154 = r139.P[r146].e() + r148;
        if (r224 == false) goto L382;
        int r227 = 8;
    L383:
        if (r145 == null) goto L388;
        if (r147 == null) goto L388;
        if (r151 == null) goto L388;
        if (r153 == null) goto L388;
        int r155 = 8;
        r37.b(r145, r147, r154, 0.5f, r151, r153, r226, r227);
    L389:
        r141 = r225;
    L392:
        if (r140.f178f0 == r155) goto L394;
        r139 = r140;
    L395:
        r140 = r141;
        r128 = r128;
        r137 = 8;
        goto L353
    L394:
        r139 = r139;
    L388:
        r155 = 8;
        goto L389
    L382:
        r227 = 4;
        goto L383
    L378:
        r226 = r149;
        goto L379
    L370:
        r153 = null;
        goto L376
    L371:
        r225 = r142;
        a2.d r156 = r127.P[r16];
        if (r156 == null) goto L374;
        r151 = r156.f166i;
    L375:
        r153 = r143[r146].f166i;
        r150 = r156;
        goto L376
    L374:
        r151 = null;
        goto L375
    L364:
        r142 = r141;
    L390:
        r139 = r139;
        r128 = r128;
        r155 = 8;
        goto L392
    L396:
        r219 = r128;
        a2.d r157 = r115.P[r16];
        a2.d r158 = r313.P[r16].f163f;
        int r159 = r16 + 1;
        a2.d r160 = r127.P[r159];
        a2.d r161 = r114.P[r159].f163f;
        if (r158 == null) goto L400;
        if (r115 == r127) goto L401;
        r37.e(r157.f166i, r158.f166i, r157.e(), 5);
        goto L400
    L401:
        if (r161 == null) goto L400;
        int r162 = 5;
        r37.b(r157.f166i, r158.f166i, r157.e(), 0.5f, r160.f166i, r161.f166i, r160.e(), 5);
    L403:
        if (r161 == null) goto L406;
        if (r115 == r127) goto L406;
        r37.e(r160.f166i, r161.f166i, -r160.e(), r162);
    L400:
        r162 = 5;
        goto L403
    L349:
        if (r218.f149i != r138) goto L351;
        r224 = true;
        goto L352
    L118:
        r47 = false;
        goto L119
    L115:
        r116 = false;
        goto L116
    L112:
        r211 = false;
        goto L113
    L121:
        int r163 = r43.f184i0;
        if (r163 != 0) goto L124;
        boolean r164 = true;
    L125:
        if (r163 != 1) goto L127;
        boolean r165 = true;
    L128:
        if (r163 != 2) goto L130;
        r47 = true;
    L131:
        r212 = r164;
        r116 = r165;
        goto L120
    L130:
        r47 = false;
        goto L131
    L127:
        r165 = false;
        goto L128
    L124:
        r164 = false;
        goto L125
    L107:
        r45 = false;
        goto L108
    L101:
        if (r38.contains(r13) == true) goto L104;
        r314 = r14;
        r315 = r15;
        r219 = r210;
        goto L432
    L92:
        if (r10.f154n == false) goto L94;
        r41 = true;
        goto L95
    L86:
        if (r10.f153m == false) goto L88;
        r10.f145e = r111;
        goto L90
    L97:
        r210 = r9;
        goto L98
    L433:
        return;
    L5:
        r14 = r8.f216z0;
        r15 = r8.A0;
        r16 = 2;
        goto L6
    }

    public static final void f0(s2.k r10, i1.k r11) {
        a2.a.v(a6.b.w(r11.g(), i1.n.f5201g));
        i1.k r8 = r11.h();
        if (r8 != null) goto L6;
        return;
    L6:
        if (a6.b.w(r8.g(), i1.n.f5199e) == null) goto L35;
        a2.a.v(a6.b.w(r8.g(), i1.n.f5200f));
        if (r11.g().b(i1.n.f5215u) == true) goto L10;
        return;
    L10:
        ArrayList r9 = new ArrayList();
        int r12 = 0;
        List r13 = r8.f(false, true);
        int r14 = r13.size();
        int r15 = 0;
        int r16 = 0;
    L11:
        if (r15 >= r14) goto L19;
        i1.k r17 = (i1.k) r13.get(r15);
        if (r17.g().b(i1.n.f5215u) == false) goto L17;
        r9.add(r17);
        if (r17.f5182c.L >= r11.f5182c.L) goto L17;
        r16 = r16 + 1;
    L17:
        r15 = r15 + 1;
        goto L11
    L19:
        if ((!r9.isEmpty()) == false) goto L36;
        boolean r18 = i(r9);
        if (r18 == false) goto L23;
        int r19 = 0;
    L24:
        if (r18 == false) goto L26;
        r12 = r16;
    L26:
        i1.f r110 = r11.g();
        i1.q r20 = i1.n.f5215u;
        r110.getClass();
        v4.d.m(r20, "key");
        Object r111 = r110.f5172s.get(r20);
        if (r111 != null) goto L29;
        r111 = Boolean.FALSE;
    L29:
        r10.k(s2.j.a(r19, 1, r12, 1, ((Boolean) r111).booleanValue()));
        return;
    L23:
        r19 = r16;
        goto L24
    L36:
        return;
    }

    public static x1.k g(d0 r8) {
        x1.i r9 = new x1.i();
        r9.f10570c = new x1.l();
        x1.k r10 = new x1.k(r9);
        r9.f10569b = r10;
        r9.f10568a = o3.a.class;
        r8.Q(false, true, new r.p(r9, 22, r8));     // Catch: Exception -> L5
        r9.f10568a = "Deferred.asListenableFuture";     // Catch: Exception -> L5
    L7:
        return r10;
    L5:
        e = move-exception;
        r10.f10573t.j(e);
        goto L7
    }

    public static final void g0(Spannable r8, long r9, int r10, int r11) {
        if (r9 == s0.r.f8402g) goto L6;
        k0(r8, new ForegroundColorSpan(androidx.compose.ui.graphics.a.l(r9)), r10, r11);
        return;
    }

    public static final Bundle h(y6.e... r9) {
        Bundle r8 = new Bundle(r9.length);
        int r10 = r9.length;
        int r11 = 0;
    L3:
        if (r11 >= r10) goto L95;
        y6.e r12 = r9[r11];
        String r13 = (String) r12.f10885s;
        Object r14 = r12.f10886t;
        if (r14 != null) goto L8;
        r8.putString(r13, null);
    L92:
        r11 = r11 + 1;
        goto L3
    L8:
        if ((r14 instanceof Boolean) == false) goto L11;
        r8.putBoolean(r13, ((Boolean) r14).booleanValue());
        goto L92
    L11:
        if ((r14 instanceof Byte) == false) goto L14;
        r8.putByte(r13, ((Number) r14).byteValue());
        goto L92
    L14:
        if ((r14 instanceof Character) == false) goto L17;
        r8.putChar(r13, ((Character) r14).charValue());
        goto L92
    L17:
        if ((r14 instanceof Double) == false) goto L20;
        r8.putDouble(r13, ((Number) r14).doubleValue());
        goto L92
    L20:
        if ((r14 instanceof Float) == false) goto L23;
        r8.putFloat(r13, ((Number) r14).floatValue());
        goto L92
    L23:
        if ((r14 instanceof Integer) == false) goto L26;
        r8.putInt(r13, ((Number) r14).intValue());
        goto L92
    L26:
        if ((r14 instanceof Long) == false) goto L29;
        r8.putLong(r13, ((Number) r14).longValue());
        goto L92
    L29:
        if ((r14 instanceof Short) == false) goto L32;
        r8.putShort(r13, ((Number) r14).shortValue());
        goto L92
    L32:
        if ((r14 instanceof Bundle) == false) goto L35;
        r8.putBundle(r13, (Bundle) r14);
        goto L92
    L35:
        if ((r14 instanceof CharSequence) == false) goto L38;
        r8.putCharSequence(r13, (CharSequence) r14);
        goto L92
    L38:
        if ((r14 instanceof Parcelable) == false) goto L41;
        r8.putParcelable(r13, (Parcelable) r14);
        goto L92
    L41:
        if ((r14 instanceof boolean[]) == false) goto L44;
        r8.putBooleanArray(r13, (boolean[]) r14);
        goto L92
    L44:
        if ((r14 instanceof byte[]) == false) goto L47;
        r8.putByteArray(r13, (byte[]) r14);
        goto L92
    L47:
        if ((r14 instanceof char[]) == false) goto L50;
        r8.putCharArray(r13, (char[]) r14);
        goto L92
    L50:
        if ((r14 instanceof double[]) == false) goto L53;
        r8.putDoubleArray(r13, (double[]) r14);
        goto L92
    L53:
        if ((r14 instanceof float[]) == false) goto L56;
        r8.putFloatArray(r13, (float[]) r14);
        goto L92
    L56:
        if ((r14 instanceof int[]) == false) goto L59;
        r8.putIntArray(r13, (int[]) r14);
        goto L92
    L59:
        if ((r14 instanceof long[]) == false) goto L62;
        r8.putLongArray(r13, (long[]) r14);
        goto L92
    L62:
        if ((r14 instanceof short[]) == false) goto L65;
        r8.putShortArray(r13, (short[]) r14);
        goto L92
    L65:
        if ((r14 instanceof Object[]) == false) goto L81;
        Class<?> r15 = r14.getClass().getComponentType();
        v4.d.j(r15);
        if (Parcelable.class.isAssignableFrom(r15) == false) goto L70;
        r8.putParcelableArray(r13, (Parcelable[]) r14);
        goto L92
    L70:
        if (String.class.isAssignableFrom(r15) == false) goto L73;
        r8.putStringArray(r13, (String[]) r14);
        goto L92
    L73:
        if (CharSequence.class.isAssignableFrom(r15) == false) goto L76;
        r8.putCharSequenceArray(r13, (CharSequence[]) r14);
        goto L92
    L76:
        if (Serializable.class.isAssignableFrom(r15) == false) goto L79;
    L77:
        r8.putSerializable(r13, (Serializable) r14);
        goto L92
    L79:
        throw new IllegalArgumentException("Illegal value array type " + r15.getCanonicalName() + " for key \"" + r13 + '\"');
    L81:
        if ((r14 instanceof Serializable) == true) goto L77;
        if ((r14 instanceof IBinder) == false) goto L87;
        n2.a.a(r8, r13, (IBinder) r14);
        goto L92
    L87:
        if ((r14 instanceof Size) == false) goto L90;
        n2.b.a(r8, r13, (Size) r14);
        goto L92
    L90:
        if ((r14 instanceof SizeF) == false) goto L94;
        n2.b.b(r8, r13, (SizeF) r14);
        goto L92
    L94:
        throw new IllegalArgumentException("Illegal value type " + r14.getClass().getCanonicalName() + " for key \"" + r13 + '\"');
    L95:
        return r8;
    }

    public static final void h0(Spannable r8, long r9, w1.b r10, int r11, int r12) {
        v4.d.m(r10, "density");
        long r13 = w1.j.b(r9);
        if (w1.k.a(r13, 4294967296L) == false) goto L6;
        k0(r8, new AbsoluteSizeSpan(i8.d.X(r10.s(r9)), false), r11, r12);
        return;
    L6:
        if (w1.k.a(r13, 8589934592L) == false) goto L10;
        k0(r8, new RelativeSizeSpan(w1.j.c(r9)), r11, r12);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [z6.q] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v1 */
    public static final boolean i(ArrayList r11) {
        if (r11.size() >= 2) goto L6;
        return true;
    L6:
        if (r11.size() != 0) goto L8;
    L13:
        ?? r8 = z6.q.f11103s;
    L15:
        if (((Collection) r8).size() != 1) goto L19;
        Object r12 = o.E0(r8);
    L17:
        long r9 = ((r0.c) r12).f7787a;
        float r13 = r0.c.c(r9);
        if (r0.c.d(r9) < r13) goto L35;
        return false;
    L35:
        return true;
    L19:
        if (r8.isEmpty() == true) goto L32;
        r12 = o.E0(r8);
        int r10 = v4.d.K(r8);
        if (1 > r10) goto L17;
        int r14 = 1;
    L23:
        long r15 = ((r0.c) r8.get(r14)).f7787a;
        r12 = new r0.c(r0.c.f(((r0.c) r12).f7787a, r15));
        if (r14 == r10) goto L17;
        r14 = r14 + 1;
        goto L23
    L32:
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    L8:
        if (r11.size() == 1) goto L13;
        r8 = new ArrayList();
        Object r16 = r11.get(0);
        int r17 = v4.d.K(r11);
        int r18 = 0;
    L11:
        if (r18 >= r17) goto L15;
        r18 = r18 + 1;
        Object r19 = r11.get(r18);
        i1.k r20 = (i1.k) r19;
        i1.k r21 = (i1.k) r16;
        r8.add(new r0.c(s7.z.f(Math.abs(r0.c.c(r21.d().a()) - r0.c.c(r20.d().a())), Math.abs(r0.c.d(r21.d().a()) - r0.c.d(r20.d().a())))));
        r16 = r19;
        goto L11
    }

    public static boolean i0(Drawable r8, int r9) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return l2.c.b(r8, r9);
    L7:
        if (f8491d == false) goto L22;
    L13:
        Method r10 = f8490c;
        if (r10 != null) goto L20;
    L19:
        return false;
    L20:
        r10.invoke(r8, new Object[]{Integer.valueOf(r9)});     // Catch: Exception -> L17
        return true;
    L17:
        e = move-exception;
        Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e);
        f8490c = null;
        goto L19
    L22:
        Method r11 = Drawable.class.getDeclaredMethod("setLayoutDirection", new Class[]{Integer.TYPE});     // Catch: NoSuchMethodException -> L10
        f8490c = r11;     // Catch: NoSuchMethodException -> L10
        r11.setAccessible(true);     // Catch: NoSuchMethodException -> L10
    L12:
        f8491d = true;
    L10:
        e = move-exception;
        Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e);
        goto L12
    }

    public static final boolean j(q r8) {
        v4.d.m(r8, "<this>");
        if (r8.f2220g == false) goto L5;
    L7:
        return false;
    L5:
        if (r8.f2217d == false) goto L7;
        return true;
    }

    public static final void j0(Spannable r8, r1.d r9, int r10, int r11) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (Build.VERSION.SDK_INT < 24) goto L7;
        Object r12 = t1.a.f8786a.a(r9);
    L11:
        k0(r8, r12, r10, r11);
        return;
    L7:
        if (r9.f7810s.isEmpty() == false) goto L9;
        r1.c r13 = r1.f.f7812a.a().b();
    L10:
        r12 = new LocaleSpan(a6.b.K(r13));
        goto L11
    L9:
        r13 = r9.b();
        goto L10
    }

    public static final boolean k(q r8) {
        v4.d.m(r8, "<this>");
        if (r8.f2220g == true) goto L5;
    L7:
        return false;
    L5:
        if (r8.f2217d == true) goto L7;
        return true;
    }

    public static final void k0(Spannable r8, Object r9, int r10, int r11) {
        v4.d.m(r8, "<this>");
        v4.d.m(r9, "span");
        r8.setSpan(r9, r10, r11, 33);
    }

    public static void l(String r8, boolean r9) {
        if (r9 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r8);
    }

    public static void l0(Drawable r8, int r9) {
        l2.b.g(r8, r9);
    }

    public static void m(int r8) {
        if (r8 < 0) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void m0(Drawable r8, ColorStateList r9) {
        l2.b.h(r8, r9);
    }

    public static void n(Object r8, String r9) {
        if (r8 == null) goto L5;
        return;
    L5:
        throw new NullPointerException(r9);
    }

    public static void n0(Drawable r8, PorterDuff.Mode r9) {
        l2.b.i(r8, r9);
    }

    public static int o(Context r8, String r9) {
        int r10 = Process.myPid();
        int r11 = Process.myUid();
        String r12 = r8.getPackageName();
        if (r8.checkPermission(r9, r10, r11) == (-1)) goto L39;
        int r13 = Build.VERSION.SDK_INT;
        if (r13 < 23) goto L8;
        String r14 = h2.j.d(r9);
    L10:
        if (r14 != null) goto L12;
    L11:
        return 0;
    L12:
        if (r12 != null) goto L19;
        String[] r15 = r8.getPackageManager().getPackagesForUid(r11);
        if (r15 != null) goto L16;
        return -1;
    L16:
        if (r15.length <= 0) goto L40;
        r12 = r15[0];
        goto L19
    L40:
        return -1;
    L19:
        int r16 = Process.myUid();
        String r17 = r8.getPackageName();
        if (r16 == r11) goto L22;
    L31:
        if (r13 < 23) goto L36;
        int r18 = h2.j.c((AppOpsManager) h2.j.a(r8, AppOpsManager.class), r14, r12);
    L33:
        if (r18 == 0) goto L11;
    L36:
        return -2;
    L22:
        if (q2.b.a(r17, r12) == false) goto L31;
        if (r13 < 29) goto L29;
        AppOpsManager r19 = h2.k.c(r8);
        r18 = h2.k.a(r19, r14, Binder.getCallingUid(), r12);
        if (r18 != 0) goto L33;
        r18 = h2.k.a(r19, r14, r11, h2.k.b(r8));
        goto L33
    L29:
        if (r13 < 23) goto L36;
        r18 = h2.j.c((AppOpsManager) h2.j.a(r8, AppOpsManager.class), r14, r12);
        goto L33
    L8:
        r14 = null;
        goto L10
    L39:
        return -1;
    }

    public static void o0(Parcel r8, int r9) {
        int r10 = b0(r8, r9);
        r8.setDataPosition(r8.dataPosition() + r10);
    }

    public static int p0(Context r8, int r9) {
        TypedArray r10 = r8.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{r9});
        int r11 = r10.getResourceId(0, -1);
        r10.recycle();
        return r11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void q(Drawable r8) {
        int r9 = Build.VERSION.SDK_INT;
        r8.clearColorFilter();
        if (r9 < 23) goto L6;
        return;
    L6:
        if ((r8 instanceof InsetDrawable) == false) goto L9;
        q(l2.a.c((InsetDrawable) r8));
        return;
    L9:
        if ((r8 instanceof l2.f) == false) goto L12;
        q(((l2.g) ((l2.f) r8)).f6325x);
        return;
    L12:
        if ((r8 instanceof DrawableContainer) == false) goto L26;
        DrawableContainer.DrawableContainerState r10 = (DrawableContainer.DrawableContainerState) ((DrawableContainer) r8).getConstantState();
        if (r10 == null) goto L27;
        int r11 = r10.getChildCount();
        int r12 = 0;
    L16:
        if (r12 >= r11) goto L29;
        Drawable r13 = l2.a.b(r10, r12);
        if (r13 == null) goto L20;
        q(r13);
    L20:
        r12 = r12 + 1;
        goto L16
    L29:
        return;
    L27:
        return;
    }

    public static boolean q0(int r8, Context r9, String r10) {
        h.a r11 = q4.b.a(r9);
        r11.getClass();
        AppOpsManager r12 = (AppOpsManager) r11.f4718a.getSystemService("appops");     // Catch: SecurityException -> L8
        if (r12 == null) goto L7;
        r12.checkPackage(r8, r10);     // Catch: SecurityException -> L8
        return true;
    L7:
        throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");     // Catch: SecurityException -> L8
    L8:
        return false;
    }

    public static Bundle r(Parcel r8, int r9) {
        int r10 = b0(r8, r9);
        int r11 = r8.dataPosition();
        if (r10 != 0) goto L6;
        return null;
    L6:
        Bundle r12 = r8.readBundle();
        r8.setDataPosition(r11 + r10);
        return r12;
    }

    public static int r0(Parcel r8) {
        int r9 = r8.readInt();
        int r10 = b0(r8, r9);
        char r11 = (char) r9;
        int r12 = r8.dataPosition();
        if (r11 != 20293) goto L12;
        int r13 = r10 + r12;
        if (r13 < r12) goto L10;
        if (r13 > r8.dataSize()) goto L10;
        return r13;
    L10:
        throw new n4.b(a2.a.m("Size read is invalid start=", r12, " end=", r13), r8);
    L12:
        throw new n4.b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(r9))), r8);
    }

    public static Parcelable s(Parcel r8, int r9, Parcelable.Creator r10) {
        int r11 = b0(r8, r9);
        int r12 = r8.dataPosition();
        if (r11 != 0) goto L6;
        return null;
    L6:
        Parcelable r13 = (Parcelable) r10.createFromParcel(r8);
        r8.setDataPosition(r12 + r11);
        return r13;
    }

    public static Drawable s0(Drawable r8) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        return r8;
    L6:
        if ((r8 instanceof l2.e) == true) goto L9;
        l2.h r9 = new l2.h(r8);
        l2.h.e();
        return r9;
    L9:
        return r8;
    }

    public static String t(Parcel r8, int r9) {
        int r10 = b0(r8, r9);
        int r11 = r8.dataPosition();
        if (r10 != 0) goto L6;
        return null;
    L6:
        String r12 = r8.readString();
        r8.setDataPosition(r11 + r10);
        return r12;
    }

    public static int t0(int r8) {
        int[] r9 = {1, 2, 3};
        int r10 = 0;
    L3:
        if (r10 >= 3) goto L11;
        int r11 = r9[r10];
        int r12 = r11 - 1;
        if (r11 == 0) goto L10;
        if (r12 == r8) goto L7;
        r10 = r10 + 1;
        goto L3
    L7:
        return r11;
    L10:
        throw null;
    L11:
        return 1;
    }

    public static Object[] u(Parcel r8, int r9, Parcelable.Creator r10) {
        int r11 = b0(r8, r9);
        int r12 = r8.dataPosition();
        if (r11 != 0) goto L6;
        return null;
    L6:
        Object[] r13 = r8.createTypedArray(r10);
        r8.setDataPosition(r12 + r11);
        return r13;
    }

    public static synchronized ClassLoader u0() {
        monitor-enter(h.class);
    L48:
        th = move-exception;
        throw th;
    L5:
        if (f8488a != null) goto L64;
        Thread r8 = f8489b;     // Catch: Throwable -> L48
        ClassLoader r9 = null;
        if (r8 != null) goto L52;
        ThreadGroup r10 = Looper.getMainLooper().getThread().getThreadGroup();     // Catch: Throwable -> L48
        if (r10 != null) goto L12;
        r8 = null;
    L45:
        f8489b = r8;     // Catch: Throwable -> L48
        if (r8 != null) goto L52;
    L60:
        f8488a = r9;     // Catch: Throwable -> L48
        goto L64
    L12:
        monitor-enter(Void.class);     // Catch: Throwable -> L48
        int r11 = r10.activeGroupCount();     // Catch: Throwable -> L19 SecurityException -> L21
        ThreadGroup[] r12 = new ThreadGroup[r11];     // Catch: Throwable -> L19 SecurityException -> L21
        r10.enumerate(r12);     // Catch: Throwable -> L19 SecurityException -> L21
        int r13 = 0;
        int r14 = 0;
    L14:
        if (r14 >= r11) goto L23;
        ThreadGroup r15 = r12[r14];     // Catch: Throwable -> L19 SecurityException -> L21
        if ("dynamiteLoader".equals(r15.getName()) == true) goto L24;
        r14 = r14 + 1;     // Catch: Throwable -> L19 SecurityException -> L21
    L24:
        if (r15 != null) goto L26;
        r15 = new ThreadGroup(r10, "dynamiteLoader");     // Catch: Throwable -> L19 SecurityException -> L21
    L26:
        int r16 = r15.activeCount();     // Catch: Throwable -> L19 SecurityException -> L21
        Thread[] r17 = new Thread[r16];     // Catch: Throwable -> L19 SecurityException -> L21
        r15.enumerate(r17);     // Catch: Throwable -> L19 SecurityException -> L21
    L27:
        if (r13 >= r16) goto L32;
        Thread r18 = r17[r13];     // Catch: Throwable -> L19 SecurityException -> L21
        if ("GmsDynamite".equals(r18.getName()) == true) goto L33;
        r13 = r13 + 1;
    L33:
        if (r18 == null) goto L77;
    L43:
        monitor-exit(Void.class);     // Catch: Throwable -> L19
        r8 = r18;
        goto L45
    L77:
        g r19 = new g(r15);     // Catch: Throwable -> L19 SecurityException -> L39
        r19.setContextClassLoader(null);     // Catch: Throwable -> L19 SecurityException -> L37
        r19.start();     // Catch: Throwable -> L19 SecurityException -> L37
        r18 = r19;
    L37:
        SecurityException e9 = e;
        r18 = r19;
    L42:
        Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e9.getMessage());     // Catch: Throwable -> L19
    L39:
        e = move-exception;
        e9 = e;
        goto L42
    L32:
        r18 = null;
        goto L33
    L23:
        r15 = null;
    L21:
        e = move-exception;
        e9 = e;
        r18 = null;
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L48
    L52:
        monitor-enter(r8);     // Catch: Throwable -> L48
        r9 = f8489b.getContextClassLoader();     // Catch: Throwable -> L55 SecurityException -> L57
    L59:
        monitor-exit(r8);     // Catch: Throwable -> L55
    L55:
        th = move-exception;
        throw th;     // Catch: Throwable -> L48
    L57:
        e = move-exception;
        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e.getMessage());     // Catch: Throwable -> L55
    L64:
        ClassLoader r20 = f8488a;     // Catch: Throwable -> L48
        monitor-exit(h.class);
        return r20;
    }

    public static boolean v(File r8) {
        if (r8.isDirectory() == false) goto L16;
        File[] r9 = r8.listFiles();
        if (r9 != null) goto L7;
        return false;
    L7:
        int r10 = r9.length;
        int r11 = 0;
        boolean r12 = true;
    L8:
        if (r11 >= r10) goto L15;
        if (v(r9[r11]) == false) goto L13;
        if (r12 == false) goto L13;
        r12 = true;
    L14:
        r11 = r11 + 1;
    L13:
        r12 = false;
        goto L14
    L15:
        return r12;
    L16:
        r8.delete();
        return true;
    }

    public static HashSet v0(SQLiteDatabase r8, String r9) {
        HashSet r10 = new HashSet();
        Cursor r11 = r8.rawQuery("SELECT * FROM " + r9 + " LIMIT 0", null);
        Collections.addAll(r10, r11.getColumnNames());     // Catch: Throwable -> L6
        r11.close();
        return r10;
    L6:
        th = move-exception;
        r11.close();
        throw th;
    }

    public static void w(Parcel r8, int r9) {
        if (r8.dataPosition() != r9) goto L6;
        return;
    L6:
        throw new n4.b(a2.a.k("Overread allowed size end=", r9), r8);
    }

    public static void w0(Parcel r8, int r9, int r10) {
        if (r9 != r10) goto L4;
        return;
    L4:
        String r11 = Integer.toHexString(r9);
        StringBuilder r12 = new StringBuilder("Expected size ");
        r12.append(r10);
        r12.append(" got ");
        r12.append(r9);
        r12.append(" (0x");
        throw new n4.b(a2.a.q(r12, r11, ")"), r8);
    }

    public static final boolean x(int r8, int r9) {
        if (r8 != r9) goto L4;
        return true;
    L4:
        return false;
    }

    public static void x0(p4 r8, SQLiteDatabase r9) {
        monitor-enter(n0.class);
        monitor-exit(n0.class);
        String r10 = r9.getPath();
        int r11 = m0.f3023a;
        File r12 = new File(r10);
        boolean r13 = r12.setReadable(false, false);
        r4 r14 = r8.f10085i;
        if (r13 == true) goto L9;
        r14.d("Failed to turn off database read permission");
    L9:
        if (r12.setWritable(false, false) == true) goto L12;
        r14.d("Failed to turn off database write permission");
    L12:
        if (r12.setReadable(true, true) == true) goto L15;
        r14.d("Failed to turn on database read permission for owner");
    L15:
        if (r12.setWritable(true, true) == true) goto L18;
        r14.d("Failed to turn on database write permission for owner");
        return;
    }

    public static final boolean y(int r8, int r9) {
        if (r8 != r9) goto L4;
        return true;
    L4:
        return false;
    }

    public static void y0(p4 r16, SQLiteDatabase r17, String r18, String r19, String r20, String[] r21) {
        r4 r13 = r16.f10085i;
        int r14 = 0;
        Cursor r15 = null;
        r15 = r17.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{r18}, null, null, null);     // Catch: Throwable -> L7 SQLiteException -> L9
        boolean r8 = r15.moveToFirst();     // Catch: Throwable -> L7 SQLiteException -> L9
        r15.close();
        if (r8 == true) goto L41;
    L6:
        r17.execSQL(r19);
    L41:
        HashSet r9 = v0(r17, r18);     // Catch: SQLiteException -> L21
        String[] r10 = r20.split(",");     // Catch: SQLiteException -> L21
        int r11 = r10.length;     // Catch: SQLiteException -> L21
        int r12 = 0;
    L15:
        if (r12 >= r11) goto L23;
        String r22 = r10[r12];     // Catch: SQLiteException -> L21
        if (r9.remove(r22) == false) goto L20;
        r12 = r12 + 1;     // Catch: SQLiteException -> L21
        goto L15
    L20:
        throw new SQLiteException("Table " + r18 + " is missing required column: " + r22);     // Catch: SQLiteException -> L21
    L23:
        if (r21 == null) goto L31;
    L25:
        if (r14 >= r21.length) goto L31;
        if (r9.remove(r21[r14]) == true) goto L29;
        r17.execSQL(r21[r14 + 1]);     // Catch: SQLiteException -> L21
    L29:
        r14 = r14 + 2;     // Catch: SQLiteException -> L21
    L31:
        if (r9.isEmpty() == true) goto L48;
        r13.b(r18, TextUtils.join(", ", r9), "Table has extra columns. table, columns");     // Catch: SQLiteException -> L21
        return;
    L48:
        return;
    L21:
        e = move-exception;
        r16.f10082f.c(r18, "Failed to verify columns on table that was just created");
        throw e;
    L7:
        th = move-exception;
        if (r15 == null) goto L38;
        r15.close();
    L38:
        throw th;
    L9:
        e = move-exception;
        r13.b(r18, e, "Error querying for table");     // Catch: Throwable -> L7
        if (r15 == null) goto L6;
        r15.close();
        goto L6
    }

    public static final i0 z(i0 r8, i1.j r9) {
        v4.d.m(r8, "<this>");
    L3:
        r8 = r8.k();
        if (r8 == null) goto L8;
        if (((Boolean) r9.invoke(r8)).booleanValue() == false) goto L3;
        return r8;
    L8:
        return null;
    }

    public static int z0(int r8) {
        int[] r9 = {1, 2, 3, 4, 5, 6};
        int r10 = 0;
    L3:
        if (r10 >= 6) goto L11;
        int r11 = r9[r10];
        int r12 = r11 - 1;
        if (r11 == 0) goto L10;
        if (r12 == r8) goto L7;
        r10 = r10 + 1;
        goto L3
    L7:
        return r11;
    L10:
        throw null;
    L11:
        return 1;
    }

    public abstract List p(String r8, List r9);
}
