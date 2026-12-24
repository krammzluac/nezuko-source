/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a2.a
 *  a2.f
 *  a6.b
 *  a8.t
 *  android.app.AppOpsManager
 *  android.content.Context
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.content.res.ColorStateList
 *  android.content.res.Resources
 *  android.content.res.Resources$Theme
 *  android.content.res.TypedArray
 *  android.content.res.XmlResourceParser
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.database.sqlite.SQLiteException
 *  android.graphics.Paint
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.DrawableContainer
 *  android.graphics.drawable.DrawableContainer$DrawableContainerState
 *  android.graphics.drawable.InsetDrawable
 *  android.os.Binder
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.IBinder
 *  android.os.Looper
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  android.os.Process
 *  android.text.Layout
 *  android.text.Spannable
 *  android.text.TextUtils
 *  android.text.style.AbsoluteSizeSpan
 *  android.text.style.ForegroundColorSpan
 *  android.text.style.LocaleSpan
 *  android.text.style.RelativeSizeSpan
 *  android.util.AttributeSet
 *  android.util.Log
 *  android.util.Size
 *  android.util.SizeF
 *  android.util.TypedValue
 *  android.view.View
 *  android.view.accessibility.AccessibilityNodeInfo$CollectionInfo
 *  android.widget.CompoundButton
 *  androidx.compose.ui.graphics.a
 *  b1.q
 *  com.google.android.gms.internal.measurement.m0
 *  d0.b
 *  g1.i0
 *  g1.q1
 *  h2.j
 *  h2.k
 *  i1.f
 *  i1.j
 *  i1.k
 *  i1.n
 *  i1.q
 *  i7.c
 *  i8.d
 *  k1.f
 *  k1.y
 *  k1.z
 *  k4.f
 *  k4.g
 *  l1.r
 *  l1.t
 *  l2.a
 *  l2.b
 *  l2.c
 *  l2.e
 *  l2.f
 *  l2.g
 *  l2.h
 *  n1.d
 *  n2.a
 *  n2.b
 *  n4.b
 *  o3.a
 *  org.xmlpull.v1.XmlPullParser
 *  q2.b
 *  q4.b
 *  r.p
 *  r0.c
 *  r0.f
 *  r1.c
 *  r1.d
 *  r1.f
 *  r7.i
 *  s0.r
 *  s2.j
 *  s2.k
 *  s4.g
 *  s7.d0
 *  t1.a
 *  t3.e
 *  v2.d
 *  v4.d
 *  w0.e
 *  w1.b
 *  w1.c
 *  w1.e
 *  w1.f
 *  w1.j
 *  w1.k
 *  w4.p4
 *  w4.r4
 *  x1.i
 *  x1.k
 *  y1.c
 *  y1.d
 *  y1.g
 *  y6.e
 *  z6.o
 *  z6.q
 */
package s4;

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
import com.google.android.gms.internal.measurement.m0;
import g1.i0;
import g1.q1;
import i1.n;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import k1.y;
import l1.r;
import l1.t;
import org.xmlpull.v1.XmlPullParser;
import q4.b;
import r.p;
import s4.g;
import s7.d0;
import s7.z;
import t1.a;
import v4.d;
import w1.c;
import w1.e;
import w1.f;
import w1.j;
import w1.k;
import w4.p4;
import w4.r4;
import x1.i;
import z6.o;
import z6.q;

public abstract class h {
    public static ClassLoader a;
    public static Thread b;
    public static Method c;
    public static boolean d;
    public static Method e;
    public static boolean f;
    public static Field g;
    public static boolean h;
    public static Boolean i;
    public static Boolean j;
    public static Boolean k;
    public static w0.e l;

    public static final void A(i0 i02, List list) {
        i02 = i02.l();
        int n = i02.u;
        if (n > 0) {
            int n2;
            Object[] objectArray = i02.s;
            int n3 = 0;
            do {
                q1 q12;
                if ((q12 = s4.h.J(i02 = (i0)objectArray[n3])) != null) {
                    list.add(q12);
                } else {
                    s4.h.A(i02, list);
                }
                n3 = n2 = n3 + 1;
            } while (n2 < n);
        }
    }

