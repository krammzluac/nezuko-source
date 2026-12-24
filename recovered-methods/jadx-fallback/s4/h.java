package s4;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.lang.ClassLoader f8488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.Thread f8489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.reflect.Method f8490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f8491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static java.lang.reflect.Method f8492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f8493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static java.lang.reflect.Field f8494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f8495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static java.lang.Boolean f8496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static java.lang.Boolean f8497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static java.lang.Boolean f8498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static w0.e f8499l;

    public static final void A(g1.i0 r4, java.util.List r5) {
            d0.h r4 = r4.l()
            int r0 = r4.f3809u
            if (r0 <= 0) goto L20
            java.lang.Object[] r4 = r4.f3807s
            r1 = 0
        Lb:
            r2 = r4[r1]
            g1.i0 r2 = (g1.i0) r2
            g1.q1 r3 = J(r2)
            if (r3 == 0) goto L19
            r5.add(r3)
            goto L1c
        L19:
            A(r2, r5)
        L1c:
            int r1 = r1 + 1
            if (r1 < r0) goto Lb
        L20:
            return
    }

    public static void A0(android.os.Parcel r4, int r5, int r6) {
            int r5 = b0(r4, r5)
            if (r5 != r6) goto L7
            return
        L7:
            n4.b r0 = new n4.b
            java.lang.String r1 = java.lang.Integer.toHexString(r5)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected size "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r6 = " got "
            r2.append(r6)
            r2.append(r5)
            java.lang.String r5 = " (0x"
            r2.append(r5)
            java.lang.String r5 = ")"
            java.lang.String r5 = a2.a.q(r2, r1, r5)
            r0.<init>(r5, r4)
            throw r0
    }

    public static a8.t B(java.lang.String r9) {
            java.util.regex.Pattern r0 = a8.t.f478c
            java.util.regex.Matcher r0 = r0.matcher(r9)
            boolean r1 = r0.lookingAt()
            r2 = 34
            if (r1 == 0) goto Le0
            r1 = 1
            java.lang.String r3 = r0.group(r1)
            java.lang.String r4 = "typeSubtype.group(1)"
            v4.d.l(r3, r4)
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r5 = "Locale.US"
            v4.d.l(r4, r5)
            java.lang.String r3 = r3.toLowerCase(r4)
            java.lang.String r5 = "(this as java.lang.String).toLowerCase(locale)"
            v4.d.l(r3, r5)
            r3 = 2
            java.lang.String r6 = r0.group(r3)
            java.lang.String r7 = "typeSubtype.group(2)"
            v4.d.l(r6, r7)
            java.lang.String r4 = r6.toLowerCase(r4)
            v4.d.l(r4, r5)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.regex.Pattern r5 = a8.t.f479d
            java.util.regex.Matcher r5 = r5.matcher(r9)
            int r0 = r0.end()
        L48:
            int r6 = r9.length()
            r7 = 0
            if (r0 >= r6) goto Lc8
            int r6 = r9.length()
            r5.region(r0, r6)
            boolean r6 = r5.lookingAt()
            if (r6 == 0) goto L9c
            java.lang.String r0 = r5.group(r1)
            if (r0 != 0) goto L67
        L62:
            int r0 = r5.end()
            goto L48
        L67:
            java.lang.String r6 = r5.group(r3)
            if (r6 != 0) goto L73
            r6 = 3
            java.lang.String r6 = r5.group(r6)
            goto L95
        L73:
            java.lang.String r8 = "'"
            boolean r7 = r7.i.U0(r6, r8, r7)
            if (r7 == 0) goto L95
            boolean r7 = r6.endsWith(r8)
            if (r7 == 0) goto L95
            int r7 = r6.length()
            if (r7 <= r3) goto L95
            int r7 = r6.length()
            int r7 = r7 - r1
            java.lang.String r6 = r6.substring(r1, r7)
            java.lang.String r7 = "(this as java.lang.Strin…ing(startIndex, endIndex)"
            v4.d.l(r6, r7)
        L95:
            r4.add(r0)
            r4.add(r6)
            goto L62
        L9c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Parameter is not formatted correctly: \""
            r1.<init>(r3)
            java.lang.String r0 = r9.substring(r0)
            java.lang.String r3 = "(this as java.lang.String).substring(startIndex)"
            v4.d.l(r0, r3)
            r1.append(r0)
            java.lang.String r0 = "\" for: \""
            r1.append(r0)
            r1.append(r9)
            r1.append(r2)
            java.lang.String r9 = r1.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        Lc8:
            a8.t r0 = new a8.t
            java.lang.String[] r1 = new java.lang.String[r7]
            java.lang.Object[] r1 = r4.toArray(r1)
            if (r1 == 0) goto Ld8
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.<init>(r9, r1)
            return r0
        Ld8:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T>"
            r9.<init>(r0)
            throw r9
        Le0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No subtype found for: \""
            r0.<init>(r1)
            r0.append(r9)
            r0.append(r2)
            java.lang.String r9 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
    }

    public static android.graphics.drawable.Drawable C(android.widget.CompoundButton r4) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            if (r0 < r1) goto Lb
            android.graphics.drawable.Drawable r4 = v2.d.a(r4)
            return r4
        Lb:
            boolean r0 = s4.h.f8495h
            java.lang.String r1 = "CompoundButtonCompat"
            if (r0 != 0) goto L28
            r0 = 1
            java.lang.Class<android.widget.CompoundButton> r2 = android.widget.CompoundButton.class
            java.lang.String r3 = "mButtonDrawable"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.NoSuchFieldException -> L20
            s4.h.f8494g = r2     // Catch: java.lang.NoSuchFieldException -> L20
            r2.setAccessible(r0)     // Catch: java.lang.NoSuchFieldException -> L20
            goto L26
        L20:
            r2 = move-exception
            java.lang.String r3 = "Failed to retrieve mButtonDrawable field"
            android.util.Log.i(r1, r3, r2)
        L26:
            s4.h.f8495h = r0
        L28:
            java.lang.reflect.Field r0 = s4.h.f8494g
            r2 = 0
            if (r0 == 0) goto L3c
            java.lang.Object r4 = r0.get(r4)     // Catch: java.lang.IllegalAccessException -> L34
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4     // Catch: java.lang.IllegalAccessException -> L34
            return r4
        L34:
            r4 = move-exception
            java.lang.String r0 = "Failed to get button drawable via reflection"
            android.util.Log.i(r1, r0, r4)
            s4.h.f8494g = r2
        L3c:
            return r2
    }

    public static final float D(android.text.Layout r4, int r5, android.graphics.Paint r6) {
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            java.lang.String r0 = "paint"
            v4.d.m(r6, r0)
            float r0 = r4.getLineLeft(r5)
            l1.r r1 = l1.t.f6317a
            int r1 = r4.getEllipsisCount(r5)
            r2 = 1
            if (r1 <= 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            r3 = 0
            if (r1 == 0) goto L68
            int r1 = r4.getParagraphDirection(r5)
            if (r1 != r2) goto L68
            int r1 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r1 >= 0) goto L68
            int r1 = r4.getLineStart(r5)
            int r3 = r4.getEllipsisStart(r5)
            int r3 = r3 + r1
            float r1 = r4.getPrimaryHorizontal(r3)
            float r1 = r1 - r0
            java.lang.String r3 = "…"
            float r6 = r6.measureText(r3)
            float r6 = r6 + r1
            android.text.Layout$Alignment r5 = r4.getParagraphAlignment(r5)
            if (r5 != 0) goto L43
            goto L5c
        L43:
            int[] r1 = n1.d.f6650a
            int r5 = r5.ordinal()
            r5 = r1[r5]
            if (r5 != r2) goto L5c
            float r5 = java.lang.Math.abs(r0)
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r6
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r6
        L5a:
            float r4 = r4 + r5
            goto L67
        L5c:
            float r5 = java.lang.Math.abs(r0)
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r6
            goto L5a
        L67:
            return r4
        L68:
            return r3
    }

    public static final float E(android.text.Layout r2, int r3, android.graphics.Paint r4) {
            java.lang.String r0 = "<this>"
            v4.d.m(r2, r0)
            java.lang.String r0 = "paint"
            v4.d.m(r4, r0)
            l1.r r0 = l1.t.f6317a
            int r0 = r2.getEllipsisCount(r3)
            if (r0 <= 0) goto L78
            int r0 = r2.getParagraphDirection(r3)
            r1 = -1
            if (r0 != r1) goto L78
            int r0 = r2.getWidth()
            float r0 = (float) r0
            float r1 = r2.getLineRight(r3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L78
            int r0 = r2.getLineStart(r3)
            int r1 = r2.getEllipsisStart(r3)
            int r1 = r1 + r0
            float r0 = r2.getPrimaryHorizontal(r1)
            float r1 = r2.getLineRight(r3)
            float r1 = r1 - r0
            java.lang.String r0 = "…"
            float r4 = r4.measureText(r0)
            float r4 = r4 + r1
            android.text.Layout$Alignment r0 = r2.getParagraphAlignment(r3)
            if (r0 != 0) goto L46
            goto L66
        L46:
            int[] r1 = n1.d.f6650a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 != r1) goto L66
            int r0 = r2.getWidth()
            float r0 = (float) r0
            float r3 = r2.getLineRight(r3)
            float r0 = r0 - r3
            int r2 = r2.getWidth()
            float r2 = (float) r2
            float r2 = r2 - r4
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
        L64:
            float r0 = r0 - r2
            goto L77
        L66:
            int r0 = r2.getWidth()
            float r0 = (float) r0
            float r3 = r2.getLineRight(r3)
            float r0 = r0 - r3
            int r2 = r2.getWidth()
            float r2 = (float) r2
            float r2 = r2 - r4
            goto L64
        L77:
            return r0
        L78:
            r2 = 0
            return r2
    }

    public static int F(android.graphics.drawable.Drawable r6) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            if (r0 < r1) goto Lb
            int r6 = l2.c.a(r6)
            return r6
        Lb:
            boolean r0 = s4.h.f8493f
            java.lang.String r1 = "DrawableCompat"
            r2 = 0
            if (r0 != 0) goto L2b
            r0 = 1
            java.lang.Class<android.graphics.drawable.Drawable> r3 = android.graphics.drawable.Drawable.class
            java.lang.String r4 = "getLayoutDirection"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L23
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L23
            s4.h.f8492e = r3     // Catch: java.lang.NoSuchMethodException -> L23
            r3.setAccessible(r0)     // Catch: java.lang.NoSuchMethodException -> L23
            goto L29
        L23:
            r3 = move-exception
            java.lang.String r4 = "Failed to retrieve getLayoutDirection() method"
            android.util.Log.i(r1, r4, r3)
        L29:
            s4.h.f8493f = r0
        L2b:
            java.lang.reflect.Method r0 = s4.h.f8492e
            if (r0 == 0) goto L45
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L3c
            java.lang.Object r6 = r0.invoke(r6, r3)     // Catch: java.lang.Exception -> L3c
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Exception -> L3c
            int r6 = r6.intValue()     // Catch: java.lang.Exception -> L3c
            return r6
        L3c:
            r6 = move-exception
            java.lang.String r0 = "Failed to invoke getLayoutDirection() via reflection"
            android.util.Log.i(r1, r0, r6)
            r6 = 0
            s4.h.f8492e = r6
        L45:
            return r2
    }

    public static d0.b G(android.content.res.TypedArray r3, org.xmlpull.v1.XmlPullParser r4, android.content.res.Resources.Theme r5, java.lang.String r6, int r7) {
            boolean r4 = M(r4, r6)
            r6 = 0
            r0 = 0
            if (r4 == 0) goto L3b
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            r3.getValue(r7, r4)
            int r1 = r4.type
            r2 = 28
            if (r1 < r2) goto L22
            r2 = 31
            if (r1 > r2) goto L22
            int r3 = r4.data
            d0.b r4 = new d0.b
            r4.<init>(r6, r6, r3)
            return r4
        L22:
            android.content.res.Resources r4 = r3.getResources()
            int r3 = r3.getResourceId(r7, r0)
            d0.b r3 = d0.b.a(r4, r3, r5)     // Catch: java.lang.Exception -> L2f
            goto L38
        L2f:
            r3 = move-exception
            java.lang.String r4 = "ComplexColorCompat"
            java.lang.String r5 = "Failed to inflate ComplexColor."
            android.util.Log.e(r4, r5, r3)
            r3 = r6
        L38:
            if (r3 == 0) goto L3b
            return r3
        L3b:
            d0.b r3 = new d0.b
            r3.<init>(r6, r6, r0)
            return r3
    }

    public static java.lang.String H(android.content.res.TypedArray r0, android.content.res.XmlResourceParser r1, java.lang.String r2, int r3) {
            boolean r1 = M(r1, r2)
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            java.lang.String r0 = r0.getString(r3)
            return r0
    }

    public static final g1.q1 I(g1.i0 r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            g1.x0 r1 = r1.P
            n0.n r1 = r1.f4611e
            int r0 = r1.f6641u
            r0 = r0 & 8
            if (r0 == 0) goto L30
        Lf:
            if (r1 == 0) goto L30
            int r0 = r1.f6640t
            r0 = r0 & 8
            if (r0 == 0) goto L27
            boolean r0 = r1 instanceof g1.q1
            if (r0 == 0) goto L27
            r0 = r1
            g1.q1 r0 = (g1.q1) r0
            i1.f r0 = r0.h()
            boolean r0 = r0.f5173t
            if (r0 == 0) goto L27
            goto L31
        L27:
            int r0 = r1.f6641u
            r0 = r0 & 8
            if (r0 == 0) goto L30
            n0.n r1 = r1.f6643w
            goto Lf
        L30:
            r1 = 0
        L31:
            g1.q1 r1 = (g1.q1) r1
            return r1
    }

    public static final g1.q1 J(g1.i0 r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            g1.x0 r1 = r1.P
            n0.n r1 = r1.f4611e
            int r0 = r1.f6641u
            r0 = r0 & 8
            if (r0 == 0) goto L25
        Lf:
            if (r1 == 0) goto L25
            int r0 = r1.f6640t
            r0 = r0 & 8
            if (r0 == 0) goto L1c
            boolean r0 = r1 instanceof g1.q1
            if (r0 == 0) goto L1c
            goto L26
        L1c:
            int r0 = r1.f6641u
            r0 = r0 & 8
            if (r0 == 0) goto L25
            n0.n r1 = r1.f6643w
            goto Lf
        L25:
            r1 = 0
        L26:
            g1.q1 r1 = (g1.q1) r1
            return r1
    }

    public static final long K(double r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            float r2 = (float) r2
            long r2 = U(r2, r0)
            return r2
    }

    public static final long L(int r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            float r2 = (float) r2
            long r0 = U(r2, r0)
            return r0
    }

    public static boolean M(org.xmlpull.v1.XmlPullParser r1, java.lang.String r2) {
            java.lang.String r0 = "http://schemas.android.com/apk/res/android"
            java.lang.String r1 = r1.getAttributeValue(r0, r2)
            if (r1 == 0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
    }

    public static final boolean N(i1.k r2) {
            i1.f r0 = r2.g()
            i1.q r1 = i1.n.f5200f
            java.lang.Object r0 = a6.b.w(r0, r1)
            if (r0 != 0) goto L1b
            i1.f r2 = r2.g()
            i1.q r0 = i1.n.f5199e
            java.lang.Object r2 = a6.b.w(r2, r0)
            if (r2 == 0) goto L19
            goto L1b
        L19:
            r2 = 0
            goto L1c
        L1b:
            r2 = 1
        L1c:
            return r2
    }

    public static int O(int r3) {
            r0 = 1
            if (r3 == r0) goto L39
            r1 = 2
            if (r3 == r1) goto L38
            r0 = 4
            if (r3 == r0) goto L37
            r1 = 8
            if (r3 == r1) goto L35
            r2 = 16
            if (r3 == r2) goto L34
            r0 = 32
            if (r3 == r0) goto L32
            r0 = 64
            if (r3 == r0) goto L30
            r0 = 128(0x80, float:1.8E-43)
            if (r3 == r0) goto L2e
            r0 = 256(0x100, float:3.59E-43)
            if (r3 != r0) goto L22
            return r1
        L22:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "type needs to be >= FIRST and <= LAST, type="
            java.lang.String r3 = a2.a.k(r1, r3)
            r0.<init>(r3)
            throw r0
        L2e:
            r3 = 7
            return r3
        L30:
            r3 = 6
            return r3
        L32:
            r3 = 5
            return r3
        L34:
            return r0
        L35:
            r3 = 3
            return r3
        L37:
            return r1
        L38:
            return r0
        L39:
            r3 = 0
            return r3
    }

    public static boolean P(android.content.Context r3, int r4) {
            java.lang.String r0 = "com.google.android.gms"
            boolean r4 = q0(r4, r3, r0)
            r1 = 0
            if (r4 != 0) goto La
            goto L4c
        La:
            android.content.pm.PackageManager r4 = r3.getPackageManager()
            r2 = 64
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r0, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3e
            k4.g r3 = k4.g.a(r3)
            r3.getClass()
            if (r4 != 0) goto L1e
            goto L3d
        L1e:
            boolean r0 = k4.g.d(r4, r1)
            r2 = 1
            if (r0 == 0) goto L27
        L25:
            r1 = 1
            goto L3d
        L27:
            boolean r4 = k4.g.d(r4, r2)
            if (r4 == 0) goto L3d
            android.content.Context r3 = r3.f6088a
            boolean r3 = k4.f.a(r3)
            if (r3 == 0) goto L36
            goto L25
        L36:
            java.lang.String r3 = "GoogleSignatureVerifier"
            java.lang.String r4 = "Test-keys aren't accepted on this build."
            android.util.Log.w(r3, r4)
        L3d:
            return r1
        L3e:
            r3 = 3
            java.lang.String r4 = "UidVerifier"
            boolean r3 = android.util.Log.isLoggable(r4, r3)
            if (r3 == 0) goto L4c
            java.lang.String r3 = "Package manager can't find google play services package, defaulting to false"
            android.util.Log.d(r4, r3)
        L4c:
            return r1
    }

    public static final boolean Q(b1.q r5, long r6) {
            java.lang.String r0 = "$this$isOutOfBounds"
            v4.d.m(r5, r0)
            long r0 = r5.f2216c
            float r5 = r0.c.c(r0)
            float r0 = r0.c.d(r0)
            r1 = 32
            long r1 = r6 >> r1
            int r2 = (int) r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r3
            int r7 = (int) r6
            r6 = 0
            int r1 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r1 < 0) goto L31
            float r1 = (float) r2
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 > 0) goto L31
            int r5 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r5 < 0) goto L31
            float r5 = (float) r7
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 <= 0) goto L2f
            goto L31
        L2f:
            r5 = 0
            goto L32
        L31:
            r5 = 1
        L32:
            return r5
    }

    public static final boolean R(b1.q r7, long r8, long r10) {
            java.lang.String r0 = "$this$isOutOfBounds"
            v4.d.m(r7, r0)
            int r0 = r7.f2221h
            r1 = 1
            boolean r0 = i8.d.x(r0, r1)
            if (r0 != 0) goto L13
            boolean r7 = Q(r7, r8)
            return r7
        L13:
            long r2 = r7.f2216c
            float r7 = r0.c.c(r2)
            float r0 = r0.c.d(r2)
            float r2 = r0.f.d(r10)
            float r2 = -r2
            r3 = 32
            long r3 = r8 >> r3
            int r4 = (int) r3
            float r3 = (float) r4
            float r4 = r0.f.d(r10)
            float r4 = r4 + r3
            float r3 = r0.f.b(r10)
            float r3 = -r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r5
            int r9 = (int) r8
            float r8 = (float) r9
            float r9 = r0.f.b(r10)
            float r9 = r9 + r8
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 < 0) goto L51
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 > 0) goto L51
            int r7 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r7 < 0) goto L51
            int r7 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r7 <= 0) goto L50
            goto L51
        L50:
            r1 = 0
        L51:
            return r1
    }

    public static final boolean S(long r3) {
            w1.k[] r0 = w1.j.f9616b
            r0 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r3 = r3 & r0
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 != 0) goto L10
            r3 = 1
            goto L11
        L10:
            r3 = 0
        L11:
            return r3
    }

    public static android.content.res.TypedArray T(android.content.res.Resources r0, android.content.res.Resources.Theme r1, android.util.AttributeSet r2, int[] r3) {
            if (r1 != 0) goto L7
            android.content.res.TypedArray r0 = r0.obtainAttributes(r2, r3)
            return r0
        L7:
            r0 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r2, r3, r0, r0)
            return r0
    }

    public static final long U(float r4, long r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r5 | r0
            w1.k[] r6 = w1.j.f9616b
            return r4
    }

    public static final boolean V(java.lang.String r1) {
            java.lang.String r0 = "method"
            v4.d.m(r1, r0)
            java.lang.String r0 = "GET"
            boolean r0 = v4.d.c(r1, r0)
            if (r0 != 0) goto L17
            java.lang.String r0 = "HEAD"
            boolean r1 = v4.d.c(r1, r0)
            if (r1 != 0) goto L17
            r1 = 1
            goto L18
        L17:
            r1 = 0
        L18:
            return r1
    }

    public static final long W(b1.q r4, boolean r5) {
            long r0 = r4.f2219f
            long r2 = r4.f2216c
            long r0 = r0.c.e(r2, r0)
            if (r5 != 0) goto L14
            boolean r4 = r4.b()
            if (r4 == 0) goto L14
            int r4 = r0.c.f7786e
            long r0 = r0.c.f7783b
        L14:
            return r0
    }

    public static boolean X(android.os.Parcel r1, int r2) {
            r0 = 4
            A0(r1, r2, r0)
            int r1 = r1.readInt()
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public static android.os.IBinder Y(android.os.Parcel r2, int r3) {
            int r3 = b0(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            android.os.IBinder r1 = r2.readStrongBinder()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static int Z(android.os.Parcel r1, int r2) {
            r0 = 4
            A0(r1, r2, r0)
            int r1 = r1.readInt()
            return r1
    }

    public static final w1.c a(android.content.Context r2) {
            java.lang.String r0 = "context"
            v4.d.m(r2, r0)
            android.content.res.Resources r0 = r2.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            float r2 = r2.fontScale
            w1.c r1 = new w1.c
            r1.<init>(r0, r2)
            return r1
    }

    public static long a0(android.os.Parcel r1, int r2) {
            r0 = 8
            A0(r1, r2, r0)
            long r1 = r1.readLong()
            return r1
    }

    public static final long b(float r4, float r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = w1.e.f9604c
            return r4
    }

    public static int b0(android.os.Parcel r2, int r3) {
            r0 = -65536(0xffffffffffff0000, float:NaN)
            r1 = r3 & r0
            if (r1 == r0) goto La
            int r2 = r3 >> 16
            char r2 = (char) r2
            return r2
        La:
            int r2 = r2.readInt()
            return r2
    }

    public static final long c(float r4, float r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = w1.f.f9608c
            return r4
    }

    public static final float c0(long r4, float r6, w1.b r7) {
            long r0 = w1.j.b(r4)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = w1.k.a(r0, r2)
            if (r2 == 0) goto L14
            float r4 = r7.s(r4)
            goto L28
        L14:
            r2 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r7 = w1.k.a(r0, r2)
            if (r7 == 0) goto L26
            float r4 = w1.j.c(r4)
            float r4 = r4 * r6
            goto L28
        L26:
            r4 = 2143289344(0x7fc00000, float:NaN)
        L28:
            return r4
    }

    public static final long d(int r4, int r5) {
            r0 = 93
            java.lang.String r1 = ", end: "
            if (r4 < 0) goto L38
            if (r5 < 0) goto L17
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = k1.y.f5890c
            return r4
        L17:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "end cannot be negative. [start: "
            r2.<init>(r3)
            r2.append(r4)
            r2.append(r1)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "start cannot be negative. [start: "
            r2.<init>(r3)
            r2.append(r4)
            r2.append(r1)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public static final void d0(android.view.View r1, t3.e r2) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            r0 = 2131296921(0x7f090299, float:1.8211772E38)
            r1.setTag(r0, r2)
            return
    }

    public static final boolean e(k1.z r2) {
            k1.p r2 = r2.f5895c
            r0 = 0
            if (r2 == 0) goto Lf
            k1.o r2 = r2.f5818a
            if (r2 == 0) goto Lf
            k1.f r2 = new k1.f
            r2.<init>(r0)
            goto L10
        Lf:
            r2 = 0
        L10:
            r1 = 1
            if (r2 != 0) goto L14
            goto L19
        L14:
            int r2 = r2.f5777a
            if (r2 != r1) goto L19
            r0 = 1
        L19:
            r2 = r0 ^ 1
            return r2
    }

    public static final void e0(s2.k r8, i1.k r9) {
            i1.f r0 = r9.g()
            i1.q r1 = i1.n.f5200f
            java.lang.Object r0 = a6.b.w(r0, r1)
            a2.a.v(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            i1.f r1 = r9.g()
            i1.q r2 = i1.n.f5199e
            java.lang.Object r1 = a6.b.w(r1, r2)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L43
            java.util.List r9 = r9.f(r3, r2)
            int r1 = r9.size()
            r4 = 0
        L29:
            if (r4 >= r1) goto L43
            java.lang.Object r5 = r9.get(r4)
            i1.k r5 = (i1.k) r5
            i1.f r6 = r5.g()
            i1.q r7 = i1.n.f5215u
            boolean r6 = r6.b(r7)
            if (r6 == 0) goto L40
            r0.add(r5)
        L40:
            int r4 = r4 + 1
            goto L29
        L43:
            boolean r9 = r0.isEmpty()
            r9 = r9 ^ r2
            if (r9 == 0) goto L65
            boolean r9 = i(r0)
            if (r9 == 0) goto L52
            r1 = 1
            goto L56
        L52:
            int r1 = r0.size()
        L56:
            if (r9 == 0) goto L5c
            int r2 = r0.size()
        L5c:
            android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r9 = android.view.accessibility.AccessibilityNodeInfo.CollectionInfo.obtain(r1, r2, r3, r3)
            android.view.accessibility.AccessibilityNodeInfo r8 = r8.f8467a
            r8.setCollectionInfo(r9)
        L65:
            return
    }

    public static void f(a2.f r36, y1.d r37, java.util.ArrayList r38, int r39) {
            r0 = r36
            r10 = r37
            r11 = r38
            r12 = 2
            if (r39 != 0) goto L12
            int r1 = r0.f215y0
            a2.c[] r2 = r0.B0
            r14 = r1
            r15 = r2
            r16 = 0
            goto L1a
        L12:
            int r1 = r0.f216z0
            a2.c[] r2 = r0.A0
            r14 = r1
            r15 = r2
            r16 = 2
        L1a:
            r9 = 0
        L1b:
            if (r9 >= r14) goto L709
            r1 = r15[r9]
            boolean r2 = r1.f157q
            a2.e r8 = r1.f141a
            r3 = 3
            r4 = 1
            r7 = 8
            r17 = 0
            if (r2 != 0) goto L154
            int r2 = r1.f152l
            int r6 = r2 * 2
            r13 = r8
            r20 = r13
            r18 = 0
        L34:
            if (r18 != 0) goto L11e
            int r5 = r1.f149i
            int r5 = r5 + r4
            r1.f149i = r5
            a2.e[] r5 = r13.f190l0
            r5[r2] = r17
            a2.e[] r5 = r13.f188k0
            r5[r2] = r17
            int r5 = r13.f178f0
            a2.d[] r4 = r13.P
            if (r5 == r7) goto Leb
            r13.k(r2)
            r5 = r4[r6]
            r5.e()
            int r5 = r6 + 1
            r23 = r4[r5]
            r23.e()
            r23 = r4[r6]
            r23.e()
            r5 = r4[r5]
            r5.e()
            a2.e r5 = r1.f142b
            if (r5 != 0) goto L68
            r1.f142b = r13
        L68:
            r1.f144d = r13
            int[] r5 = r13.f196o0
            r5 = r5[r2]
            if (r5 != r3) goto Leb
            int[] r7 = r13.f200s
            r7 = r7[r2]
            if (r7 == 0) goto L7e
            if (r7 == r3) goto L7e
            if (r7 != r12) goto L7b
            goto L7e
        L7b:
            r25 = r9
            goto Lcf
        L7e:
            int r12 = r1.f150j
            r22 = 1
            int r12 = r12 + 1
            r1.f150j = r12
            float[] r12 = r13.f186j0
            r12 = r12[r2]
            r21 = 0
            int r24 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            if (r24 <= 0) goto L95
            float r3 = r1.f151k
            float r3 = r3 + r12
            r1.f151k = r3
        L95:
            int r3 = r13.f178f0
            r25 = r9
            r9 = 8
            if (r3 == r9) goto Lbf
            r3 = 3
            if (r5 != r3) goto Lbf
            if (r7 == 0) goto La4
            if (r7 != r3) goto Lbf
        La4:
            r3 = 0
            int r5 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            r3 = 1
            if (r5 >= 0) goto Lad
            r1.f154n = r3
            goto Laf
        Lad:
            r1.f155o = r3
        Laf:
            java.util.ArrayList r3 = r1.f148h
            if (r3 != 0) goto Lba
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.f148h = r3
        Lba:
            java.util.ArrayList r3 = r1.f148h
            r3.add(r13)
        Lbf:
            a2.e r3 = r1.f146f
            if (r3 != 0) goto Lc5
            r1.f146f = r13
        Lc5:
            a2.e r3 = r1.f147g
            if (r3 == 0) goto Lcd
            a2.e[] r3 = r3.f188k0
            r3[r2] = r13
        Lcd:
            r1.f147g = r13
        Lcf:
            if (r2 != 0) goto Ldd
            int r3 = r13.f198q
            if (r3 == 0) goto Ld6
            goto Le8
        Ld6:
            int r3 = r13.f201t
            if (r3 != 0) goto Le8
            int r3 = r13.f202u
            goto Le8
        Ldd:
            int r3 = r13.f199r
            if (r3 == 0) goto Le2
            goto Le8
        Le2:
            int r3 = r13.f204w
            if (r3 != 0) goto Le8
            int r3 = r13.f205x
        Le8:
            r3 = r20
            goto Lee
        Leb:
            r25 = r9
            goto Le8
        Lee:
            if (r3 == r13) goto Lf4
            a2.e[] r3 = r3.f190l0
            r3[r2] = r13
        Lf4:
            int r3 = r6 + 1
            r3 = r4[r3]
            a2.d r3 = r3.f163f
            if (r3 == 0) goto L10a
            a2.e r3 = r3.f161d
            a2.d[] r4 = r3.P
            r4 = r4[r6]
            a2.d r4 = r4.f163f
            if (r4 == 0) goto L10a
            a2.e r4 = r4.f161d
            if (r4 == r13) goto L10c
        L10a:
            r3 = r17
        L10c:
            if (r3 == 0) goto L10f
            goto L112
        L10f:
            r3 = r13
            r18 = 1
        L112:
            r20 = r13
            r9 = r25
            r4 = 1
            r7 = 8
            r12 = 2
            r13 = r3
            r3 = 3
            goto L34
        L11e:
            r25 = r9
            a2.e r3 = r1.f142b
            if (r3 == 0) goto L12b
            a2.d[] r3 = r3.P
            r3 = r3[r6]
            r3.e()
        L12b:
            a2.e r3 = r1.f144d
            if (r3 == 0) goto L138
            int r6 = r6 + 1
            a2.d[] r3 = r3.P
            r3 = r3[r6]
            r3.e()
        L138:
            r1.f143c = r13
            if (r2 != 0) goto L143
            boolean r2 = r1.f153m
            if (r2 == 0) goto L143
            r1.f145e = r13
            goto L145
        L143:
            r1.f145e = r8
        L145:
            boolean r2 = r1.f155o
            if (r2 == 0) goto L14f
            boolean r2 = r1.f154n
            if (r2 == 0) goto L14f
            r2 = 1
            goto L150
        L14f:
            r2 = 0
        L150:
            r1.f156p = r2
        L152:
            r2 = 1
            goto L157
        L154:
            r25 = r9
            goto L152
        L157:
            r1.f157q = r2
            if (r11 == 0) goto L16c
            boolean r2 = r11.contains(r8)
            if (r2 == 0) goto L162
            goto L16c
        L162:
            r30 = r14
            r31 = r15
            r23 = r25
            r19 = 0
            goto L6fc
        L16c:
            a2.e r12 = r1.f143c
            a2.e r13 = r1.f142b
            a2.e r9 = r1.f144d
            a2.e r2 = r1.f145e
            float r3 = r1.f151k
            int[] r4 = r0.f196o0
            r4 = r4[r39]
            r7 = 2
            if (r4 != r7) goto L17f
            r4 = 1
            goto L180
        L17f:
            r4 = 0
        L180:
            if (r39 != 0) goto L19f
            int r5 = r2.f182h0
            r6 = 1
            if (r5 != 0) goto L18a
            r22 = 1
            goto L18c
        L18a:
            r22 = 0
        L18c:
            if (r5 != r6) goto L191
            r18 = 1
            goto L193
        L191:
            r18 = 0
        L193:
            if (r5 != r7) goto L197
            r5 = 1
            goto L198
        L197:
            r5 = 0
        L198:
            r26 = r3
            r7 = r8
            r20 = r22
        L19d:
            r6 = 0
            goto L1bb
        L19f:
            r6 = 1
            int r5 = r2.f184i0
            if (r5 != 0) goto L1a7
            r18 = 1
            goto L1a9
        L1a7:
            r18 = 0
        L1a9:
            if (r5 != r6) goto L1ad
            r6 = 1
            goto L1ae
        L1ad:
            r6 = 0
        L1ae:
            if (r5 != r7) goto L1b2
            r5 = 1
            goto L1b3
        L1b2:
            r5 = 0
        L1b3:
            r26 = r3
            r7 = r8
            r20 = r18
            r18 = r6
            goto L19d
        L1bb:
            a2.d[] r3 = r0.P
            if (r6 != 0) goto L29b
            a2.d[] r11 = r7.P
            r11 = r11[r16]
            if (r5 == 0) goto L1c8
            r27 = 1
            goto L1ca
        L1c8:
            r27 = 4
        L1ca:
            int r28 = r11.e()
            r29 = r6
            int[] r6 = r7.f196o0
            r30 = r14
            r14 = r6[r39]
            r31 = r15
            r15 = 3
            if (r14 != r15) goto L1e3
            int[] r14 = r7.f200s
            r14 = r14[r39]
            if (r14 != 0) goto L1e3
            r14 = 1
            goto L1e4
        L1e3:
            r14 = 0
        L1e4:
            a2.d r15 = r11.f163f
            if (r15 == 0) goto L1f0
            if (r7 == r8) goto L1f0
            int r15 = r15.e()
            int r28 = r15 + r28
        L1f0:
            r15 = r28
            if (r5 == 0) goto L1fd
            if (r7 == r8) goto L1fd
            if (r7 == r13) goto L1fd
            r28 = r2
            r27 = 8
            goto L1ff
        L1fd:
            r28 = r2
        L1ff:
            a2.d r2 = r11.f163f
            if (r2 == 0) goto L23d
            if (r7 != r13) goto L212
            r32 = r8
            y1.g r8 = r11.f166i
            y1.g r2 = r2.f166i
            r33 = r1
            r1 = 6
            r10.f(r8, r2, r15, r1)
            goto L21f
        L212:
            r33 = r1
            r32 = r8
            y1.g r1 = r11.f166i
            y1.g r2 = r2.f166i
            r8 = 8
            r10.f(r1, r2, r15, r8)
        L21f:
            if (r14 == 0) goto L225
            if (r5 != 0) goto L225
            r27 = 5
        L225:
            if (r7 != r13) goto L231
            if (r5 == 0) goto L231
            boolean[] r1 = r7.R
            boolean r1 = r1[r39]
            if (r1 == 0) goto L231
            r1 = 5
            goto L233
        L231:
            r1 = r27
        L233:
            y1.g r2 = r11.f166i
            a2.d r8 = r11.f163f
            y1.g r8 = r8.f166i
            r10.e(r2, r8, r15, r1)
            goto L241
        L23d:
            r33 = r1
            r32 = r8
        L241:
            a2.d[] r1 = r7.P
            if (r4 == 0) goto L26e
            int r2 = r7.f178f0
            r8 = 8
            if (r2 == r8) goto L260
            r2 = r6[r39]
            r6 = 3
            if (r2 != r6) goto L260
            int r2 = r16 + 1
            r2 = r1[r2]
            y1.g r2 = r2.f166i
            r6 = r1[r16]
            y1.g r6 = r6.f166i
            r8 = 0
            r11 = 5
            r10.f(r2, r6, r8, r11)
            goto L261
        L260:
            r8 = 0
        L261:
            r2 = r1[r16]
            y1.g r2 = r2.f166i
            r3 = r3[r16]
            y1.g r3 = r3.f166i
            r6 = 8
            r10.f(r2, r3, r8, r6)
        L26e:
            int r2 = r16 + 1
            r1 = r1[r2]
            a2.d r1 = r1.f163f
            if (r1 == 0) goto L284
            a2.e r1 = r1.f161d
            a2.d[] r2 = r1.P
            r2 = r2[r16]
            a2.d r2 = r2.f163f
            if (r2 == 0) goto L284
            a2.e r2 = r2.f161d
            if (r2 == r7) goto L286
        L284:
            r1 = r17
        L286:
            if (r1 == 0) goto L28c
            r7 = r1
            r6 = r29
            goto L28d
        L28c:
            r6 = 1
        L28d:
            r11 = r38
            r2 = r28
            r14 = r30
            r15 = r31
            r8 = r32
            r1 = r33
            goto L1bb
        L29b:
            r33 = r1
            r28 = r2
            r32 = r8
            r30 = r14
            r31 = r15
            if (r9 == 0) goto L302
            a2.d[] r1 = r12.P
            int r2 = r16 + 1
            r1 = r1[r2]
            a2.d r1 = r1.f163f
            if (r1 == 0) goto L302
            a2.d[] r1 = r9.P
            r1 = r1[r2]
            int[] r6 = r9.f196o0
            r6 = r6[r39]
            r7 = 3
            if (r6 != r7) goto L2d8
            int[] r6 = r9.f200s
            r6 = r6[r39]
            if (r6 != 0) goto L2d8
            if (r5 != 0) goto L2d8
            a2.d r6 = r1.f163f
            a2.e r7 = r6.f161d
            if (r7 != r0) goto L2d8
            y1.g r7 = r1.f166i
            y1.g r6 = r6.f166i
            int r8 = r1.e()
            int r8 = -r8
            r11 = 5
            r10.e(r7, r6, r8, r11)
            goto L2ee
        L2d8:
            r11 = 5
            if (r5 == 0) goto L2ee
            a2.d r6 = r1.f163f
            a2.e r7 = r6.f161d
            if (r7 != r0) goto L2ee
            y1.g r7 = r1.f166i
            y1.g r6 = r6.f166i
            int r8 = r1.e()
            int r8 = -r8
            r14 = 4
            r10.e(r7, r6, r8, r14)
        L2ee:
            y1.g r6 = r1.f166i
            a2.d[] r7 = r12.P
            r2 = r7[r2]
            a2.d r2 = r2.f163f
            y1.g r2 = r2.f166i
            int r1 = r1.e()
            int r1 = -r1
            r7 = 6
            r10.g(r6, r2, r1, r7)
            goto L303
        L302:
            r11 = 5
        L303:
            if (r4 == 0) goto L31a
            int r1 = r16 + 1
            r2 = r3[r1]
            y1.g r2 = r2.f166i
            a2.d[] r3 = r12.P
            r1 = r3[r1]
            y1.g r3 = r1.f166i
            int r1 = r1.e()
            r4 = 8
            r10.f(r2, r3, r1, r4)
        L31a:
            r1 = r33
            java.util.ArrayList r2 = r1.f148h
            if (r2 == 0) goto L42b
            int r3 = r2.size()
            r4 = 1
            if (r3 <= r4) goto L42b
            boolean r6 = r1.f154n
            if (r6 == 0) goto L333
            boolean r6 = r1.f156p
            if (r6 != 0) goto L333
            int r6 = r1.f150j
            float r6 = (float) r6
            goto L335
        L333:
            r6 = r26
        L335:
            r14 = r17
            r7 = 0
            r8 = 0
        L339:
            if (r8 >= r3) goto L42b
            java.lang.Object r15 = r2.get(r8)
            a2.e r15 = (a2.e) r15
            float[] r4 = r15.f186j0
            r4 = r4[r39]
            a2.d[] r11 = r15.P
            r21 = 0
            int r24 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r24 >= 0) goto L36a
            boolean r4 = r1.f156p
            if (r4 == 0) goto L363
            int r0 = r16 + 1
            r0 = r11[r0]
            y1.g r0 = r0.f166i
            r4 = r11[r16]
            y1.g r4 = r4.f166i
            r11 = 0
            r15 = 4
            r10.e(r0, r4, r11, r15)
            r24 = 4
            goto L381
        L363:
            r24 = 4
            r4 = 1065353216(0x3f800000, float:1.0)
        L367:
            r21 = 0
            goto L36d
        L36a:
            r24 = 4
            goto L367
        L36d:
            int r26 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r26 != 0) goto L38b
            int r0 = r16 + 1
            r0 = r11[r0]
            y1.g r0 = r0.f166i
            r4 = r11[r16]
            y1.g r4 = r4.f166i
            r11 = 0
            r15 = 8
            r10.e(r0, r4, r11, r15)
        L381:
            r21 = r1
            r29 = r2
            r27 = r3
            r19 = 0
            goto L41d
        L38b:
            r19 = 0
            if (r14 == 0) goto L412
            a2.d[] r14 = r14.P
            r0 = r14[r16]
            y1.g r0 = r0.f166i
            int r27 = r16 + 1
            r14 = r14[r27]
            y1.g r14 = r14.f166i
            r29 = r2
            r2 = r11[r16]
            y1.g r2 = r2.f166i
            r11 = r11[r27]
            y1.g r11 = r11.f166i
            r27 = r3
            y1.c r3 = r37.l()
            r33 = r15
            r15 = 0
            r3.f10707b = r15
            r21 = r1
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r34 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r34 == 0) goto L3bc
            int r34 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r34 != 0) goto L3bf
        L3bc:
            r15 = 1065353216(0x3f800000, float:1.0)
            goto L3fc
        L3bf:
            int r34 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r34 != 0) goto L3d0
            y1.b r2 = r3.f10709d
            r7 = 1065353216(0x3f800000, float:1.0)
            r2.g(r0, r7)
            y1.b r0 = r3.f10709d
            r0.g(r14, r1)
            goto L40e
        L3d0:
            r15 = 1065353216(0x3f800000, float:1.0)
            if (r26 != 0) goto L3df
            y1.b r0 = r3.f10709d
            r0.g(r2, r15)
            y1.b r0 = r3.f10709d
            r0.g(r11, r1)
            goto L40e
        L3df:
            float r7 = r7 / r6
            float r26 = r4 / r6
            float r7 = r7 / r26
            y1.b r1 = r3.f10709d
            r1.g(r0, r15)
            y1.b r0 = r3.f10709d
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.g(r14, r1)
            y1.b r0 = r3.f10709d
            r0.g(r11, r7)
            y1.b r0 = r3.f10709d
            float r1 = -r7
        L3f8:
            r0.g(r2, r1)
            goto L40e
        L3fc:
            y1.b r7 = r3.f10709d
            r7.g(r0, r15)
            y1.b r0 = r3.f10709d
            r0.g(r14, r1)
            y1.b r0 = r3.f10709d
            r0.g(r11, r15)
            y1.b r0 = r3.f10709d
            goto L3f8
        L40e:
            r10.c(r3)
            goto L41a
        L412:
            r21 = r1
            r29 = r2
            r27 = r3
            r33 = r15
        L41a:
            r7 = r4
            r14 = r33
        L41d:
            int r8 = r8 + 1
            r4 = 1
            r11 = 5
            r0 = r36
            r1 = r21
            r3 = r27
            r2 = r29
            goto L339
        L42b:
            r21 = r1
            r19 = 0
            r24 = 4
            if (r13 == 0) goto L43a
            if (r13 == r9) goto L437
            if (r5 == 0) goto L43a
        L437:
            r0 = r32
            goto L441
        L43a:
            r14 = r9
            r15 = r25
            r0 = r32
            r11 = 2
            goto L498
        L441:
            a2.d[] r0 = r0.P
            r0 = r0[r16]
            a2.d[] r1 = r12.P
            int r2 = r16 + 1
            r1 = r1[r2]
            a2.d r0 = r0.f163f
            if (r0 == 0) goto L453
            y1.g r0 = r0.f166i
            r3 = r0
            goto L455
        L453:
            r3 = r17
        L455:
            a2.d r0 = r1.f163f
            if (r0 == 0) goto L45d
            y1.g r0 = r0.f166i
            r6 = r0
            goto L45f
        L45d:
            r6 = r17
        L45f:
            a2.d[] r0 = r13.P
            r0 = r0[r16]
            if (r9 == 0) goto L469
            a2.d[] r1 = r9.P
            r1 = r1[r2]
        L469:
            if (r3 == 0) goto L490
            if (r6 == 0) goto L490
            r2 = r28
            if (r39 != 0) goto L475
            float r2 = r2.f172c0
        L473:
            r5 = r2
            goto L478
        L475:
            float r2 = r2.f174d0
            goto L473
        L478:
            int r4 = r0.e()
            int r8 = r1.e()
            y1.g r2 = r0.f166i
            y1.g r7 = r1.f166i
            r0 = 7
            r1 = r37
            r11 = 2
            r14 = r9
            r15 = r25
            r9 = r0
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L494
        L490:
            r14 = r9
            r15 = r25
            r11 = 2
        L494:
            r23 = r15
            goto L6a0
        L498:
            if (r20 == 0) goto L57b
            if (r13 == 0) goto L57b
            r1 = r21
            int r2 = r1.f150j
            if (r2 <= 0) goto L4a9
            int r1 = r1.f149i
            if (r1 != r2) goto L4a9
            r22 = 1
            goto L4ab
        L4a9:
            r22 = 0
        L4ab:
            r8 = r13
            r9 = r8
        L4ad:
            if (r9 == 0) goto L494
            a2.e[] r1 = r9.f190l0
            r1 = r1[r39]
            r7 = r1
        L4b4:
            if (r7 == 0) goto L4c1
            int r1 = r7.f178f0
            r6 = 8
            if (r1 != r6) goto L4c3
            a2.e[] r1 = r7.f190l0
            r7 = r1[r39]
            goto L4b4
        L4c1:
            r6 = 8
        L4c3:
            if (r7 != 0) goto L4cf
            if (r9 != r14) goto L4c8
            goto L4cf
        L4c8:
            r21 = r7
            r23 = r8
            r11 = r9
            goto L56c
        L4cf:
            a2.d[] r1 = r9.P
            r2 = r1[r16]
            y1.g r3 = r2.f166i
            a2.d r4 = r2.f163f
            if (r4 == 0) goto L4dc
            y1.g r4 = r4.f166i
            goto L4de
        L4dc:
            r4 = r17
        L4de:
            if (r8 == r9) goto L4e9
            a2.d[] r4 = r8.P
            int r5 = r16 + 1
            r4 = r4[r5]
        L4e6:
            y1.g r4 = r4.f166i
            goto L4f6
        L4e9:
            if (r9 != r13) goto L4f6
            a2.d[] r4 = r0.P
            r4 = r4[r16]
            a2.d r4 = r4.f163f
            if (r4 == 0) goto L4f4
            goto L4e6
        L4f4:
            r4 = r17
        L4f6:
            int r2 = r2.e()
            int r5 = r16 + 1
            r21 = r1[r5]
            int r21 = r21.e()
            if (r7 == 0) goto L50b
            a2.d[] r6 = r7.P
            r6 = r6[r16]
        L508:
            y1.g r11 = r6.f166i
            goto L516
        L50b:
            a2.d[] r6 = r12.P
            r6 = r6[r5]
            a2.d r6 = r6.f163f
            if (r6 == 0) goto L514
            goto L508
        L514:
            r11 = r17
        L516:
            r1 = r1[r5]
            y1.g r1 = r1.f166i
            if (r6 == 0) goto L522
            int r6 = r6.e()
            int r21 = r6 + r21
        L522:
            a2.d[] r6 = r8.P
            r6 = r6[r5]
            int r6 = r6.e()
            int r6 = r6 + r2
            if (r3 == 0) goto L4c8
            if (r4 == 0) goto L4c8
            if (r11 == 0) goto L4c8
            if (r1 == 0) goto L4c8
            if (r9 != r13) goto L53e
            a2.d[] r2 = r13.P
            r2 = r2[r16]
            int r2 = r2.e()
            r6 = r2
        L53e:
            if (r9 != r14) goto L54a
            a2.d[] r2 = r14.P
            r2 = r2[r5]
            int r2 = r2.e()
            r21 = r2
        L54a:
            if (r22 == 0) goto L54f
            r24 = 8
            goto L551
        L54f:
            r24 = 5
        L551:
            r5 = 1056964608(0x3f000000, float:0.5)
            r25 = r1
            r1 = r37
            r2 = r3
            r3 = r4
            r4 = r6
            r23 = 8
            r6 = r11
            r11 = r7
            r7 = r25
            r23 = r8
            r8 = r21
            r21 = r11
            r11 = r9
            r9 = r24
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L56c:
            int r1 = r11.f178f0
            r9 = 8
            if (r1 == r9) goto L574
            r8 = r11
            goto L576
        L574:
            r8 = r23
        L576:
            r9 = r21
            r11 = 2
            goto L4ad
        L57b:
            r1 = r21
            r9 = 8
            if (r18 == 0) goto L494
            if (r13 == 0) goto L494
            int r2 = r1.f150j
            if (r2 <= 0) goto L58e
            int r1 = r1.f149i
            if (r1 != r2) goto L58e
            r22 = 1
            goto L590
        L58e:
            r22 = 0
        L590:
            r8 = r13
            r11 = r8
        L592:
            if (r11 == 0) goto L64b
            a2.e[] r1 = r11.f190l0
            r1 = r1[r39]
        L598:
            if (r1 == 0) goto L5a3
            int r2 = r1.f178f0
            if (r2 != r9) goto L5a3
            a2.e[] r1 = r1.f190l0
            r1 = r1[r39]
            goto L598
        L5a3:
            if (r11 == r13) goto L636
            if (r11 == r14) goto L636
            if (r1 == 0) goto L636
            if (r1 != r14) goto L5ae
            r7 = r17
            goto L5af
        L5ae:
            r7 = r1
        L5af:
            a2.d[] r1 = r11.P
            r2 = r1[r16]
            y1.g r3 = r2.f166i
            a2.d[] r4 = r8.P
            int r5 = r16 + 1
            r4 = r4[r5]
            y1.g r4 = r4.f166i
            int r2 = r2.e()
            r6 = r1[r5]
            int r6 = r6.e()
            if (r7 == 0) goto L5db
            a2.d[] r1 = r7.P
            r1 = r1[r16]
            y1.g r9 = r1.f166i
            r21 = r7
            a2.d r7 = r1.f163f
            if (r7 == 0) goto L5d8
            y1.g r7 = r7.f166i
            goto L5f1
        L5d8:
            r7 = r17
            goto L5f1
        L5db:
            r21 = r7
            a2.d[] r7 = r14.P
            r7 = r7[r16]
            if (r7 == 0) goto L5e6
            y1.g r9 = r7.f166i
            goto L5e8
        L5e6:
            r9 = r17
        L5e8:
            r1 = r1[r5]
            y1.g r1 = r1.f166i
            r35 = r7
            r7 = r1
            r1 = r35
        L5f1:
            if (r1 == 0) goto L5fb
            int r1 = r1.e()
            int r1 = r1 + r6
            r23 = r1
            goto L5fd
        L5fb:
            r23 = r6
        L5fd:
            a2.d[] r1 = r8.P
            r1 = r1[r5]
            int r1 = r1.e()
            int r5 = r1 + r2
            if (r22 == 0) goto L60c
            r25 = 8
            goto L60e
        L60c:
            r25 = 4
        L60e:
            if (r3 == 0) goto L62d
            if (r4 == 0) goto L62d
            if (r9 == 0) goto L62d
            if (r7 == 0) goto L62d
            r6 = 1056964608(0x3f000000, float:0.5)
            r1 = r37
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r9
            r26 = r8
            r8 = r23
            r23 = r15
            r15 = 8
            r9 = r25
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L633
        L62d:
            r26 = r8
            r23 = r15
            r15 = 8
        L633:
            r1 = r21
            goto L63c
        L636:
            r26 = r8
            r23 = r15
            r15 = 8
        L63c:
            int r2 = r11.f178f0
            if (r2 == r15) goto L642
            r8 = r11
            goto L644
        L642:
            r8 = r26
        L644:
            r11 = r1
            r15 = r23
            r9 = 8
            goto L592
        L64b:
            r23 = r15
            a2.d[] r1 = r13.P
            r1 = r1[r16]
            a2.d[] r0 = r0.P
            r0 = r0[r16]
            a2.d r0 = r0.f163f
            a2.d[] r2 = r14.P
            int r3 = r16 + 1
            r11 = r2[r3]
            a2.d[] r2 = r12.P
            r2 = r2[r3]
            a2.d r15 = r2.f163f
            r9 = 5
            if (r0 == 0) goto L673
            if (r13 == r14) goto L675
            y1.g r2 = r1.f166i
            y1.g r0 = r0.f166i
            int r1 = r1.e()
            r10.e(r2, r0, r1, r9)
        L673:
            r0 = 5
            goto L690
        L675:
            if (r15 == 0) goto L673
            y1.g r2 = r1.f166i
            y1.g r3 = r0.f166i
            int r4 = r1.e()
            r5 = 1056964608(0x3f000000, float:0.5)
            y1.g r6 = r11.f166i
            y1.g r7 = r15.f166i
            int r8 = r11.e()
            r1 = r37
            r0 = 5
            r9 = r0
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L690:
            if (r15 == 0) goto L6a0
            if (r13 == r14) goto L6a0
            y1.g r1 = r11.f166i
            y1.g r2 = r15.f166i
            int r3 = r11.e()
            int r3 = -r3
            r10.e(r1, r2, r3, r0)
        L6a0:
            if (r20 != 0) goto L6a4
            if (r18 == 0) goto L6fc
        L6a4:
            if (r13 == 0) goto L6fc
            if (r13 == r14) goto L6fc
            a2.d[] r0 = r13.P
            r1 = r0[r16]
            if (r14 != 0) goto L6b0
            r9 = r13
            goto L6b1
        L6b0:
            r9 = r14
        L6b1:
            int r2 = r16 + 1
            a2.d[] r3 = r9.P
            r4 = r3[r2]
            a2.d r5 = r1.f163f
            if (r5 == 0) goto L6be
            y1.g r5 = r5.f166i
            goto L6c0
        L6be:
            r5 = r17
        L6c0:
            a2.d r6 = r4.f163f
            if (r6 == 0) goto L6c7
            y1.g r6 = r6.f166i
            goto L6c9
        L6c7:
            r6 = r17
        L6c9:
            if (r12 == r9) goto L6d9
            a2.d[] r6 = r12.P
            r6 = r6[r2]
            a2.d r6 = r6.f163f
            if (r6 == 0) goto L6d7
            y1.g r6 = r6.f166i
            r17 = r6
        L6d7:
            r6 = r17
        L6d9:
            if (r13 != r9) goto L6dd
            r4 = r0[r2]
        L6dd:
            if (r5 == 0) goto L6fc
            if (r6 == 0) goto L6fc
            r0 = 1056964608(0x3f000000, float:0.5)
            int r7 = r1.e()
            r2 = r3[r2]
            int r8 = r2.e()
            y1.g r2 = r1.f166i
            y1.g r9 = r4.f166i
            r11 = 5
            r1 = r37
            r3 = r5
            r4 = r7
            r5 = r0
            r7 = r9
            r9 = r11
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L6fc:
            int r9 = r23 + 1
            r12 = 2
            r0 = r36
            r11 = r38
            r14 = r30
            r15 = r31
            goto L1b
        L709:
            return
    }

    public static final void f0(s2.k r10, i1.k r11) {
            i1.f r0 = r11.g()
            i1.q r1 = i1.n.f5201g
            java.lang.Object r0 = a6.b.w(r0, r1)
            a2.a.v(r0)
            i1.k r0 = r11.h()
            if (r0 != 0) goto L14
            return
        L14:
            i1.f r1 = r0.g()
            i1.q r2 = i1.n.f5199e
            java.lang.Object r1 = a6.b.w(r1, r2)
            if (r1 == 0) goto La9
            i1.f r1 = r0.g()
            i1.q r2 = i1.n.f5200f
            java.lang.Object r1 = a6.b.w(r1, r2)
            a2.a.v(r1)
            i1.f r1 = r11.g()
            i1.q r2 = i1.n.f5215u
            boolean r1 = r1.b(r2)
            if (r1 != 0) goto L3a
            return
        L3a:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r3 = 1
            java.util.List r0 = r0.f(r2, r3)
            int r4 = r0.size()
            r5 = 0
            r6 = 0
        L4b:
            if (r5 >= r4) goto L71
            java.lang.Object r7 = r0.get(r5)
            i1.k r7 = (i1.k) r7
            i1.f r8 = r7.g()
            i1.q r9 = i1.n.f5215u
            boolean r8 = r8.b(r9)
            if (r8 == 0) goto L6e
            r1.add(r7)
            g1.i0 r7 = r7.f5182c
            int r7 = r7.L
            g1.i0 r8 = r11.f5182c
            int r8 = r8.L
            if (r7 >= r8) goto L6e
            int r6 = r6 + 1
        L6e:
            int r5 = r5 + 1
            goto L4b
        L71:
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ r3
            if (r0 == 0) goto La9
            boolean r0 = i(r1)
            if (r0 == 0) goto L80
            r1 = 0
            goto L81
        L80:
            r1 = r6
        L81:
            if (r0 == 0) goto L84
            r2 = r6
        L84:
            i1.f r11 = r11.g()
            i1.q r0 = i1.n.f5215u
            r11.getClass()
            java.lang.String r4 = "key"
            v4.d.m(r0, r4)
            java.util.LinkedHashMap r11 = r11.f5172s
            java.lang.Object r11 = r11.get(r0)
            if (r11 != 0) goto L9c
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
        L9c:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            s2.j r11 = s2.j.a(r1, r3, r2, r3, r11)
            r10.k(r11)
        La9:
            return
    }

    public static x1.k g(s7.d0 r6) {
            java.lang.String r0 = "Deferred.asListenableFuture"
            x1.i r1 = new x1.i
            r1.<init>()
            x1.l r2 = new x1.l
            r2.<init>()
            r1.f10570c = r2
            x1.k r2 = new x1.k
            r2.<init>(r1)
            r1.f10569b = r2
            java.lang.Class<o3.a> r3 = o3.a.class
            r1.f10568a = r3
            r.p r3 = new r.p     // Catch: java.lang.Exception -> L28
            r4 = 22
            r3.<init>(r1, r4, r6)     // Catch: java.lang.Exception -> L28
            r4 = 0
            r5 = 1
            r6.Q(r4, r5, r3)     // Catch: java.lang.Exception -> L28
            r1.f10568a = r0     // Catch: java.lang.Exception -> L28
            goto L2e
        L28:
            r6 = move-exception
            x1.j r0 = r2.f10573t
            r0.j(r6)
        L2e:
            return r2
    }

    public static final void g0(android.text.Spannable r3, long r4, int r6, int r7) {
            long r0 = s0.r.f8402g
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto L12
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            int r4 = androidx.compose.ui.graphics.a.l(r4)
            r0.<init>(r4)
            k0(r3, r0, r6, r7)
        L12:
            return
    }

    public static final android.os.Bundle h(y6.e... r9) {
            android.os.Bundle r0 = new android.os.Bundle
            int r1 = r9.length
            r0.<init>(r1)
            int r1 = r9.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L1c3
            r3 = r9[r2]
            java.lang.Object r4 = r3.f10885s
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.f10886t
            if (r3 != 0) goto L1a
            r3 = 0
            r0.putString(r4, r3)
            goto L19a
        L1a:
            boolean r5 = r3 instanceof java.lang.Boolean
            if (r5 == 0) goto L29
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r0.putBoolean(r4, r3)
            goto L19a
        L29:
            boolean r5 = r3 instanceof java.lang.Byte
            if (r5 == 0) goto L38
            java.lang.Number r3 = (java.lang.Number) r3
            byte r3 = r3.byteValue()
            r0.putByte(r4, r3)
            goto L19a
        L38:
            boolean r5 = r3 instanceof java.lang.Character
            if (r5 == 0) goto L47
            java.lang.Character r3 = (java.lang.Character) r3
            char r3 = r3.charValue()
            r0.putChar(r4, r3)
            goto L19a
        L47:
            boolean r5 = r3 instanceof java.lang.Double
            if (r5 == 0) goto L56
            java.lang.Number r3 = (java.lang.Number) r3
            double r5 = r3.doubleValue()
            r0.putDouble(r4, r5)
            goto L19a
        L56:
            boolean r5 = r3 instanceof java.lang.Float
            if (r5 == 0) goto L65
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r0.putFloat(r4, r3)
            goto L19a
        L65:
            boolean r5 = r3 instanceof java.lang.Integer
            if (r5 == 0) goto L74
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r0.putInt(r4, r3)
            goto L19a
        L74:
            boolean r5 = r3 instanceof java.lang.Long
            if (r5 == 0) goto L83
            java.lang.Number r3 = (java.lang.Number) r3
            long r5 = r3.longValue()
            r0.putLong(r4, r5)
            goto L19a
        L83:
            boolean r5 = r3 instanceof java.lang.Short
            if (r5 == 0) goto L92
            java.lang.Number r3 = (java.lang.Number) r3
            short r3 = r3.shortValue()
            r0.putShort(r4, r3)
            goto L19a
        L92:
            boolean r5 = r3 instanceof android.os.Bundle
            if (r5 == 0) goto L9d
            android.os.Bundle r3 = (android.os.Bundle) r3
            r0.putBundle(r4, r3)
            goto L19a
        L9d:
            boolean r5 = r3 instanceof java.lang.CharSequence
            if (r5 == 0) goto La8
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.putCharSequence(r4, r3)
            goto L19a
        La8:
            boolean r5 = r3 instanceof android.os.Parcelable
            if (r5 == 0) goto Lb3
            android.os.Parcelable r3 = (android.os.Parcelable) r3
            r0.putParcelable(r4, r3)
            goto L19a
        Lb3:
            boolean r5 = r3 instanceof boolean[]
            if (r5 == 0) goto Lbe
            boolean[] r3 = (boolean[]) r3
            r0.putBooleanArray(r4, r3)
            goto L19a
        Lbe:
            boolean r5 = r3 instanceof byte[]
            if (r5 == 0) goto Lc9
            byte[] r3 = (byte[]) r3
            r0.putByteArray(r4, r3)
            goto L19a
        Lc9:
            boolean r5 = r3 instanceof char[]
            if (r5 == 0) goto Ld4
            char[] r3 = (char[]) r3
            r0.putCharArray(r4, r3)
            goto L19a
        Ld4:
            boolean r5 = r3 instanceof double[]
            if (r5 == 0) goto Ldf
            double[] r3 = (double[]) r3
            r0.putDoubleArray(r4, r3)
            goto L19a
        Ldf:
            boolean r5 = r3 instanceof float[]
            if (r5 == 0) goto Lea
            float[] r3 = (float[]) r3
            r0.putFloatArray(r4, r3)
            goto L19a
        Lea:
            boolean r5 = r3 instanceof int[]
            if (r5 == 0) goto Lf5
            int[] r3 = (int[]) r3
            r0.putIntArray(r4, r3)
            goto L19a
        Lf5:
            boolean r5 = r3 instanceof long[]
            if (r5 == 0) goto L100
            long[] r3 = (long[]) r3
            r0.putLongArray(r4, r3)
            goto L19a
        L100:
            boolean r5 = r3 instanceof short[]
            if (r5 == 0) goto L10b
            short[] r3 = (short[]) r3
            r0.putShortArray(r4, r3)
            goto L19a
        L10b:
            boolean r5 = r3 instanceof java.lang.Object[]
            r6 = 34
            java.lang.String r7 = " for key \""
            if (r5 == 0) goto L178
            java.lang.Class r5 = r3.getClass()
            java.lang.Class r5 = r5.getComponentType()
            v4.d.j(r5)
            java.lang.Class<android.os.Parcelable> r8 = android.os.Parcelable.class
            boolean r8 = r8.isAssignableFrom(r5)
            if (r8 == 0) goto L12d
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            r0.putParcelableArray(r4, r3)
            goto L19a
        L12d:
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            boolean r8 = r8.isAssignableFrom(r5)
            if (r8 == 0) goto L13b
            java.lang.String[] r3 = (java.lang.String[]) r3
            r0.putStringArray(r4, r3)
            goto L19a
        L13b:
            java.lang.Class<java.lang.CharSequence> r8 = java.lang.CharSequence.class
            boolean r8 = r8.isAssignableFrom(r5)
            if (r8 == 0) goto L149
            java.lang.CharSequence[] r3 = (java.lang.CharSequence[]) r3
            r0.putCharSequenceArray(r4, r3)
            goto L19a
        L149:
            java.lang.Class<java.io.Serializable> r8 = java.io.Serializable.class
            boolean r8 = r8.isAssignableFrom(r5)
            if (r8 == 0) goto L157
        L151:
            java.io.Serializable r3 = (java.io.Serializable) r3
            r0.putSerializable(r4, r3)
            goto L19a
        L157:
            java.lang.String r9 = r5.getCanonicalName()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal value array type "
            r1.<init>(r2)
            r1.append(r9)
            r1.append(r7)
            r1.append(r4)
            r1.append(r6)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9)
            throw r0
        L178:
            boolean r5 = r3 instanceof java.io.Serializable
            if (r5 == 0) goto L17d
            goto L151
        L17d:
            boolean r5 = r3 instanceof android.os.IBinder
            if (r5 == 0) goto L187
            android.os.IBinder r3 = (android.os.IBinder) r3
            n2.a.a(r0, r4, r3)
            goto L19a
        L187:
            boolean r5 = r3 instanceof android.util.Size
            if (r5 == 0) goto L191
            android.util.Size r3 = (android.util.Size) r3
            n2.b.a(r0, r4, r3)
            goto L19a
        L191:
            boolean r5 = r3 instanceof android.util.SizeF
            if (r5 == 0) goto L19e
            android.util.SizeF r3 = (android.util.SizeF) r3
            n2.b.b(r0, r4, r3)
        L19a:
            int r2 = r2 + 1
            goto L8
        L19e:
            java.lang.Class r9 = r3.getClass()
            java.lang.String r9 = r9.getCanonicalName()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal value type "
            r1.<init>(r2)
            r1.append(r9)
            r1.append(r7)
            r1.append(r4)
            r1.append(r6)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9)
            throw r0
        L1c3:
            return r0
    }

    public static final void h0(android.text.Spannable r4, long r5, w1.b r7, int r8, int r9) {
            java.lang.String r0 = "density"
            v4.d.m(r7, r0)
            long r0 = w1.j.b(r5)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = w1.k.a(r0, r2)
            if (r2 == 0) goto L26
            android.text.style.AbsoluteSizeSpan r0 = new android.text.style.AbsoluteSizeSpan
            float r5 = r7.s(r5)
            int r5 = i8.d.X(r5)
            r6 = 0
            r0.<init>(r5, r6)
            k0(r4, r0, r8, r9)
            goto L3d
        L26:
            r2 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r7 = w1.k.a(r0, r2)
            if (r7 == 0) goto L3d
            android.text.style.RelativeSizeSpan r7 = new android.text.style.RelativeSizeSpan
            float r5 = w1.j.c(r5)
            r7.<init>(r5)
            k0(r4, r7, r8, r9)
        L3d:
            return
    }

    public static final boolean i(java.util.ArrayList r11) {
            int r0 = r11.size()
            r1 = 2
            r2 = 1
            if (r0 >= r1) goto L9
            return r2
        L9:
            int r0 = r11.size()
            r1 = 0
            if (r0 == 0) goto L7a
            int r0 = r11.size()
            if (r0 != r2) goto L17
            goto L7a
        L17:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Object r3 = r11.get(r1)
            int r4 = v4.d.K(r11)
            r5 = 0
        L25:
            if (r5 >= r4) goto L7c
            int r5 = r5 + 1
            java.lang.Object r6 = r11.get(r5)
            r7 = r6
            i1.k r7 = (i1.k) r7
            i1.k r3 = (i1.k) r3
            r0.d r8 = r3.d()
            long r8 = r8.a()
            float r8 = r0.c.c(r8)
            r0.d r9 = r7.d()
            long r9 = r9.a()
            float r9 = r0.c.c(r9)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            r0.d r3 = r3.d()
            long r9 = r3.a()
            float r3 = r0.c.d(r9)
            r0.d r7 = r7.d()
            long r9 = r7.a()
            float r7 = r0.c.d(r9)
            float r3 = r3 - r7
            float r3 = java.lang.Math.abs(r3)
            long r7 = s7.z.f(r8, r3)
            r0.c r3 = new r0.c
            r3.<init>(r7)
            r0.add(r3)
            r3 = r6
            goto L25
        L7a:
            z6.q r0 = z6.q.f11103s
        L7c:
            r11 = r0
            java.util.Collection r11 = (java.util.Collection) r11
            int r11 = r11.size()
            if (r11 != r2) goto L8e
            java.lang.Object r11 = z6.o.E0(r0)
        L89:
            r0.c r11 = (r0.c) r11
            long r3 = r11.f7787a
            goto Lb9
        L8e:
            boolean r11 = r0.isEmpty()
            if (r11 != 0) goto Lc8
            java.lang.Object r11 = z6.o.E0(r0)
            int r3 = v4.d.K(r0)
            if (r2 > r3) goto L89
            r4 = 1
        L9f:
            java.lang.Object r5 = r0.get(r4)
            r0.c r5 = (r0.c) r5
            long r5 = r5.f7787a
            r0.c r11 = (r0.c) r11
            long r7 = r11.f7787a
            long r5 = r0.c.f(r7, r5)
            r0.c r11 = new r0.c
            r11.<init>(r5)
            if (r4 == r3) goto L89
            int r4 = r4 + 1
            goto L9f
        Lb9:
            float r11 = r0.c.c(r3)
            float r0 = r0.c.d(r3)
            int r11 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r11 >= 0) goto Lc6
            goto Lc7
        Lc6:
            r2 = 0
        Lc7:
            return r2
        Lc8:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Empty collection can't be reduced."
            r11.<init>(r0)
            throw r11
    }

    public static boolean i0(android.graphics.drawable.Drawable r7, int r8) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            if (r0 < r1) goto Lb
            boolean r7 = l2.c.b(r7, r8)
            return r7
        Lb:
            boolean r0 = s4.h.f8491d
            java.lang.String r1 = "DrawableCompat"
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L2f
            java.lang.Class<android.graphics.drawable.Drawable> r0 = android.graphics.drawable.Drawable.class
            java.lang.String r4 = "setLayoutDirection"
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L27
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L27
            r5[r2] = r6     // Catch: java.lang.NoSuchMethodException -> L27
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L27
            s4.h.f8490c = r0     // Catch: java.lang.NoSuchMethodException -> L27
            r0.setAccessible(r3)     // Catch: java.lang.NoSuchMethodException -> L27
            goto L2d
        L27:
            r0 = move-exception
            java.lang.String r4 = "Failed to retrieve setLayoutDirection(int) method"
            android.util.Log.i(r1, r4, r0)
        L2d:
            s4.h.f8491d = r3
        L2f:
            java.lang.reflect.Method r0 = s4.h.f8490c
            if (r0 == 0) goto L48
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L3f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> L3f
            r4[r2] = r8     // Catch: java.lang.Exception -> L3f
            r0.invoke(r7, r4)     // Catch: java.lang.Exception -> L3f
            return r3
        L3f:
            r7 = move-exception
            java.lang.String r8 = "Failed to invoke setLayoutDirection(int) via reflection"
            android.util.Log.i(r1, r8, r7)
            r7 = 0
            s4.h.f8490c = r7
        L48:
            return r2
    }

    public static final boolean j(b1.q r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            boolean r0 = r1.f2220g
            if (r0 != 0) goto Lf
            boolean r1 = r1.f2217d
            if (r1 == 0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            return r1
    }

    public static final void j0(android.text.Spannable r2, r1.d r3, int r4, int r5) {
            if (r3 == 0) goto L33
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            if (r0 < r1) goto Lf
            t1.a r0 = t1.a.f8786a
            java.lang.Object r3 = r0.a(r3)
            goto L30
        Lf:
            java.util.List r0 = r3.f7810s
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L22
            r1.e r3 = r1.f.f7812a
            r1.d r3 = r3.a()
            r1.c r3 = r3.b()
            goto L26
        L22:
            r1.c r3 = r3.b()
        L26:
            android.text.style.LocaleSpan r0 = new android.text.style.LocaleSpan
            java.util.Locale r3 = a6.b.K(r3)
            r0.<init>(r3)
            r3 = r0
        L30:
            k0(r2, r3, r4, r5)
        L33:
            return
    }

    public static final boolean k(b1.q r1) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            boolean r0 = r1.f2220g
            if (r0 == 0) goto Lf
            boolean r1 = r1.f2217d
            if (r1 != 0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            return r1
    }

    public static final void k0(android.text.Spannable r1, java.lang.Object r2, int r3, int r4) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            java.lang.String r0 = "span"
            v4.d.m(r2, r0)
            r0 = 33
            r1.setSpan(r2, r3, r4, r0)
            return
    }

    public static void l(java.lang.String r0, boolean r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public static void l0(android.graphics.drawable.Drawable r0, int r1) {
            l2.b.g(r0, r1)
            return
    }

    public static void m(int r0) {
            if (r0 < 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
    }

    public static void m0(android.graphics.drawable.Drawable r0, android.content.res.ColorStateList r1) {
            l2.b.h(r0, r1)
            return
    }

    public static void n(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static void n0(android.graphics.drawable.Drawable r0, android.graphics.PorterDuff.Mode r1) {
            l2.b.i(r0, r1)
            return
    }

    public static int o(android.content.Context r8, java.lang.String r9) {
            int r0 = android.os.Process.myPid()
            int r1 = android.os.Process.myUid()
            java.lang.String r2 = r8.getPackageName()
            int r0 = r8.checkPermission(r9, r0, r1)
            r3 = -1
            if (r0 != r3) goto L15
            goto L84
        L15:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 23
            if (r0 < r4) goto L20
            java.lang.String r9 = h2.j.d(r9)
            goto L21
        L20:
            r9 = 0
        L21:
            r5 = 0
            if (r9 != 0) goto L26
        L24:
            r3 = 0
            goto L84
        L26:
            if (r2 != 0) goto L38
            android.content.pm.PackageManager r2 = r8.getPackageManager()
            java.lang.String[] r2 = r2.getPackagesForUid(r1)
            if (r2 == 0) goto L84
            int r6 = r2.length
            if (r6 > 0) goto L36
            goto L84
        L36:
            r2 = r2[r5]
        L38:
            int r3 = android.os.Process.myUid()
            java.lang.String r6 = r8.getPackageName()
            java.lang.Class<android.app.AppOpsManager> r7 = android.app.AppOpsManager.class
            if (r3 != r1) goto L73
            boolean r3 = q2.b.a(r6, r2)
            if (r3 == 0) goto L73
            r3 = 29
            if (r0 < r3) goto L66
            android.app.AppOpsManager r0 = h2.k.c(r8)
            int r3 = android.os.Binder.getCallingUid()
            int r2 = h2.k.a(r0, r9, r3, r2)
            if (r2 == 0) goto L5d
            goto L7f
        L5d:
            java.lang.String r8 = h2.k.b(r8)
            int r2 = h2.k.a(r0, r9, r1, r8)
            goto L7f
        L66:
            if (r0 < r4) goto L82
            java.lang.Object r8 = h2.j.a(r8, r7)
            android.app.AppOpsManager r8 = (android.app.AppOpsManager) r8
            int r2 = h2.j.c(r8, r9, r2)
            goto L7f
        L73:
            if (r0 < r4) goto L82
            java.lang.Object r8 = h2.j.a(r8, r7)
            android.app.AppOpsManager r8 = (android.app.AppOpsManager) r8
            int r2 = h2.j.c(r8, r9, r2)
        L7f:
            if (r2 != 0) goto L82
            goto L24
        L82:
            r8 = -2
            r3 = -2
        L84:
            return r3
    }

    public static void o0(android.os.Parcel r1, int r2) {
            int r2 = b0(r1, r2)
            int r0 = r1.dataPosition()
            int r0 = r0 + r2
            r1.setDataPosition(r0)
            return
    }

    public static int p0(android.content.Context r1, int r2) {
            r0 = 16973825(0x1030001, float:2.4060903E-38)
            int[] r2 = new int[]{r2}
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r0, r2)
            r2 = 0
            r0 = -1
            int r2 = r1.getResourceId(r2, r0)
            r1.recycle()
            return r2
    }

    public static void q(android.graphics.drawable.Drawable r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            r3.clearColorFilter()
            if (r0 < r1) goto La
            goto L47
        La:
            boolean r0 = r3 instanceof android.graphics.drawable.InsetDrawable
            if (r0 == 0) goto L18
            android.graphics.drawable.InsetDrawable r3 = (android.graphics.drawable.InsetDrawable) r3
            android.graphics.drawable.Drawable r3 = l2.a.c(r3)
            q(r3)
            goto L47
        L18:
            boolean r0 = r3 instanceof l2.f
            if (r0 == 0) goto L26
            l2.f r3 = (l2.f) r3
            l2.g r3 = (l2.g) r3
            android.graphics.drawable.Drawable r3 = r3.f6325x
            q(r3)
            goto L47
        L26:
            boolean r0 = r3 instanceof android.graphics.drawable.DrawableContainer
            if (r0 == 0) goto L47
            android.graphics.drawable.DrawableContainer r3 = (android.graphics.drawable.DrawableContainer) r3
            android.graphics.drawable.Drawable$ConstantState r3 = r3.getConstantState()
            android.graphics.drawable.DrawableContainer$DrawableContainerState r3 = (android.graphics.drawable.DrawableContainer.DrawableContainerState) r3
            if (r3 == 0) goto L47
            int r0 = r3.getChildCount()
            r1 = 0
        L39:
            if (r1 >= r0) goto L47
            android.graphics.drawable.Drawable r2 = l2.a.b(r3, r1)
            if (r2 == 0) goto L44
            q(r2)
        L44:
            int r1 = r1 + 1
            goto L39
        L47:
            return
    }

    public static boolean q0(int r1, android.content.Context r2, java.lang.String r3) {
            h.a r2 = q4.b.a(r2)
            r2.getClass()
            android.content.Context r2 = r2.f4718a     // Catch: java.lang.SecurityException -> L20
            java.lang.String r0 = "appops"
            java.lang.Object r2 = r2.getSystemService(r0)     // Catch: java.lang.SecurityException -> L20
            android.app.AppOpsManager r2 = (android.app.AppOpsManager) r2     // Catch: java.lang.SecurityException -> L20
            if (r2 == 0) goto L18
            r2.checkPackage(r1, r3)     // Catch: java.lang.SecurityException -> L20
            r1 = 1
            goto L21
        L18:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.SecurityException -> L20
            java.lang.String r2 = "context.getSystemService(Context.APP_OPS_SERVICE) is null"
            r1.<init>(r2)     // Catch: java.lang.SecurityException -> L20
            throw r1     // Catch: java.lang.SecurityException -> L20
        L20:
            r1 = 0
        L21:
            return r1
    }

    public static android.os.Bundle r(android.os.Parcel r2, int r3) {
            int r3 = b0(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            android.os.Bundle r1 = r2.readBundle()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static int r0(android.os.Parcel r5) {
            int r0 = r5.readInt()
            int r1 = b0(r5, r0)
            char r2 = (char) r0
            int r3 = r5.dataPosition()
            r4 = 20293(0x4f45, float:2.8437E-41)
            if (r2 != r4) goto L29
            int r1 = r1 + r3
            if (r1 < r3) goto L1b
            int r0 = r5.dataSize()
            if (r1 > r0) goto L1b
            return r1
        L1b:
            n4.b r0 = new n4.b
            java.lang.String r2 = "Size read is invalid start="
            java.lang.String r4 = " end="
            java.lang.String r1 = a2.a.m(r2, r3, r4, r1)
            r0.<init>(r1, r5)
            throw r0
        L29:
            n4.b r1 = new n4.b
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "Expected object header. Got 0x"
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0, r5)
            throw r1
    }

    public static android.os.Parcelable s(android.os.Parcel r1, int r2, android.os.Parcelable.Creator r3) {
            int r2 = b0(r1, r2)
            int r0 = r1.dataPosition()
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            java.lang.Object r3 = r3.createFromParcel(r1)
            android.os.Parcelable r3 = (android.os.Parcelable) r3
            int r0 = r0 + r2
            r1.setDataPosition(r0)
            return r3
    }

    public static android.graphics.drawable.Drawable s0(android.graphics.drawable.Drawable r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            if (r0 < r1) goto L7
            return r2
        L7:
            boolean r0 = r2 instanceof l2.e
            if (r0 != 0) goto L14
            l2.h r0 = new l2.h
            r0.<init>(r2)
            l2.h.e()
            return r0
        L14:
            return r2
    }

    public static java.lang.String t(android.os.Parcel r2, int r3) {
            int r3 = b0(r2, r3)
            int r0 = r2.dataPosition()
            if (r3 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            java.lang.String r1 = r2.readString()
            int r0 = r0 + r3
            r2.setDataPosition(r0)
            return r1
    }

    public static int t0(int r6) {
            r0 = 1
            r1 = 2
            r2 = 3
            int[] r1 = new int[]{r0, r1, r2}
            r3 = 0
        L8:
            if (r3 >= r2) goto L18
            r4 = r1[r3]
            int r5 = r4 + (-1)
            if (r4 == 0) goto L16
            if (r5 != r6) goto L13
            return r4
        L13:
            int r3 = r3 + 1
            goto L8
        L16:
            r6 = 0
            throw r6
        L18:
            return r0
    }

    public static java.lang.Object[] u(android.os.Parcel r1, int r2, android.os.Parcelable.Creator r3) {
            int r2 = b0(r1, r2)
            int r0 = r1.dataPosition()
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            java.lang.Object[] r3 = r1.createTypedArray(r3)
            int r0 = r0 + r2
            r1.setDataPosition(r0)
            return r3
    }

    public static synchronized java.lang.ClassLoader u0() {
            java.lang.Class<s4.h> r0 = s4.h.class
            monitor-enter(r0)
            java.lang.ClassLoader r1 = s4.h.f8488a     // Catch: java.lang.Throwable -> La4
            if (r1 != 0) goto Ld3
            java.lang.Thread r1 = s4.h.f8489b     // Catch: java.lang.Throwable -> La4
            r2 = 0
            if (r1 != 0) goto La8
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> La4
            java.lang.Thread r1 = r1.getThread()     // Catch: java.lang.Throwable -> La4
            java.lang.ThreadGroup r1 = r1.getThreadGroup()     // Catch: java.lang.Throwable -> La4
            if (r1 != 0) goto L1d
            r1 = r2
            goto L9f
        L1d:
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            monitor-enter(r3)     // Catch: java.lang.Throwable -> La4
            int r4 = r1.activeGroupCount()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.ThreadGroup[] r5 = new java.lang.ThreadGroup[r4]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            r1.enumerate(r5)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            r6 = 0
            r7 = 0
        L2b:
            if (r7 >= r4) goto L44
            r8 = r5[r7]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.String r9 = "dynamiteLoader"
            java.lang.String r10 = r8.getName()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            boolean r9 = r9.equals(r10)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            if (r9 == 0) goto L3c
            goto L45
        L3c:
            int r7 = r7 + 1
            goto L2b
        L3f:
            r1 = move-exception
            goto La6
        L42:
            r1 = move-exception
            goto L81
        L44:
            r8 = r2
        L45:
            if (r8 != 0) goto L4e
            java.lang.ThreadGroup r8 = new java.lang.ThreadGroup     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.String r4 = "dynamiteLoader"
            r8.<init>(r1, r4)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
        L4e:
            int r1 = r8.activeCount()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.Thread[] r4 = new java.lang.Thread[r1]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            r8.enumerate(r4)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
        L57:
            if (r6 >= r1) goto L6b
            r5 = r4[r6]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.String r7 = "GmsDynamite"
            java.lang.String r9 = r5.getName()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            boolean r7 = r7.equals(r9)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            if (r7 == 0) goto L68
            goto L6c
        L68:
            int r6 = r6 + 1
            goto L57
        L6b:
            r5 = r2
        L6c:
            if (r5 != 0) goto L9d
            s4.g r1 = new s4.g     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L7e
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L7e
            r1.setContextClassLoader(r2)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L7b
            r1.start()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L7b
            r5 = r1
            goto L9d
        L7b:
            r4 = move-exception
            r5 = r1
            goto L83
        L7e:
            r1 = move-exception
            r4 = r1
            goto L83
        L81:
            r4 = r1
            r5 = r2
        L83:
            java.lang.String r1 = "DynamiteLoaderV2CL"
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L3f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r6.<init>()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r7 = "Failed to enumerate thread/threadgroup "
            r6.append(r7)     // Catch: java.lang.Throwable -> L3f
            r6.append(r4)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> L3f
            android.util.Log.w(r1, r4)     // Catch: java.lang.Throwable -> L3f
        L9d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            r1 = r5
        L9f:
            s4.h.f8489b = r1     // Catch: java.lang.Throwable -> La4
            if (r1 != 0) goto La8
            goto Lce
        La4:
            r1 = move-exception
            goto Ld7
        La6:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            throw r1     // Catch: java.lang.Throwable -> La4
        La8:
            monitor-enter(r1)     // Catch: java.lang.Throwable -> La4
            java.lang.Thread r3 = s4.h.f8489b     // Catch: java.lang.Throwable -> Lb0 java.lang.SecurityException -> Lb2
            java.lang.ClassLoader r2 = r3.getContextClassLoader()     // Catch: java.lang.Throwable -> Lb0 java.lang.SecurityException -> Lb2
            goto Lcd
        Lb0:
            r2 = move-exception
            goto Ld1
        Lb2:
            r3 = move-exception
            java.lang.String r4 = "DynamiteLoaderV2CL"
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb0
            r5.<init>()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r6 = "Failed to get thread context classloader "
            r5.append(r6)     // Catch: java.lang.Throwable -> Lb0
            r5.append(r3)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> Lb0
            android.util.Log.w(r4, r3)     // Catch: java.lang.Throwable -> Lb0
        Lcd:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb0
        Lce:
            s4.h.f8488a = r2     // Catch: java.lang.Throwable -> La4
            goto Ld3
        Ld1:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb0
            throw r2     // Catch: java.lang.Throwable -> La4
        Ld3:
            java.lang.ClassLoader r1 = s4.h.f8488a     // Catch: java.lang.Throwable -> La4
            monitor-exit(r0)
            return r1
        Ld7:
            monitor-exit(r0)
            throw r1
    }

    public static boolean v(java.io.File r6) {
            boolean r0 = r6.isDirectory()
            r1 = 1
            if (r0 == 0) goto L25
            java.io.File[] r6 = r6.listFiles()
            r0 = 0
            if (r6 != 0) goto Lf
            return r0
        Lf:
            int r2 = r6.length
            r3 = 0
            r4 = 1
        L12:
            if (r3 >= r2) goto L24
            r5 = r6[r3]
            boolean r5 = v(r5)
            if (r5 == 0) goto L20
            if (r4 == 0) goto L20
            r4 = 1
            goto L21
        L20:
            r4 = 0
        L21:
            int r3 = r3 + 1
            goto L12
        L24:
            return r4
        L25:
            r6.delete()
            return r1
    }

    public static java.util.HashSet v0(android.database.sqlite.SQLiteDatabase r3, java.lang.String r4) {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SELECT * FROM "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " LIMIT 0"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 0
            android.database.Cursor r3 = r3.rawQuery(r4, r1)
            java.lang.String[] r4 = r3.getColumnNames()     // Catch: java.lang.Throwable -> L28
            java.util.Collections.addAll(r0, r4)     // Catch: java.lang.Throwable -> L28
            r3.close()
            return r0
        L28:
            r4 = move-exception
            r3.close()
            throw r4
    }

    public static void w(android.os.Parcel r2, int r3) {
            int r0 = r2.dataPosition()
            if (r0 != r3) goto L7
            return
        L7:
            n4.b r0 = new n4.b
            java.lang.String r1 = "Overread allowed size end="
            java.lang.String r3 = a2.a.k(r1, r3)
            r0.<init>(r3, r2)
            throw r0
    }

    public static void w0(android.os.Parcel r4, int r5, int r6) {
            if (r5 != r6) goto L3
            return
        L3:
            n4.b r0 = new n4.b
            java.lang.String r1 = java.lang.Integer.toHexString(r5)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected size "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r6 = " got "
            r2.append(r6)
            r2.append(r5)
            java.lang.String r5 = " (0x"
            r2.append(r5)
            java.lang.String r5 = ")"
            java.lang.String r5 = a2.a.q(r2, r1, r5)
            r0.<init>(r5, r4)
            throw r0
    }

    public static final boolean x(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static void x0(w4.p4 r2, android.database.sqlite.SQLiteDatabase r3) {
            java.io.File r0 = new java.io.File
            java.lang.Class<com.google.android.gms.internal.measurement.n0> r1 = com.google.android.gms.internal.measurement.n0.class
            monitor-enter(r1)
            monitor-exit(r1)
            java.lang.String r3 = r3.getPath()
            int r1 = com.google.android.gms.internal.measurement.m0.f3023a
            r0.<init>(r3)
            r3 = 0
            boolean r1 = r0.setReadable(r3, r3)
            w4.r4 r2 = r2.f10085i
            if (r1 != 0) goto L1d
            java.lang.String r1 = "Failed to turn off database read permission"
            r2.d(r1)
        L1d:
            boolean r3 = r0.setWritable(r3, r3)
            if (r3 != 0) goto L28
            java.lang.String r3 = "Failed to turn off database write permission"
            r2.d(r3)
        L28:
            r3 = 1
            boolean r1 = r0.setReadable(r3, r3)
            if (r1 != 0) goto L34
            java.lang.String r1 = "Failed to turn on database read permission for owner"
            r2.d(r1)
        L34:
            boolean r3 = r0.setWritable(r3, r3)
            if (r3 != 0) goto L3f
            java.lang.String r3 = "Failed to turn on database write permission for owner"
            r2.d(r3)
        L3f:
            return
    }

    public static final boolean y(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static void y0(w4.p4 r16, android.database.sqlite.SQLiteDatabase r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String[] r21) {
            r1 = r16
            r10 = r17
            r11 = r18
            r12 = r21
            w4.r4 r13 = r1.f10085i
            r14 = 0
            r15 = 0
            java.lang.String r3 = "SQLITE_MASTER"
            r0 = 1
            java.lang.String[] r4 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            java.lang.String r0 = "name"
            r4[r14] = r0     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            java.lang.String r5 = "name=?"
            java.lang.String[] r6 = new java.lang.String[]{r18}     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r17
            android.database.Cursor r15 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            boolean r0 = r15.moveToFirst()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L33
            r15.close()
            if (r0 != 0) goto L42
        L2d:
            r2 = r19
            goto L3f
        L30:
            r0 = move-exception
            goto Lac
        L33:
            r0 = move-exception
            java.lang.String r2 = "Error querying for table"
            r13.b(r11, r0, r2)     // Catch: java.lang.Throwable -> L30
            if (r15 == 0) goto L2d
            r15.close()
            goto L2d
        L3f:
            r10.execSQL(r2)
        L42:
            java.util.HashSet r0 = v0(r17, r18)     // Catch: android.database.sqlite.SQLiteException -> L79
            java.lang.String r2 = ","
            r3 = r20
            java.lang.String[] r2 = r3.split(r2)     // Catch: android.database.sqlite.SQLiteException -> L79
            int r3 = r2.length     // Catch: android.database.sqlite.SQLiteException -> L79
            r4 = 0
        L50:
            if (r4 >= r3) goto L7b
            r5 = r2[r4]     // Catch: android.database.sqlite.SQLiteException -> L79
            boolean r6 = r0.remove(r5)     // Catch: android.database.sqlite.SQLiteException -> L79
            if (r6 == 0) goto L5d
            int r4 = r4 + 1
            goto L50
        L5d:
            android.database.sqlite.SQLiteException r0 = new android.database.sqlite.SQLiteException     // Catch: android.database.sqlite.SQLiteException -> L79
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: android.database.sqlite.SQLiteException -> L79
            java.lang.String r3 = "Table "
            r2.<init>(r3)     // Catch: android.database.sqlite.SQLiteException -> L79
            r2.append(r11)     // Catch: android.database.sqlite.SQLiteException -> L79
            java.lang.String r3 = " is missing required column: "
            r2.append(r3)     // Catch: android.database.sqlite.SQLiteException -> L79
            r2.append(r5)     // Catch: android.database.sqlite.SQLiteException -> L79
            java.lang.String r2 = r2.toString()     // Catch: android.database.sqlite.SQLiteException -> L79
            r0.<init>(r2)     // Catch: android.database.sqlite.SQLiteException -> L79
            throw r0     // Catch: android.database.sqlite.SQLiteException -> L79
        L79:
            r0 = move-exception
            goto La4
        L7b:
            if (r12 == 0) goto L92
        L7d:
            int r2 = r12.length     // Catch: android.database.sqlite.SQLiteException -> L79
            if (r14 >= r2) goto L92
            r2 = r12[r14]     // Catch: android.database.sqlite.SQLiteException -> L79
            boolean r2 = r0.remove(r2)     // Catch: android.database.sqlite.SQLiteException -> L79
            if (r2 != 0) goto L8f
            int r2 = r14 + 1
            r2 = r12[r2]     // Catch: android.database.sqlite.SQLiteException -> L79
            r10.execSQL(r2)     // Catch: android.database.sqlite.SQLiteException -> L79
        L8f:
            int r14 = r14 + 2
            goto L7d
        L92:
            boolean r2 = r0.isEmpty()     // Catch: android.database.sqlite.SQLiteException -> L79
            if (r2 != 0) goto La3
            java.lang.String r2 = "Table has extra columns. table, columns"
            java.lang.String r3 = ", "
            java.lang.String r0 = android.text.TextUtils.join(r3, r0)     // Catch: android.database.sqlite.SQLiteException -> L79
            r13.b(r11, r0, r2)     // Catch: android.database.sqlite.SQLiteException -> L79
        La3:
            return
        La4:
            java.lang.String r2 = "Failed to verify columns on table that was just created"
            w4.r4 r1 = r1.f10082f
            r1.c(r11, r2)
            throw r0
        Lac:
            if (r15 == 0) goto Lb1
            r15.close()
        Lb1:
            throw r0
    }

    public static final g1.i0 z(g1.i0 r1, i1.j r2) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
        L5:
            g1.i0 r1 = r1.k()
            if (r1 == 0) goto L18
            java.lang.Object r0 = r2.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5
            return r1
        L18:
            r1 = 0
            return r1
    }

    public static int z0(int r5) {
            r0 = 6
            int[] r1 = new int[r0]
            r1 = {x001a: FILL_ARRAY_DATA , data: [1, 2, 3, 4, 5, 6} // fill-array
            r2 = 0
        L7:
            if (r2 >= r0) goto L17
            r3 = r1[r2]
            int r4 = r3 + (-1)
            if (r3 == 0) goto L15
            if (r4 != r5) goto L12
            return r3
        L12:
            int r2 = r2 + 1
            goto L7
        L15:
            r5 = 0
            throw r5
        L17:
            r5 = 1
            return r5
    }

    public abstract java.util.List p(java.lang.String r1, java.util.List r2);
}