    public static void A0(Parcel parcel, int n, int n2) {
        if ((n = s4.h.b0(parcel, n)) == n2) {
            return;
        }
        String string = Integer.toHexString(n);
        StringBuilder stringBuilder = new StringBuilder("Expected size ");
        stringBuilder.append(n2);
        stringBuilder.append(" got ");
        stringBuilder.append(n);
        stringBuilder.append(" (0x");
        throw new n4.b(a2.a.q((StringBuilder)stringBuilder, (String)string, (String)")"), parcel);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static a8.t B(String string) {
        Object object = a8.t.c.matcher(string);
        if (!((Matcher)object).lookingAt()) {
            object = new StringBuilder("No subtype found for: \"");
            ((StringBuilder)object).append(string);
            ((StringBuilder)object).append('\"');
            throw new IllegalArgumentException(((StringBuilder)object).toString().toString());
        }
        Object object2 = ((Matcher)object).group(1);
        v4.d.l((Object)object2, (String)"typeSubtype.group(1)");
        Object object3 = Locale.US;
        v4.d.l((Object)object3, (String)"Locale.US");
        v4.d.l((Object)((String)object2).toLowerCase((Locale)object3), (String)"(this as java.lang.String).toLowerCase(locale)");
        object2 = ((Matcher)object).group(2);
        v4.d.l((Object)object2, (String)"typeSubtype.group(2)");
        v4.d.l((Object)((String)object2).toLowerCase((Locale)object3), (String)"(this as java.lang.String).toLowerCase(locale)");
        object2 = new ArrayList();
        Matcher matcher = a8.t.d.matcher(string);
        int n = ((Matcher)object).end();
        while (n < string.length()) {
            matcher.region(n, string.length());
            if (!matcher.lookingAt()) {
                object = new StringBuilder("Parameter is not formatted correctly: \"");
                object3 = string.substring(n);
                v4.d.l((Object)object3, (String)"(this as java.lang.String).substring(startIndex)");
                ((StringBuilder)object).append((String)object3);
                ((StringBuilder)object).append("\" for: \"");
                ((StringBuilder)object).append(string);
                ((StringBuilder)object).append('\"');
                throw new IllegalArgumentException(((StringBuilder)object).toString().toString());
            }
            String string2 = matcher.group(1);
            if (string2 != null) {
                object3 = matcher.group(2);
                if (object3 == null) {
                    object = matcher.group(3);
                } else {
                    object = object3;
                    if (r7.i.U0((String)object3, (String)"'", (boolean)false)) {
                        object = object3;
                        if (((String)object3).endsWith("'")) {
                            object = object3;
                            if (((String)object3).length() > 2) {
                                object = ((String)object3).substring(1, ((String)object3).length() - 1);
                                v4.d.l((Object)object, (String)"(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                            }
                        }
                    }
                }
                ((ArrayList)object2).add(string2);
                ((ArrayList)object2).add(object);
            }
            n = matcher.end();
        }
        object = ((ArrayList)object2).toArray(new String[0]);
        if (object != null) {
            return new a8.t(string, (String[])object);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static Drawable C(CompoundButton compoundButton) {
        Field field;
        if (Build.VERSION.SDK_INT >= 23) {
            return v2.d.a((CompoundButton)compoundButton);
        }
        if (!h) {
            try {
                g = field = CompoundButton.class.getDeclaredField("mButtonDrawable");
                ((AccessibleObject)field).setAccessible(true);
            }
            catch (NoSuchFieldException noSuchFieldException) {
                Log.i((String)"CompoundButtonCompat", (String)"Failed to retrieve mButtonDrawable field", (Throwable)noSuchFieldException);
            }
            h = true;
        }
        if ((field = g) != null) {
            try {
                compoundButton = (Drawable)field.get(compoundButton);
                return compoundButton;
            }
            catch (IllegalAccessException illegalAccessException) {
                Log.i((String)"CompoundButtonCompat", (String)"Failed to get button drawable via reflection", (Throwable)illegalAccessException);
                g = null;
            }
        }
        return null;
    }

    public static final float D(Layout layout, int n, Paint paint) {
        v4.d.m((Object)layout, (String)"<this>");
        v4.d.m((Object)paint, (String)"paint");
        float f2 = layout.getLineLeft(n);
        r r2 = t.a;
        int n2 = layout.getEllipsisCount(n) > 0 ? 1 : 0;
        if (n2 != 0 && layout.getParagraphDirection(n) == 1 && f2 < 0.0f) {
            n2 = layout.getLineStart(n);
            float f3 = layout.getPrimaryHorizontal(layout.getEllipsisStart(n) + n2);
            f3 = paint.measureText("\u2026") + (f3 - f2);
            paint = layout.getParagraphAlignment(n);
            if (paint != null && n1.d.a[paint.ordinal()] == 1) {
                f2 = Math.abs(f2);
                f3 = ((float)layout.getWidth() - f3) / 2.0f;
            } else {
                f2 = Math.abs(f2);
                f3 = (float)layout.getWidth() - f3;
            }
            return f3 + f2;
        }
        return 0.0f;
    }

    public static final float E(Layout layout, int n, Paint paint) {
        v4.d.m((Object)layout, (String)"<this>");
        v4.d.m((Object)paint, (String)"paint");
        r r2 = t.a;
        if (layout.getEllipsisCount(n) > 0 && layout.getParagraphDirection(n) == -1 && (float)layout.getWidth() < layout.getLineRight(n)) {
            int n2 = layout.getLineStart(n);
            float f2 = layout.getPrimaryHorizontal(layout.getEllipsisStart(n) + n2);
            float f3 = layout.getLineRight(n);
            f2 = paint.measureText("\u2026") + (f3 - f2);
            paint = layout.getParagraphAlignment(n);
            if (paint != null && n1.d.a[paint.ordinal()] == 1) {
                f3 = (float)layout.getWidth() - layout.getLineRight(n);
                f2 = ((float)layout.getWidth() - f2) / 2.0f;
            } else {
                f3 = (float)layout.getWidth() - layout.getLineRight(n);
                f2 = (float)layout.getWidth() - f2;
            }
            return f3 - f2;
        }
        return 0.0f;
    }

    public static int F(Drawable drawable) {
        Method method;
        if (Build.VERSION.SDK_INT >= 23) {
            return l2.c.a((Drawable)drawable);
        }
        if (!f) {
            try {
                e = method = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                ((AccessibleObject)method).setAccessible(true);
            }
            catch (NoSuchMethodException noSuchMethodException) {
                Log.i((String)"DrawableCompat", (String)"Failed to retrieve getLayoutDirection() method", (Throwable)noSuchMethodException);
            }
            f = true;
        }
        if ((method = e) != null) {
            try {
                int n = (Integer)method.invoke((Object)drawable, new Object[0]);
                return n;
            }
            catch (Exception exception) {
                Log.i((String)"DrawableCompat", (String)"Failed to invoke getLayoutDirection() via reflection", (Throwable)exception);
                e = null;
            }
        }
        return 0;
    }

    public static d0.b G(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String string, int n) {
        if (s4.h.M(xmlPullParser, string)) {
            xmlPullParser = new TypedValue();
            typedArray.getValue(n, (TypedValue)xmlPullParser);
            int n2 = xmlPullParser.type;
            if (n2 >= 28 && n2 <= 31) {
                return new d0.b(null, null, xmlPullParser.data);
            }
            xmlPullParser = typedArray.getResources();
            n = typedArray.getResourceId(n, 0);
            try {
                typedArray = d0.b.a((Resources)xmlPullParser, (int)n, (Resources.Theme)theme);
            }
            catch (Exception exception) {
                Log.e((String)"ComplexColorCompat", (String)"Failed to inflate ComplexColor.", (Throwable)exception);
                typedArray = null;
            }
            if (typedArray != null) {
                return typedArray;
            }
        }
        return new d0.b(null, null, 0);
    }

    public static String H(TypedArray typedArray, XmlResourceParser xmlResourceParser, String string, int n) {
        if (!s4.h.M((XmlPullParser)xmlResourceParser, string)) {
            return null;
        }
        return typedArray.getString(n);
    }

    public static final q1 I(i0 i02) {
        v4.d.m((Object)i02, (String)"<this>");
        i02 = i02.P.e;
        if ((i02.u & 8) != 0) {
            while (i02 != null) {
                if ((i02.t & 8) == 0 || !(i02 instanceof q1) || !((q1)i02).h().t) {
                    if ((i02.u & 8) == 0) break;
                    i02 = i02.w;
                    continue;
                }
                break;
            }
        } else {
            i02 = null;
        }
        return (q1)i02;
    }

    public static final q1 J(i0 i02) {
        v4.d.m((Object)i02, (String)"<this>");
        i02 = i02.P.e;
        if ((i02.u & 8) != 0) {
            while (i02 != null) {
                if ((i02.t & 8) == 0 || !(i02 instanceof q1)) {
                    if ((i02.u & 8) == 0) break;
                    i02 = i02.w;
                    continue;
                }
                break;
            }
        } else {
            i02 = null;
        }
        return (q1)i02;
    }

    public static final long K(double d2) {
        return s4.h.U((float)d2, 0x100000000L);
    }

    public static final long L(int n2) {
        return s4.h.U(n2, 0x100000000L);
    }

    public static boolean M(XmlPullParser xmlPullParser, String string) {
        boolean bl = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", string) != null;
        return bl;
    }

    public static final boolean N(i1.k k2) {
        boolean bl = a6.b.w((i1.f)k2.g(), (i1.q)n.f) != null || a6.b.w((i1.f)k2.g(), (i1.q)n.e) != null;
        return bl;
    }

    public static int O(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 4) {
                    if (n2 != 8) {
                        if (n2 != 16) {
                            if (n2 != 32) {
                                if (n2 != 64) {
                                    if (n2 != 128) {
                                        if (n2 == 256) {
                                            return 8;
                                        }
                                        throw new IllegalArgumentException(a2.a.k((String)"type needs to be >= FIRST and <= LAST, type=", (int)n2));
                                    }
                                    return 7;
                                }
                                return 6;
                            }
                            return 5;
                        }
                        return 4;
                    }
                    return 3;
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean P(Context context, int n2) {
        boolean bl = s4.h.q0(n2, context, "com.google.android.gms");
        boolean bl2 = false;
        if (!bl) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            packageManager = packageManager.getPackageInfo("com.google.android.gms", 64);
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            if (!Log.isLoggable((String)"UidVerifier", (int)3)) return false;
            Log.d((String)"UidVerifier", (String)"Package manager can't find google play services package, defaulting to false");
            return false;
        }
        context = k4.g.a((Context)context);
        context.getClass();
        if (packageManager == null) {
            return bl2;
        }
        if (k4.g.d((PackageInfo)packageManager, (boolean)false)) return true;
        bl = bl2;
        if (!k4.g.d((PackageInfo)packageManager, (boolean)true)) return bl;
        if (k4.f.a((Context)context.a)) return true;
        Log.w((String)"GoogleSignatureVerifier", (String)"Test-keys aren't accepted on this build.");
        return bl2;
    }

    public static final boolean Q(b1.q q2, long l) {
        v4.d.m((Object)q2, (String)"$this$isOutOfBounds");
        long l2 = q2.c;
        float f2 = r0.c.c((long)l2);
        float f3 = r0.c.d((long)l2);
        int n2 = (int)(l >> 32);
        int n3 = (int)(l & 0xFFFFFFFFL);
        boolean bl = f2 < 0.0f || f2 > (float)n2 || f3 < 0.0f || f3 > (float)n3;
        return bl;
    }

    public static final boolean R(b1.q q2, long l, long l2) {
        v4.d.m((Object)q2, (String)"$this$isOutOfBounds");
        int n2 = q2.h;
        boolean bl = true;
        if (!i8.d.x((int)n2, (int)1)) {
            return s4.h.Q(q2, l);
        }
        long l3 = q2.c;
        float f2 = r0.c.c((long)l3);
        float f3 = r0.c.d((long)l3);
        float f4 = -r0.f.d((long)l2);
        float f5 = (int)(l >> 32);
        float f6 = r0.f.d((long)l2);
        float f7 = -r0.f.b((long)l2);
        float f8 = (int)(l & 0xFFFFFFFFL);
        float f9 = r0.f.b((long)l2);
        boolean bl2 = bl;
        if (!(f2 < f4)) {
            bl2 = bl;
            if (!(f2 > f6 + f5)) {
                bl2 = bl;
                if (!(f3 < f7)) {
                    bl2 = f3 > f9 + f8 ? bl : false;
                }
            }
        }
        return bl2;
    }

    public static final boolean S(long l) {
        k[] kArray = w1.j.b;
        boolean bl = (l & 0xFF00000000L) == 0L;
        return bl;
    }

    public static TypedArray T(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] nArray) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, nArray);
        }
        return theme.obtainStyledAttributes(attributeSet, nArray, 0, 0);
    }

    public static final long U(float f2, long l) {
        long l2 = Float.floatToIntBits(f2);
        k[] kArray = w1.j.b;
        return l | l2 & 0xFFFFFFFFL;
    }

    public static final boolean V(String string) {
        v4.d.m((Object)string, (String)"method");
        boolean bl = !v4.d.c((Object)string, (Object)"GET") && !v4.d.c((Object)string, (Object)"HEAD");
        return bl;
    }

    public static final long W(b1.q q2, boolean bl) {
        long l;
        long l2 = q2.f;
        l2 = l = r0.c.e((long)q2.c, (long)l2);
        if (!bl) {
            l2 = l;
            if (q2.b()) {
                int n2 = r0.c.e;
                l2 = r0.c.b;
            }
        }
        return l2;
    }

    public static boolean X(Parcel parcel, int n2) {
        s4.h.A0(parcel, n2, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder Y(Parcel parcel, int n2) {
        n2 = s4.h.b0(parcel, n2);
        int n3 = parcel.dataPosition();
        if (n2 == 0) {
            return null;
        }
        IBinder iBinder = parcel.readStrongBinder();
        parcel.setDataPosition(n3 + n2);
        return iBinder;
    }

    public static int Z(Parcel parcel, int n2) {
        s4.h.A0(parcel, n2, 4);
        return parcel.readInt();
    }

    public static final c a(Context context) {
        v4.d.m((Object)context, (String)"context");
        return new c(context.getResources().getDisplayMetrics().density, context.getResources().getConfiguration().fontScale);
    }

    public static long a0(Parcel parcel, int n2) {
        s4.h.A0(parcel, n2, 8);
        return parcel.readLong();
    }

    public static final long b(float f2, float f3) {
        long l = Float.floatToIntBits(f2);
        long l2 = Float.floatToIntBits(f3);
        int n2 = w1.e.c;
        return l2 & 0xFFFFFFFFL | l << 32;
    }

    public static int b0(Parcel parcel, int n2) {
        if ((n2 & 0xFFFF0000) != -65536) {
            return (char)(n2 >> 16);
        }
        return parcel.readInt();
    }

    public static final long c(float f2, float f3) {
        long l = Float.floatToIntBits(f2);
        long l2 = Float.floatToIntBits(f3);
        int n2 = w1.f.c;
        return l2 & 0xFFFFFFFFL | l << 32;
    }

    public static final float c0(long l, float f2, w1.b b2) {
        long l2 = w1.j.b((long)l);
        f2 = w1.k.a((long)l2, (long)0x100000000L) ? b2.s(l) : (w1.k.a((long)l2, (long)0x200000000L) ? w1.j.c((long)l) * f2 : Float.NaN);
        return f2;
    }

    public static final long d(int n2, int n3) {
        if (n2 >= 0) {
            if (n3 >= 0) {
                long l = n2;
                long l2 = n3;
                n2 = y.c;
                return l2 & 0xFFFFFFFFL | l << 32;
            }
            StringBuilder stringBuilder = new StringBuilder("end cannot be negative. [start: ");
            stringBuilder.append(n2);
            stringBuilder.append(", end: ");
            stringBuilder.append(n3);
            stringBuilder.append(']');
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        }
        StringBuilder stringBuilder = new StringBuilder("start cannot be negative. [start: ");
        stringBuilder.append(n2);
        stringBuilder.append(", end: ");
        stringBuilder.append(n3);
        stringBuilder.append(']');
        throw new IllegalArgumentException(stringBuilder.toString().toString());
    }

    public static final void d0(View view, t3.e e2) {
        v4.d.m((Object)view, (String)"<this>");
        view.setTag(2131296921, (Object)e2);
    }

    public static final boolean e(k1.z object) {
        object = object.c;
        boolean bl = false;
        if ((object = object != null && object.a != null ? new k1.f(0) : null) != null && object.a == 1) {
            bl = true;
        }
        return bl ^ true;
    }

    public static final void e0(s2.k k2, i1.k k3) {
        int n2;
        a2.a.v((Object)a6.b.w((i1.f)k3.g(), (i1.q)n.f));
        ArrayList<i1.k> arrayList = new ArrayList<i1.k>();
        Object object = a6.b.w((i1.f)k3.g(), (i1.q)n.e);
        int n3 = 1;
        if (object != null) {
            object = k3.f(false, true);
            int n4 = object.size();
            for (n2 = 0; n2 < n4; ++n2) {
                k3 = (i1.k)object.get(n2);
                if (!k3.g().b(n.u)) continue;
                arrayList.add(k3);
            }
        }
        if (arrayList.isEmpty() ^ true) {
            boolean bl = s4.h.i(arrayList);
            n2 = bl ? 1 : arrayList.size();
            if (bl) {
                n3 = arrayList.size();
            }
            k3 = AccessibilityNodeInfo.CollectionInfo.obtain((int)n2, (int)n3, (boolean)false, (int)0);
            k2.a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo)k3);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void f(a2.f var0, y1.d var1_1, ArrayList var2_2, int var3_3) {
        if (var3_3 == 0) {
            var9_4 = var0.y0;
            var21_5 /* !! */  = var0.B0;
            var13_6 = 0;
        } else {
            var9_4 = var0.z0;
            var21_5 /* !! */  = var0.A0;
            var13_6 = 2;
        }
        var8_7 = 0;
        while (var8_7 < var9_4) {
            block114: {
                block124: {
                    block118: {
                        block117: {
                            block113: {
                                block110: {
                                    var27_27 /* !! */  = var21_5 /* !! */ [var8_7];
                                    var20_21 = var27_27 /* !! */ .q;
                                    var24_24 /* !! */  = var27_27 /* !! */ .a;
                                    var30_30 = null;
                                    if (var20_21) break block110;
                                    var11_13 = var27_27 /* !! */ .l;
                                    var12_14 = var11_13 * 2;
                                    var22_22 = var24_24 /* !! */ ;
                                    var23_23 = var22_22;
                                    var10_12 = 0;
                                    while (var10_12 == 0) {
                                        block112: {
                                            block111: {
                                                ++var27_27 /* !! */ .i;
                                                var22_22.l0[var11_13] = null;
                                                var22_22.k0[var11_13] = null;
                                                var14_15 = var22_22.f0;
                                                var25_25 /* !! */  = var22_22.P;
                                                if (var14_15 != 8) {
                                                    var22_22.k(var11_13);
                                                    var25_25 /* !! */ [var12_14].e();
                                                    var14_15 = var12_14 + 1;
                                                    var25_25 /* !! */ [var14_15].e();
                                                    var25_25 /* !! */ [var12_14].e();
                                                    var25_25 /* !! */ [var14_15].e();
                                                    if (var27_27 /* !! */ .b == null) {
                                                        var27_27 /* !! */ .b = var22_22;
                                                    }
                                                    var27_27 /* !! */ .d = var22_22;
                                                    var14_15 = var22_22.o0[var11_13];
                                                    if (var14_15 == 3) {
                                                        var15_16 = var22_22.s[var11_13];
                                                        if (var15_16 == 0 || var15_16 == 3 || var15_16 == 2) {
                                                            ++var27_27 /* !! */ .j;
                                                            var4_8 = var22_22.j0[var11_13];
                                                            if (var4_8 > 0.0f) {
                                                                var27_27 /* !! */ .k += var4_8;
                                                            }
                                                            if (var22_22.f0 != 8 && var14_15 == 3 && (var15_16 == 0 || var15_16 == 3)) {
                                                                if (var4_8 < 0.0f) {
                                                                    var27_27 /* !! */ .n = true;
                                                                } else {
                                                                    var27_27 /* !! */ .o = true;
                                                                }
                                                                if (var27_27 /* !! */ .h == null) {
                                                                    var27_27 /* !! */ .h = new ArrayList<E>();
                                                                }
                                                                var27_27 /* !! */ .h.add(var22_22);
                                                            }
                                                            if (var27_27 /* !! */ .f == null) {
                                                                var27_27 /* !! */ .f = var22_22;
                                                            }
                                                            if ((var26_26 = var27_27 /* !! */ .g) != null) {
                                                                var26_26.k0[var11_13] = var22_22;
                                                            }
                                                            var27_27 /* !! */ .g = var22_22;
                                                        }
                                                        if (var11_13 == 0) {
                                                            if (var22_22.q == 0 && var22_22.t == 0) {
                                                                var14_15 = var22_22.u;
                                                            }
                                                        } else if (var22_22.r == 0 && var22_22.w == 0) {
                                                            var14_15 = var22_22.x;
                                                        }
                                                    }
                                                }
                                                if (var23_23 != var22_22) {
                                                    var23_23.l0[var11_13] = var22_22;
                                                }
                                                if ((var23_23 = var25_25 /* !! */ [var12_14 + 1].f) == null) break block111;
                                                var23_23 = var23_23.d;
                                                var25_25 /* !! */  = var23_23.P[var12_14].f;
                                                if (var25_25 /* !! */  != null && var25_25 /* !! */ .d == var22_22) break block112;
                                            }
                                            var23_23 = null;
                                        }
                                        if (var23_23 == null) {
                                            var23_23 = var22_22;
                                            var10_12 = 1;
                                        }
                                        var25_25 /* !! */  = var22_22;
                                        var22_22 = var23_23;
                                        var23_23 = var25_25 /* !! */ ;
                                    }
                                    var23_23 = var27_27 /* !! */ .b;
                                    if (var23_23 != null) {
                                        var23_23.P[var12_14].e();
                                    }
                                    if ((var23_23 = var27_27 /* !! */ .d) != null) {
                                        var23_23.P[var12_14 + 1].e();
                                    }
                                    var27_27 /* !! */ .c = var22_22;
                                    var27_27 /* !! */ .e = var11_13 == 0 && var27_27 /* !! */ .m != false ? var22_22 : var24_24 /* !! */ ;
                                    var20_21 = var27_27 /* !! */ .o != false && var27_27 /* !! */ .n != false;
                                    var27_27 /* !! */ .p = var20_21;
                                }
                                var27_27 /* !! */ .q = true;
                                if (var2_2 == null || var2_2.contains(var24_24 /* !! */ )) break block113;
                                var11_13 = var8_7;
                                break block114;
                            }
                            var33_33 = var27_27 /* !! */ .c;
                            var22_22 = var27_27 /* !! */ .b;
                            var31_31 = var27_27 /* !! */ .d;
                            var25_25 /* !! */  = var27_27 /* !! */ .e;
                            var5_9 = var27_27 /* !! */ .k;
                            var16_17 = var0.o0[var3_3] == 2 ? 1 : 0;
                            if (var3_3 == 0) {
                                var12_14 = var25_25 /* !! */ .h0;
                                var10_12 = var12_14 == 0 ? 1 : 0;
                                var11_13 = var12_14 == 1 ? 1 : 0;
                                var12_14 = var12_14 == 2 ? 1 : 0;
                                var15_16 = var10_12;
                                var14_15 = var11_13;
                                var17_18 = var12_14;
lbl117:
                                // 2 sources

                                while (true) {
                                    continue;
                                    break;
                                }
                            }
                            var12_14 = var25_25 /* !! */ .i0;
                            var10_12 = var12_14 == 0 ? 1 : 0;
                            var11_13 = var12_14 == 1 ? 1 : 0;
                            var12_14 = var12_14 == 2 ? 1 : 0;
                            var17_18 = var12_14;
                            var14_15 = var11_13;
                            var15_16 = var10_12;
                            ** continue;
                            var26_26 = var24_24 /* !! */ ;
                            var10_12 = 0;
                            var23_23 = var27_27 /* !! */ ;
                            var28_28 = var24_24 /* !! */ ;
                            while (true) {
                                block116: {
                                    block115: {
                                        var24_24 /* !! */  = var0.P;
                                        if (var10_12 != 0) break;
                                        var29_29 = var26_26.P[var13_6];
                                        var11_13 = var17_18 != 0 ? 1 : 4;
                                        var12_14 = var29_29.e();
                                        var27_27 /* !! */  = (y1.g)var26_26.o0;
                                        var19_20 = var27_27 /* !! */ [var3_3] == 3 && var26_26.s[var3_3] == 0;
                                        var32_32 = var29_29.f;
                                        var18_19 = var12_14;
                                        if (var32_32 != null) {
                                            var18_19 = var12_14;
                                            if (var26_26 != var28_28) {
                                                var18_19 = var32_32.e() + var12_14;
                                            }
                                        }
                                        var12_14 = var17_18 != 0 && var26_26 != var28_28 && var26_26 != var22_22 ? 8 : var11_13;
                                        var32_32 = var29_29.f;
                                        if (var32_32 != null) {
                                            if (var26_26 == var22_22) {
                                                var1_1.f(var29_29.i, var32_32.i, var18_19, 6);
                                            } else {
                                                var1_1.f(var29_29.i, var32_32.i, var18_19, 8);
                                            }
                                            var11_13 = var12_14;
                                            if (var19_20) {
                                                var11_13 = var12_14;
                                                if (var17_18 == 0) {
                                                    var11_13 = 5;
                                                }
                                            }
                                            if (var26_26 == var22_22 && var17_18 != 0 && var26_26.R[var3_3]) {
                                                var11_13 = 5;
                                            }
                                            var1_1.e(var29_29.i, var29_29.f.i, var18_19, var11_13);
                                        }
                                        var29_29 = var26_26.P;
                                        if (var16_17 != 0) {
                                            if (var26_26.f0 != 8 && var27_27 /* !! */ [var3_3] == 3) {
                                                var1_1.f(var29_29[var13_6 + 1].i, var29_29[var13_6].i, 0, 5);
                                            }
                                            var1_1.f(var29_29[var13_6].i, var24_24 /* !! */ [var13_6].i, 0, 8);
                                        }
                                        if ((var24_24 /* !! */  = var29_29[var13_6 + 1].f) == null) break block115;
                                        var24_24 /* !! */  = var24_24 /* !! */ .d;
                                        var27_27 /* !! */  = var24_24 /* !! */ .P[var13_6].f;
                                        if (var27_27 /* !! */  != null && var27_27 /* !! */ .d == var26_26) break block116;
                                    }
                                    var24_24 /* !! */  = null;
                                }
                                if (var24_24 /* !! */  != null) {
                                    var26_26 = var24_24 /* !! */ ;
                                    continue;
                                }
                                var10_12 = 1;
                            }
                            var10_12 = var9_4;
                            var27_27 /* !! */  = var21_5 /* !! */ ;
                            if (var31_31 == null) break block117;
                            var21_5 /* !! */  = var33_33.P;
                            var9_4 = var13_6 + 1;
                            if (var21_5 /* !! */ [var9_4].f == null) break block117;
                            var21_5 /* !! */  = var31_31.P[var9_4];
                            if (var31_31.o0[var3_3] != 3 || var31_31.s[var3_3] != 0 || var17_18 != 0) ** GOTO lbl-1000
                            var26_26 = var21_5 /* !! */ .f;
                            if (var26_26.d == var0) {
                                var1_1.e(var21_5 /* !! */ .i, var26_26.i, -var21_5 /* !! */ .e(), 5);
                            } else if (var17_18 != 0) {
                                var26_26 = var21_5 /* !! */ .f;
                                if (var26_26.d == var0) {
                                    var1_1.e(var21_5 /* !! */ .i, var26_26.i, -var21_5 /* !! */ .e(), 4);
                                }
                            }
                            var1_1.g(var21_5 /* !! */ .i, var33_33.P[var9_4].f.i, -var21_5 /* !! */ .e(), 6);
                        }
                        if (var16_17 != 0) {
                            var9_4 = var13_6 + 1;
                            var21_5 /* !! */  = var24_24 /* !! */ [var9_4].i;
                            var24_24 /* !! */  = var33_33.P[var9_4];
                            var1_1.f(var21_5 /* !! */ , var24_24 /* !! */ .i, var24_24 /* !! */ .e(), 8);
                        }
                        var21_5 /* !! */  = var23_23;
                        var23_23 = var21_5 /* !! */ .h;
                        var26_26 = var21_5 /* !! */ ;
                        if (var23_23 == null) break block118;
                        var9_4 = var23_23.size();
                        var26_26 = var21_5 /* !! */ ;
                        if (var9_4 <= 1) break block118;
                        if (var21_5 /* !! */ .n && !var21_5 /* !! */ .p) {
                            var5_9 = var21_5 /* !! */ .j;
                        }
                        var24_24 /* !! */  = null;
                        var6_10 = 0.0f;
                        var11_13 = 0;
                        while (true) {
                            block121: {
                                block123: {
                                    block109: {
                                        block122: {
                                            block119: {
                                                block120: {
                                                    var26_26 = var21_5 /* !! */ ;
                                                    if (var11_13 >= var9_4) break;
                                                    var26_26 = (a2.e)var23_23.get(var11_13);
                                                    var4_8 = var26_26.j0[var3_3];
                                                    var32_32 = var26_26.P;
                                                    if (!(var4_8 < 0.0f)) break block119;
                                                    if (!var21_5 /* !! */ .p) break block120;
                                                    var1_1.e(var32_32[var13_6 + 1].i, var32_32[var13_6].i, 0, 4);
                                                    break block121;
                                                }
                                                var4_8 = 1.0f;
                                            }
                                            var12_14 = (cfr_temp_0 = var4_8 - 0.0f) == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                            if (var12_14 != 0) break block122;
                                            var1_1.e(var32_32[var13_6 + 1].i, var32_32[var13_6].i, 0, 8);
                                            break block121;
                                        }
                                        if (var24_24 /* !! */  == null) break block123;
                                        var29_29 = var24_24 /* !! */ .P;
                                        var24_24 /* !! */  = var29_29[var13_6].i;
                                        var16_17 = var13_6 + 1;
                                        var34_34 = var29_29[var16_17].i;
                                        var29_29 = var32_32[var13_6].i;
                                        var35_35 = var32_32[var16_17].i;
                                        var32_32 = var1_1.l();
                                        var32_32.b = 0.0f;
                                        var7_11 = -1.0f;
                                        if (var5_9 == 0.0f || var6_10 == var4_8) ** GOTO lbl258
                                        if (var6_10 == 0.0f) {
                                            var32_32.d.g((y1.g)var24_24 /* !! */ , 1.0f);
                                            var32_32.d.g(var34_34, -1.0f);
                                        } else if (var12_14 == 0) {
                                            var32_32.d.g(var29_29, 1.0f);
                                            var32_32.d.g(var35_35, -1.0f);
                                        } else {
                                            var6_10 = var6_10 / var5_9 / (var4_8 / var5_9);
                                            var32_32.d.g((y1.g)var24_24 /* !! */ , 1.0f);
                                            var32_32.d.g(var34_34, -1.0f);
                                            var32_32.d.g(var35_35, var6_10);
                                            var24_24 /* !! */  = var32_32.d;
                                            var6_10 = -var6_10;
lbl255:
                                            // 2 sources

                                            while (true) {
                                                var24_24 /* !! */ .g(var29_29, var6_10);
                                                break block109;
                                                break;
                                            }
lbl258:
                                            // 1 sources

                                            var32_32.d.g((y1.g)var24_24 /* !! */ , 1.0f);
                                            var32_32.d.g(var34_34, -1.0f);
                                            var32_32.d.g(var35_35, 1.0f);
                                            var24_24 /* !! */  = var32_32.d;
                                            var6_10 = var7_11;
                                            ** continue;
                                        }
                                    }
                                    var1_1.c((y1.c)var32_32);
                                }
                                var24_24 /* !! */  = var26_26;
                                var6_10 = var4_8;
                            }
                            ++var11_13;
                        }
                    }
                    if (var22_22 != null && (var22_22 == var31_31 || var17_18 != 0)) {
                        var21_5 /* !! */  = var28_28.P[var13_6];
                        var23_23 = var33_33.P;
                        var9_4 = var13_6 + 1;
                        var24_24 /* !! */  = var23_23[var9_4];
                        var21_5 /* !! */  = var21_5 /* !! */ .f;
                        var21_5 /* !! */  = var21_5 /* !! */  != null ? var21_5 /* !! */ .i : null;
                        var23_23 = var24_24 /* !! */ .f;
                        var23_23 = var23_23 != null ? var23_23.i : null;
                        var26_26 = var22_22.P[var13_6];
                        if (var31_31 != null) {
                            var24_24 /* !! */  = var31_31.P[var9_4];
                        }
                        if (var21_5 /* !! */  != null && var23_23 != null) {
                            var4_8 = var3_3 == 0 ? var25_25 /* !! */ .c0 : var25_25 /* !! */ .d0;
                            var9_4 = var26_26.e();
                            var11_13 = var24_24 /* !! */ .e();
                            var1_1.b(var26_26.i, var21_5 /* !! */ , var9_4, var4_8, (y1.g)var23_23, var24_24 /* !! */ .i, var11_13, 7);
                        }
                    } else {
                        var11_13 = var8_7;
                        if (var15_16 != 0 && var22_22 != null) {
                            var9_4 = var26_26.j;
                            var11_13 = var9_4 > 0 && var26_26.i == var9_4 ? 1 : 0;
                            var23_23 = var22_22;
                            var24_24 /* !! */  = var23_23;
                            while (var24_24 /* !! */  != null) {
                                var21_5 /* !! */  = var24_24 /* !! */ .l0[var3_3];
                                while (var21_5 /* !! */  != null && var21_5 /* !! */ .f0 == 8) {
                                    var21_5 /* !! */  = var21_5 /* !! */ .l0[var3_3];
                                }
                                if (var21_5 /* !! */  != null || var24_24 /* !! */  == var31_31) {
                                    var35_35 = var24_24 /* !! */ .P;
                                    var26_26 = var35_35[var13_6];
                                    var34_34 = var26_26.i;
                                    var25_25 /* !! */  = var26_26.f;
                                    var25_25 /* !! */  = var25_25 /* !! */  != null ? var25_25 /* !! */ .i : null;
                                    if (var23_23 != var24_24 /* !! */ ) {
                                        var25_25 /* !! */  = var23_23.P[var13_6 + 1];
                                        while (true) {
                                            var25_25 /* !! */  = var25_25 /* !! */ .i;
                                            break;
                                        }
                                    } else if (var24_24 /* !! */  == var22_22) {
                                        if ((var25_25 /* !! */  = var28_28.P[var13_6].f) != null) ** continue;
                                        var25_25 /* !! */  = null;
                                    }
                                    var17_18 = var26_26.e();
                                    var16_17 = var13_6 + 1;
                                    var12_14 = var35_35[var16_17].e();
                                    if (var21_5 /* !! */  != null) {
                                        var26_26 = var21_5 /* !! */ .P[var13_6];
lbl321:
                                        // 2 sources

                                        while (true) {
                                            var32_32 = var26_26.i;
                                            var29_29 = var26_26;
                                            var26_26 = var32_32;
                                            break;
                                        }
                                    } else {
                                        var29_29 = var33_33.P[var16_17].f;
                                        if (var29_29 != null) {
                                            var26_26 = var29_29;
                                            ** continue;
                                        }
                                        var26_26 = null;
                                    }
                                    var32_32 = var35_35[var16_17].i;
                                    var9_4 = var12_14;
                                    if (var29_29 != null) {
                                        var9_4 = var29_29.e() + var12_14;
                                    }
                                    var12_14 = var23_23.P[var16_17].e() + var17_18;
                                    if (var34_34 != null && var25_25 /* !! */  != null && var26_26 != null && var32_32 != null) {
                                        if (var24_24 /* !! */  == var22_22) {
                                            var12_14 = var22_22.P[var13_6].e();
                                        }
                                        if (var24_24 /* !! */  == var31_31) {
                                            var9_4 = var31_31.P[var16_17].e();
                                        }
                                        var16_17 = var11_13 != 0 ? 8 : 5;
                                        var1_1.b(var34_34, (y1.g)var25_25 /* !! */ , var12_14, 0.5f, (y1.g)var26_26, var32_32, var9_4, var16_17);
                                    }
                                }
                                if (var24_24 /* !! */ .f0 != 8) {
                                    var23_23 = var24_24 /* !! */ ;
                                }
                                var24_24 /* !! */  = var21_5 /* !! */ ;
                            }
                        } else if (var14_15 != 0 && var22_22 != null) {
                            var8_7 = var26_26.j;
                            var9_4 = var8_7 > 0 && var26_26.i == var8_7 ? 1 : 0;
                            var24_24 /* !! */  = var22_22;
                            var23_23 = var24_24 /* !! */ ;
                            var8_7 = var11_13;
                            while (var23_23 != null) {
                                var21_5 /* !! */  = var23_23.l0[var3_3];
                                while (var21_5 /* !! */  != null && var21_5 /* !! */ .f0 == 8) {
                                    var21_5 /* !! */  = var21_5 /* !! */ .l0[var3_3];
                                }
                                if (var23_23 != var22_22 && var23_23 != var31_31 && var21_5 /* !! */  != null) {
                                    if (var21_5 /* !! */  == var31_31) {
                                        var21_5 /* !! */  = null;
                                    }
                                    var29_29 = var23_23.P;
                                    var25_25 /* !! */  = var29_29[var13_6];
                                    var34_34 = var25_25 /* !! */ .i;
                                    var26_26 = var24_24 /* !! */ .P;
                                    var12_14 = var13_6 + 1;
                                    var35_35 = var26_26[var12_14].i;
                                    var16_17 = var25_25 /* !! */ .e();
                                    var11_13 = var29_29[var12_14].e();
                                    if (var21_5 /* !! */  != null) {
                                        var26_26 = var21_5 /* !! */ .P[var13_6];
                                        var29_29 = var26_26.i;
                                        var25_25 /* !! */  = var26_26.f;
                                        var25_25 /* !! */  = var25_25 /* !! */  != null ? var25_25 /* !! */ .i : null;
                                    } else {
                                        var26_26 = var31_31.P[var13_6];
                                        var25_25 /* !! */  = var26_26 != null ? var26_26.i : null;
                                        var32_32 = var29_29[var12_14].i;
                                        var29_29 = var25_25 /* !! */ ;
                                        var25_25 /* !! */  = var32_32;
                                    }
                                    if (var26_26 != null) {
                                        var11_13 = var26_26.e() + var11_13;
                                    }
                                    var17_18 = var24_24 /* !! */ .P[var12_14].e();
                                    var12_14 = var9_4 != 0 ? 8 : 4;
                                    if (var34_34 != null && var35_35 != null && var29_29 != null && var25_25 /* !! */  != null) {
                                        var1_1.b(var34_34, var35_35, var17_18 + var16_17, 0.5f, var29_29, (y1.g)var25_25 /* !! */ , var11_13, var12_14);
                                    }
                                }
                                if (var23_23.f0 != 8) {
                                    var24_24 /* !! */  = var23_23;
                                }
                                var23_23 = var21_5 /* !! */ ;
                            }
                            var9_4 = var8_7;
                            var21_5 /* !! */  = var22_22.P[var13_6];
                            var23_23 = var28_28.P[var13_6].f;
                            var24_24 /* !! */  = var31_31.P;
                            var8_7 = var13_6 + 1;
                            var25_25 /* !! */  = var24_24 /* !! */ [var8_7];
                            var24_24 /* !! */  = var33_33.P[var8_7].f;
                            if (var23_23 != null) {
                                if (var22_22 != var31_31) {
                                    var1_1.e(var21_5 /* !! */ .i, var23_23.i, var21_5 /* !! */ .e(), 5);
                                } else if (var24_24 /* !! */  != null) {
                                    var1_1.b(var21_5 /* !! */ .i, var23_23.i, var21_5 /* !! */ .e(), 0.5f, var25_25 /* !! */ .i, var24_24 /* !! */ .i, var25_25 /* !! */ .e(), 5);
                                }
                            }
                            var8_7 = var9_4;
                            if (var24_24 /* !! */  != null) {
                                var8_7 = var9_4;
                                if (var22_22 != var31_31) {
                                    var1_1.e(var25_25 /* !! */ .i, var24_24 /* !! */ .i, -var25_25 /* !! */ .e(), 5);
                                    var8_7 = var9_4;
                                }
                            }
                        }
                    }
                    if (var15_16 != 0) break block124;
                    var11_13 = var8_7;
                    var9_4 = var10_12;
                    var21_5 /* !! */  = var27_27 /* !! */ ;
                    if (var14_15 == 0) break block114;
                }
                var11_13 = var8_7;
                var9_4 = var10_12;
                var21_5 /* !! */  = var27_27 /* !! */ ;
                if (var22_22 != null) {
                    var11_13 = var8_7;
                    var9_4 = var10_12;
                    var21_5 /* !! */  = var27_27 /* !! */ ;
                    if (var22_22 != var31_31) {
                        var29_29 = var22_22.P;
                        var28_28 = var29_29[var13_6];
                        var23_23 = var31_31 == null ? var22_22 : var31_31;
                        var12_14 = var13_6 + 1;
                        var31_31 = var23_23.P;
                        var26_26 = var31_31[var12_14];
                        var21_5 /* !! */  = var28_28.f;
                        var24_24 /* !! */  = var21_5 /* !! */  != null ? var21_5 /* !! */ .i : null;
                        var21_5 /* !! */  = var26_26.f;
                        var21_5 /* !! */  = var21_5 /* !! */  != null ? var21_5 /* !! */ .i : null;
                        var25_25 /* !! */  = var21_5 /* !! */ ;
                        if (var33_33 != var23_23) {
                            var25_25 /* !! */  = var33_33.P[var12_14].f;
                            var21_5 /* !! */  = var30_30;
                            if (var25_25 /* !! */  != null) {
                                var21_5 /* !! */  = var25_25 /* !! */ .i;
                            }
                            var25_25 /* !! */  = var21_5 /* !! */ ;
                        }
                        if (var22_22 == var23_23) {
                            var26_26 = var29_29[var12_14];
                        }
                        var11_13 = var8_7;
                        var9_4 = var10_12;
                        var21_5 /* !! */  = var27_27 /* !! */ ;
                        if (var24_24 /* !! */  != null) {
                            var11_13 = var8_7;
                            var9_4 = var10_12;
                            var21_5 /* !! */  = var27_27 /* !! */ ;
                            if (var25_25 /* !! */  != null) {
                                var9_4 = var28_28.e();
                                var11_13 = var31_31[var12_14].e();
                                var1_1.b(var28_28.i, (y1.g)var24_24 /* !! */ , var9_4, 0.5f, (y1.g)var25_25 /* !! */ , var26_26.i, var11_13, 5);
                                var21_5 /* !! */  = var27_27 /* !! */ ;
                                var9_4 = var10_12;
                                var11_13 = var8_7;
                            }
                        }
                    }
                }
            }
            var8_7 = var11_13 + 1;
        }
    }

    public static final void f0(s2.k k2, i1.k object) {
        a2.a.v((Object)a6.b.w((i1.f)object.g(), (i1.q)n.g));
        Object object2 = object.h();
        if (object2 == null) {
            return;
        }
        if (a6.b.w((i1.f)object2.g(), (i1.q)n.e) != null) {
            int n2;
            int n3;
            a2.a.v((Object)a6.b.w((i1.f)object2.g(), (i1.q)n.f));
            if (!object.g().b(n.u)) {
                return;
            }
            Object object3 = new ArrayList();
            int n4 = 0;
            object2 = object2.f(false, true);
            int n5 = object2.size();
            int n6 = 0;
            for (n3 = 0; n3 < n5; ++n3) {
                i1.k k3 = (i1.k)object2.get(n3);
                n2 = n6;
                if (k3.g().b(n.u)) {
                    object3.add(k3);
                    n2 = n6;
                    if (k3.c.L < object.c.L) {
                        n2 = n6 + 1;
                    }
                }
                n6 = n2;
            }
            if (object3.isEmpty() ^ true) {
                boolean bl = s4.h.i(object3);
                n2 = bl ? 0 : n6;
                n3 = n4;
                if (bl) {
                    n3 = n6;
                }
                object = object.g();
                object3 = n.u;
                object.getClass();
                v4.d.m((Object)object3, (String)"key");
                object3 = object.s.get(object3);
                object = object3;
                if (object3 == null) {
                    object = Boolean.FALSE;
                }
                k2.k(s2.j.a((int)n2, (int)1, (int)n3, (int)1, (boolean)((Boolean)object)));
            }
        }
    }

    public static x1.k g(d0 d02) {
        x1.k k2;
        Object object = new Object();
        ((i)object).c = new Object();
        ((i)object).b = k2 = new x1.k((i)object);
        ((i)object).a = o3.a.class;
        try {
            p p2 = new p(object, 22, (Object)d02);
            d02.Q(false, true, (i7.c)p2);
            ((i)object).a = "Deferred.asListenableFuture";
        }
        catch (Exception exception) {
            k2.t.j(exception);
        }
        return k2;
    }

    public static final void g0(Spannable spannable, long l2, int n2, int n3) {
        if (l2 != s0.r.g) {
            s4.h.k0(spannable, new ForegroundColorSpan(androidx.compose.ui.graphics.a.l((long)l2)), n2, n3);
        }
    }

    /*
     * Unable to fully structure code
     */
    public static final Bundle h(y6.e ... var0) {
        var4_1 = new Bundle(((y6.e[])var0).length);
        var2_2 = ((y6.e[])var0).length;
        block0: for (var1_3 = 0; var1_3 < var2_2; ++var1_3) {
            var5_5 = var0[var1_3];
            var3_4 = (String)var5_5.s;
            var6_6 = var5_5.t;
            if (var6_6 == null) {
                var4_1.putString(var3_4, null);
                continue;
            }
            if (var6_6 instanceof Boolean) {
                var4_1.putBoolean(var3_4, ((Boolean)var6_6).booleanValue());
                continue;
            }
            if (var6_6 instanceof Byte) {
                var4_1.putByte(var3_4, ((Number)var6_6).byteValue());
                continue;
            }
            if (var6_6 instanceof Character) {
                var4_1.putChar(var3_4, ((Character)var6_6).charValue());
                continue;
            }
            if (var6_6 instanceof Double) {
                var4_1.putDouble(var3_4, ((Number)var6_6).doubleValue());
                continue;
            }
            if (var6_6 instanceof Float) {
                var4_1.putFloat(var3_4, ((Number)var6_6).floatValue());
                continue;
            }
            if (var6_6 instanceof Integer) {
                var4_1.putInt(var3_4, ((Number)var6_6).intValue());
                continue;
            }
            if (var6_6 instanceof Long) {
                var4_1.putLong(var3_4, ((Number)var6_6).longValue());
                continue;
            }
            if (var6_6 instanceof Short) {
                var4_1.putShort(var3_4, ((Number)var6_6).shortValue());
                continue;
            }
            if (var6_6 instanceof Bundle) {
                var4_1.putBundle(var3_4, (Bundle)var6_6);
                continue;
            }
            if (var6_6 instanceof CharSequence) {
                var4_1.putCharSequence(var3_4, (CharSequence)var6_6);
                continue;
            }
            if (var6_6 instanceof Parcelable) {
                var4_1.putParcelable(var3_4, (Parcelable)var6_6);
                continue;
            }
            if (var6_6 instanceof boolean[]) {
                var4_1.putBooleanArray(var3_4, (boolean[])var6_6);
                continue;
            }
            if (var6_6 instanceof byte[]) {
                var4_1.putByteArray(var3_4, (byte[])var6_6);
                continue;
            }
            if (var6_6 instanceof char[]) {
                var4_1.putCharArray(var3_4, (char[])var6_6);
                continue;
            }
            if (var6_6 instanceof double[]) {
                var4_1.putDoubleArray(var3_4, (double[])var6_6);
                continue;
            }
            if (var6_6 instanceof float[]) {
                var4_1.putFloatArray(var3_4, (float[])var6_6);
                continue;
            }
            if (var6_6 instanceof int[]) {
                var4_1.putIntArray(var3_4, (int[])var6_6);
                continue;
            }
            if (var6_6 instanceof long[]) {
                var4_1.putLongArray(var3_4, (long[])var6_6);
                continue;
            }
            if (var6_6 instanceof short[]) {
                var4_1.putShortArray(var3_4, (short[])var6_6);
                continue;
            }
            if (var6_6 instanceof Object[]) {
                var5_5 = var6_6.getClass().getComponentType();
                v4.d.j((Object)var5_5);
                if (Parcelable.class.isAssignableFrom((Class<?>)var5_5)) {
                    var4_1.putParcelableArray(var3_4, (Parcelable[])var6_6);
                    continue;
                }
                if (String.class.isAssignableFrom((Class<?>)var5_5)) {
                    var4_1.putStringArray(var3_4, (String[])var6_6);
                    continue;
                }
                if (CharSequence.class.isAssignableFrom((Class<?>)var5_5)) {
                    var4_1.putCharSequenceArray(var3_4, (CharSequence[])var6_6);
                    continue;
                }
                if (Serializable.class.isAssignableFrom((Class<?>)var5_5)) {
                    while (true) {
                        var4_1.putSerializable(var3_4, (Serializable)var6_6);
                        continue block0;
                        break;
                    }
                }
                var0 = var5_5.getCanonicalName();
                var4_1 = new StringBuilder("Illegal value array type ");
                var4_1.append((String)var0);
                var4_1.append(" for key \"");
                var4_1.append(var3_4);
                var4_1.append('\"');
                throw new IllegalArgumentException(var4_1.toString());
            }
            if (var6_6 instanceof Serializable) ** continue;
            if (var6_6 instanceof IBinder) {
                n2.a.a((Bundle)var4_1, (String)var3_4, (IBinder)((IBinder)var6_6));
                continue;
            }
            if (var6_6 instanceof Size) {
                n2.b.a((Bundle)var4_1, (String)var3_4, (Size)((Size)var6_6));
                continue;
            }
            if (var6_6 instanceof SizeF) {
                n2.b.b((Bundle)var4_1, (String)var3_4, (SizeF)((SizeF)var6_6));
                continue;
            }
            var4_1 = var6_6.getClass().getCanonicalName();
            var0 = new StringBuilder("Illegal value type ");
            var0.append((String)var4_1);
            var0.append(" for key \"");
            var0.append(var3_4);
            var0.append('\"');
            throw new IllegalArgumentException(var0.toString());
        }
        return var4_1;
    }

    public static final void h0(Spannable spannable, long l2, w1.b b2, int n2, int n3) {
        v4.d.m((Object)b2, (String)"density");
        long l3 = w1.j.b((long)l2);
        if (w1.k.a((long)l3, (long)0x100000000L)) {
            s4.h.k0(spannable, new AbsoluteSizeSpan(i8.d.X((float)b2.s(l2)), false), n2, n3);
        } else if (w1.k.a((long)l3, (long)0x200000000L)) {
            s4.h.k0(spannable, new RelativeSizeSpan(w1.j.c((long)l2)), n2, n3);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public static final boolean i(ArrayList object) {
        long l2;
        void var7_15;
        int n2;
        int n3 = object.size();
        boolean bl = true;
        if (n3 < 2) {
            return true;
        }
        if (((ArrayList)object).size() != 0 && ((ArrayList)object).size() != 1) {
            ArrayList<r0.c> arrayList = new ArrayList<r0.c>();
            Object e2 = ((ArrayList)object).get(0);
            n2 = v4.d.K((List)object);
            n3 = 0;
            while (true) {
                ArrayList<r0.c> arrayList2 = arrayList;
                if (n3 < n2) {
                    void var8_5;
                    Object e3 = ((ArrayList)object).get(++n3);
                    i1.k k2 = (i1.k)e3;
                    i1.k k3 = (i1.k)var8_5;
                    arrayList.add(new r0.c(z.f(Math.abs(r0.c.c((long)k3.d().a()) - r0.c.c((long)k2.d().a())), Math.abs(r0.c.d((long)k3.d().a()) - r0.c.d((long)k2.d().a())))));
                    Object e4 = e3;
                    continue;
                }
                break;
            }
        } else {
            q q2 = q.s;
        }
        if (((Collection)var7_15).size() == 1) {
            object = o.E0((List)var7_15);
        } else {
            if (var7_15.isEmpty()) throw new UnsupportedOperationException("Empty collection can't be reduced.");
            Object object2 = o.E0((List)var7_15);
            n2 = v4.d.K((List)var7_15);
            object = object2;
            if (1 <= n2) {
                n3 = 1;
                while (true) {
                    void var8_9;
                    l2 = ((r0.c)var7_15.get((int)n3)).a;
                    r0.c c2 = new r0.c(r0.c.f((long)((r0.c)var8_9).a, (long)l2));
                    object = c2;
                    if (n3 == n2) break;
                    ++n3;
                }
            }
        }
        l2 = ((r0.c)object).a;
        float f2 = r0.c.c((long)l2);
        if (r0.c.d((long)l2) < f2) return bl;
        return false;
    }

    public static boolean i0(Drawable drawable, int n2) {
        Method method;
        if (Build.VERSION.SDK_INT >= 23) {
            return l2.c.b((Drawable)drawable, (int)n2);
        }
        if (!d) {
            try {
                c = method = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                ((AccessibleObject)method).setAccessible(true);
            }
            catch (NoSuchMethodException noSuchMethodException) {
                Log.i((String)"DrawableCompat", (String)"Failed to retrieve setLayoutDirection(int) method", (Throwable)noSuchMethodException);
            }
            d = true;
        }
        if ((method = c) != null) {
            try {
                method.invoke((Object)drawable, n2);
                return true;
            }
            catch (Exception exception) {
                Log.i((String)"DrawableCompat", (String)"Failed to invoke setLayoutDirection(int) via reflection", (Throwable)exception);
                c = null;
            }
        }
        return false;
    }

    public static final boolean j(b1.q q2) {
        v4.d.m((Object)q2, (String)"<this>");
        boolean bl = !q2.g && q2.d;
        return bl;
    }

    public static final void j0(Spannable spannable, r1.d object, int n2, int n3) {
        if (object != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                object = t1.a.a.a(object);
            } else {
                object = object.s.isEmpty() ? r1.f.a.a().b() : object.b();
                object = new LocaleSpan(a6.b.K((r1.c)object));
            }
            s4.h.k0(spannable, object, n2, n3);
        }
    }

    public static final boolean k(b1.q q2) {
        v4.d.m((Object)q2, (String)"<this>");
        boolean bl = q2.g && !q2.d;
        return bl;
    }

    public static final void k0(Spannable spannable, Object object, int n2, int n3) {
        v4.d.m((Object)spannable, (String)"<this>");
        v4.d.m((Object)object, (String)"span");
        spannable.setSpan(object, n2, n3, 33);
    }

    public static void l(String string, boolean bl) {
        if (bl) {
            return;
        }
        throw new IllegalArgumentException(string);
    }

    public static void l0(Drawable drawable, int n2) {
        l2.b.g((Drawable)drawable, (int)n2);
    }

    public static void m(int n2) {
        if (n2 >= 0) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void m0(Drawable drawable, ColorStateList colorStateList) {
        l2.b.h((Drawable)drawable, (ColorStateList)colorStateList);
    }

    public static void n(Object object, String string) {
        if (object != null) {
            return;
        }
        throw new NullPointerException(string);
    }

    public static void n0(Drawable drawable, PorterDuff.Mode mode) {
        l2.b.i((Drawable)drawable, (PorterDuff.Mode)mode);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int o(Context context, String string) {
        void var6_10;
        int n2 = Process.myPid();
        int n3 = Process.myUid();
        String string2 = context.getPackageName();
        n2 = context.checkPermission(string, n2, n3);
        int n4 = -1;
        if (n2 == -1) {
            return n4;
        }
        int n5 = Build.VERSION.SDK_INT;
        if (n5 < 23) return 0;
        string = h2.j.d((String)string);
        if (string == null) {
            return 0;
        }
        String string3 = string2;
        if (string2 == null) {
            String[] stringArray = context.getPackageManager().getPackagesForUid(n3);
            n2 = n4;
            if (stringArray == null) return n2;
            if (stringArray.length <= 0) {
                return n4;
            }
            String string4 = stringArray[0];
        }
        n2 = Process.myUid();
        string2 = context.getPackageName();
        if (n2 == n3 && q2.b.a((Object)string2, (Object)var6_10)) {
            if (n5 >= 29) {
                string2 = h2.k.c((Context)context);
                n2 = h2.k.a((AppOpsManager)string2, (String)string, (int)Binder.getCallingUid(), (String)var6_10);
                if (n2 == 0) {
                    n2 = h2.k.a((AppOpsManager)string2, (String)string, (int)n3, (String)h2.k.b((Context)context));
                }
            } else {
                if (n5 < 23) return -2;
                n2 = h2.j.c((AppOpsManager)((AppOpsManager)h2.j.a((Context)context, AppOpsManager.class)), (String)string, (String)var6_10);
            }
        } else {
            if (n5 < 23) return -2;
            n2 = h2.j.c((AppOpsManager)((AppOpsManager)h2.j.a((Context)context, AppOpsManager.class)), (String)string, (String)var6_10);
        }
        if (n2 != 0) return -2;
        return 0;
    }

    public static void o0(Parcel parcel, int n2) {
        n2 = s4.h.b0(parcel, n2);
        parcel.setDataPosition(parcel.dataPosition() + n2);
    }

    public static int p0(Context context, int n2) {
        context = context.obtainStyledAttributes(0x1030001, new int[]{n2});
        n2 = context.getResourceId(0, -1);
        context.recycle();
        return n2;
    }

    public static void q(Drawable drawable) {
        int n2 = Build.VERSION.SDK_INT;
        drawable.clearColorFilter();
        if (n2 < 23) {
            DrawableContainer.DrawableContainerState drawableContainerState;
            if (drawable instanceof InsetDrawable) {
                s4.h.q(l2.a.c((InsetDrawable)((InsetDrawable)drawable)));
            } else if (drawable instanceof l2.f) {
                s4.h.q(((l2.g)((l2.f)drawable)).x);
            } else if (drawable instanceof DrawableContainer && (drawableContainerState = (DrawableContainer.DrawableContainerState)((DrawableContainer)drawable).getConstantState()) != null) {
                int n3 = drawableContainerState.getChildCount();
                for (n2 = 0; n2 < n3; ++n2) {
                    drawable = l2.a.b((DrawableContainer.DrawableContainerState)drawableContainerState, (int)n2);
                    if (drawable == null) continue;
                    s4.h.q(drawable);
                }
            }
        }
    }

    public static boolean q0(int n2, Context object, String string) {
        boolean bl;
        block4: {
            object = q4.b.a((Context)object);
            object.getClass();
            object = (AppOpsManager)object.a.getSystemService("appops");
            if (object == null) break block4;
            object.checkPackage(n2, string);
            bl = true;
        }
        try {
            object = new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            throw object;
        }
        catch (SecurityException securityException) {
            bl = false;
        }
        return bl;
    }

    public static Bundle r(Parcel parcel, int n2) {
        n2 = s4.h.b0(parcel, n2);
        int n3 = parcel.dataPosition();
        if (n2 == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(n3 + n2);
        return bundle;
    }

    public static int r0(Parcel parcel) {
        int n2 = parcel.readInt();
        int n3 = s4.h.b0(parcel, n2);
        int n4 = n2;
        int n5 = parcel.dataPosition();
        if (n4 == 20293) {
            n4 = n3 + n5;
            if (n4 >= n5 && n4 <= parcel.dataSize()) {
                return n4;
            }
            throw new n4.b(a2.a.m((String)"Size read is invalid start=", (int)n5, (String)" end=", (int)n4), parcel);
        }
        throw new n4.b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(n2))), parcel);
    }

    public static Parcelable s(Parcel parcel, int n2, Parcelable.Creator creator) {
        int n3 = s4.h.b0(parcel, n2);
        n2 = parcel.dataPosition();
        if (n3 == 0) {
            return null;
        }
        creator = (Parcelable)creator.createFromParcel(parcel);
        parcel.setDataPosition(n2 + n3);
        return creator;
    }

    public static Drawable s0(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return drawable;
        }
        if (!(drawable instanceof l2.e)) {
            drawable = new l2.g(drawable);
            l2.h.e();
            return drawable;
        }
        return drawable;
    }

    public static String t(Parcel parcel, int n2) {
        n2 = s4.h.b0(parcel, n2);
        int n3 = parcel.dataPosition();
        if (n2 == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(n3 + n2);
        return string;
    }

    public static int t0(int n2) {
        for (int i2 = 0; i2 < 3; ++i2) {
            int n3 = (new int[]{1, 2, 3})[i2];
            if (n3 != 0) {
                if (n3 - 1 != n2) continue;
                return n3;
            }
            throw null;
        }
        return 1;
    }

    public static Object[] u(Parcel parcel, int n2, Parcelable.Creator objectArray) {
        n2 = s4.h.b0(parcel, n2);
        int n3 = parcel.dataPosition();
        if (n2 == 0) {
            return null;
        }
        objectArray = parcel.createTypedArray((Parcelable.Creator)objectArray);
        parcel.setDataPosition(n3 + n2);
        return objectArray;
    }

    /*
     * WARNING - combined exceptions agressively - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ClassLoader u0() {
        synchronized (h.class) {
            block33: {
                block34: {
                    if (s4.h.a != null) return s4.h.a;
                    var4 = s4.h.b;
                    var8_5 = null;
                    var7_6 = null;
                    var5_7 /* !! */  = var4;
                    if (var4 != null) ** GOTO lbl82
                    var5_7 /* !! */  = Looper.getMainLooper().getThread().getThreadGroup();
                    if (var5_7 /* !! */  != null) break block34;
                    var4 = null;
                    ** GOTO lbl77
                }
                ** synchronized (Void.class)
lbl-1000:
                // 1 sources

                {
                    try {
                        block28: {
                            var2_10 = var5_7 /* !! */ .activeGroupCount();
                            var6_11 = new ThreadGroup[var2_10];
                            var5_7 /* !! */ .enumerate((ThreadGroup[])var6_11);
                            var1_13 = 0;
                            for (var0_14 = 0; var0_14 < var2_10; ++var0_14) {
                                var4 = var6_11[var0_14];
                                if (!"dynamiteLoader".equals(var4.getName())) {
                                    continue;
                                }
                                break block28;
                            }
                            var4 = null;
                        }
                        var6_11 = var4;
                        if (var4 == null) {
                            var6_11 = new ThreadGroup((ThreadGroup)var5_7 /* !! */ , "dynamiteLoader");
                        }
                        var2_10 = var6_11.activeCount();
                        var5_7 /* !! */  = new Thread[var2_10];
                        var6_11.enumerate((Thread[])var5_7 /* !! */ );
                        ** GOTO lbl42
                    }
                    catch (Throwable var4_1) {}
                }
                throw var4_1;
                {
                    block32: {
                        catch (SecurityException var5_8) {}
                        {
                            block30: {
                                block31: {
                                    block29: {
                                        var4 = null;
                                        break block31;
lbl42:
                                        // 2 sources

                                        for (var0_14 = var1_13; var0_14 < var2_10; ++var0_14) {
                                            var4 = var5_7 /* !! */ [var0_14];
                                            var3_15 = "GmsDynamite".equals(var4.getName());
                                            if (!var3_15) {
                                                continue;
                                            }
                                            break block29;
                                        }
                                        var4 = null;
                                    }
                                    var5_7 /* !! */  = var4;
                                    if (var4 != null) break block30;
                                    try {
                                        var5_7 /* !! */  = new g((ThreadGroup)var6_11);
                                    }
                                    catch (SecurityException var5_9) {}
                                    try {
                                        var5_7 /* !! */ .setContextClassLoader(null);
                                        var5_7 /* !! */ .start();
                                        break block30;
                                    }
                                    catch (SecurityException var6_12) {
                                        var4 = var5_7 /* !! */ ;
                                        var5_7 /* !! */  = var6_12;
                                    }
                                }
                                var6_11 = var5_7 /* !! */ .getMessage();
                                var5_7 /* !! */  = new StringBuilder();
                                var5_7 /* !! */ .append("Failed to enumerate thread/threadgroup ");
                                var5_7 /* !! */ .append((String)var6_11);
                                Log.w((String)"DynamiteLoaderV2CL", (String)var5_7 /* !! */ .toString());
                                var5_7 /* !! */  = var4;
                            }
                            // MONITOREXIT @DISABLED, blocks:[3, 8, 12, 14] lbl70 : MonitorExitStatement: MONITOREXIT : java.lang.Void.class
                            var4 = var5_7 /* !! */ ;
                        }
lbl77:
                        // 3 sources

                        s4.h.b = var4;
                        var5_7 /* !! */  = var4;
                        if (var4 != null) break block32;
                        var4 = var8_5;
                        break block33;
                    }
                    ** synchronized (var5_7 /* !! */ )
                }
lbl-1000:
                // 1 sources

                {
                    try {
                        try {
                            var4 = s4.h.b.getContextClassLoader();
                        }
                        catch (SecurityException var4_4) {
                            var4 = var4_4.getMessage();
                            var6_11 = new StringBuilder();
                            var6_11.append("Failed to get thread context classloader ");
                            var6_11.append((String)var4);
                            Log.w((String)"DynamiteLoaderV2CL", (String)var6_11.toString());
                            var4 = var7_6;
                        }
                    }
                    catch (Throwable var4_3) {
                        ** GOTO lbl-1000
                    }
                }
            }
            try {
                block35: {
                    break block35;
lbl-1000:
                    // 1 sources

                    {
                        throw var4_3;
                    }
                }
                s4.h.a = var4;
                return s4.h.a;
            }
            catch (Throwable var4_2) {}
            throw var4_2;
        }
    }

    public static boolean v(File fileArray) {
        if (fileArray.isDirectory()) {
            if ((fileArray = fileArray.listFiles()) == null) {
                return false;
            }
            int n2 = fileArray.length;
            boolean bl = true;
            for (int i2 = 0; i2 < n2; ++i2) {
                bl = s4.h.v(fileArray[i2]) && bl;
            }
            return bl;
        }
        fileArray.delete();
        return true;
    }

    public static HashSet v0(SQLiteDatabase sQLiteDatabase, String string) {
        HashSet hashSet = new HashSet();
        StringBuilder stringBuilder = new StringBuilder("SELECT * FROM ");
        stringBuilder.append(string);
        stringBuilder.append(" LIMIT 0");
        sQLiteDatabase = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
        try {
            Collections.addAll(hashSet, sQLiteDatabase.getColumnNames());
            return hashSet;
        }
        finally {
            sQLiteDatabase.close();
        }
    }

    public static void w(Parcel parcel, int n2) {
        if (parcel.dataPosition() == n2) {
            return;
        }
        throw new n4.b(a2.a.k((String)"Overread allowed size end=", (int)n2), parcel);
    }

    public static void w0(Parcel parcel, int n2, int n3) {
        if (n2 == n3) {
            return;
        }
        String string = Integer.toHexString(n2);
        StringBuilder stringBuilder = new StringBuilder("Expected size ");
        stringBuilder.append(n3);
        stringBuilder.append(" got ");
        stringBuilder.append(n2);
        stringBuilder.append(" (0x");
        throw new n4.b(a2.a.q((StringBuilder)stringBuilder, (String)string, (String)")"), parcel);
    }

    public static final boolean x(int n2, int n3) {
        boolean bl = n2 == n3;
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void x0(p4 p42, SQLiteDatabase object) {
        // MONITORENTER : com.google.android.gms.internal.measurement.n0.class
        // MONITOREXIT : com.google.android.gms.internal.measurement.n0.class
        object = object.getPath();
        int n2 = m0.a;
        object = new File((String)object);
        boolean bl = ((File)object).setReadable(false, false);
        p42 = p42.i;
        if (!bl) {
            p42.d("Failed to turn off database read permission");
        }
        if (!((File)object).setWritable(false, false)) {
            p42.d("Failed to turn off database write permission");
        }
        if (!((File)object).setReadable(true, true)) {
            p42.d("Failed to turn on database read permission for owner");
        }
        if (((File)object).setWritable(true, true)) return;
        p42.d("Failed to turn on database write permission for owner");
    }

    public static final boolean y(int n2, int n3) {
        boolean bl = n2 == n3;
        return bl;
    }

    /*
     * WARNING - combined exceptions agressively - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void y0(p4 p42, SQLiteDatabase object, String string, String object2, String object3, String[] stringArray) {
        SQLiteException sQLiteException322;
        Throwable throwable222;
        HashSet hashSet;
        block14: {
            r4 r42;
            block16: {
                block15: {
                    r42 = p42.i;
                    int n2 = 0;
                    HashSet hashSet2 = null;
                    hashSet = null;
                    Cursor cursor = object.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{string}, null, null, null);
                    hashSet = cursor;
                    hashSet2 = cursor;
                    boolean bl = cursor.moveToFirst();
                    cursor.close();
                    if (bl) break block16;
                    break block15;
                    {
                        catch (Throwable throwable222) {
                            break block14;
                        }
                        catch (SQLiteException sQLiteException2) {}
                        hashSet = hashSet2;
                        {
                            r42.b((Object)string, (Object)sQLiteException2, "Error querying for table");
                            if (hashSet2 == null) break block15;
                        }
                        hashSet2.close();
                    }
                }
                object.execSQL((String)object2);
            }
            try {
                int n3;
                hashSet = s4.h.v0((SQLiteDatabase)object, string);
                object3 = object3.split(",");
                int n4 = ((Object)object3).length;
                for (n3 = 0; n3 < n4; ++n3) {
                    object2 = object3[n3];
                    if (hashSet.remove(object2)) {
                        continue;
                    }
                    object = new StringBuilder("Table ");
                    ((StringBuilder)object).append(string);
                    ((StringBuilder)object).append(" is missing required column: ");
                    ((StringBuilder)object).append((String)object2);
                    object3 = new SQLiteException(((StringBuilder)object).toString());
                    throw object3;
                }
                if (stringArray != null) {
                    for (n3 = n2; n3 < stringArray.length; n3 += 2) {
                        if (hashSet.remove(stringArray[n3])) continue;
                        object.execSQL(stringArray[n3 + 1]);
                    }
                }
                if (!hashSet.isEmpty()) {
                    r42.b((Object)string, (Object)TextUtils.join((CharSequence)", ", (Iterable)hashSet), "Table has extra columns. table, columns");
                }
                return;
            }
            catch (SQLiteException sQLiteException322) {}
        }
        if (hashSet != null) {
            hashSet.close();
        }
        throw throwable222;
        p42.f.c((Object)string, "Failed to verify columns on table that was just created");
        throw sQLiteException322;
    }

    public static final i0 z(i0 i02, i1.j j2) {
        i0 i03;
        v4.d.m((Object)i02, (String)"<this>");
        while ((i03 = i02.k()) != null) {
            i02 = i03;
            if (!((Boolean)j2.invoke((Object)i03)).booleanValue()) continue;
            return i03;
        }
        return null;
    }

    public static int z0(int n2) {
        for (int i2 = 0; i2 < 6; ++i2) {
            int n3 = (new int[]{1, 2, 3, 4, 5, 6})[i2];
            if (n3 != 0) {
                if (n3 - 1 != n2) continue;
                return n3;
            }
            throw null;
        }
        return 1;
    }

    public abstract List p(String var1, List var2);
}
