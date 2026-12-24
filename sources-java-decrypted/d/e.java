package d;

import android.animation.Animator;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.fragment.app.e1;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import androidx.lifecycle.z0;
import c0.s2;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e implements v2.l, u2.g, n2.c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static e f3637w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3638s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f3639t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f3640u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f3641v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e() {
        this(14);
        this.f3638s = 14;
    }

    public static e y(Context context, AttributeSet attributeSet, int[] iArr, int i9) {
        return new e(context, context.obtainStyledAttributes(attributeSet, iArr, i9, 0));
    }

    public final void A(a2.f fVar, int i9, int i10, int i11) {
        int i12 = fVar.f168a0;
        int i13 = fVar.f170b0;
        fVar.f168a0 = 0;
        fVar.f170b0 = 0;
        fVar.K(i10);
        fVar.H(i11);
        if (i12 < 0) {
            fVar.f168a0 = 0;
        } else {
            fVar.f168a0 = i12;
        }
        if (i13 < 0) {
            fVar.f170b0 = 0;
        } else {
            fVar.f170b0 = i13;
        }
        a2.f fVar2 = (a2.f) this.f3641v;
        fVar2.f209s0 = i9;
        fVar2.N();
    }

    public final void B(a2.f fVar) {
        ((ArrayList) this.f3639t).clear();
        int size = fVar.f254p0.size();
        for (int i9 = 0; i9 < size; i9++) {
            a2.e eVar = (a2.e) fVar.f254p0.get(i9);
            int[] iArr = eVar.f196o0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                ((ArrayList) this.f3639t).add(eVar);
            }
        }
        fVar.f208r0.f2260b = true;
    }

    @Override // u2.g
    public final void a() {
    }

    @Override // u2.g
    public final Uri b() {
        return (Uri) this.f3641v;
    }

    @Override // u2.g
    public final ClipDescription c() {
        return (ClipDescription) this.f3640u;
    }

    public final /* synthetic */ Object clone() {
        switch (this.f3638s) {
            case 12:
                e eVar = new e((com.google.android.gms.internal.measurement.c) ((com.google.android.gms.internal.measurement.c) this.f3639t).clone());
                Iterator it = ((List) this.f3641v).iterator();
                while (it.hasNext()) {
                    ((List) eVar.f3641v).add((com.google.android.gms.internal.measurement.c) ((com.google.android.gms.internal.measurement.c) it.next()).clone());
                }
                return eVar;
            default:
                return super.clone();
        }
    }

    @Override // u2.g
    public final Object d() {
        return null;
    }

    @Override // u2.g
    public final Uri e() {
        return (Uri) this.f3639t;
    }

    public final n6.b f() {
        String str = ((Long) this.f3640u) == null ? " tokenExpirationTimestamp" : "";
        if (str.isEmpty()) {
            return new n6.b((String) this.f3639t, ((Long) this.f3640u).longValue(), (n6.f) this.f3641v);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final t0 g(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return h(cls, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final t0 h(Class cls, String str) {
        t0 t0VarA;
        v4.d.m(str, "key");
        y0 y0Var = (y0) this.f3639t;
        y0Var.getClass();
        t0 t0Var = (t0) y0Var.f1616a.get(str);
        if (cls.isInstance(t0Var)) {
            Object obj = (w0) this.f3640u;
            x0 x0Var = obj instanceof x0 ? (x0) obj : null;
            if (x0Var != null) {
                v4.d.j(t0Var);
                x0Var.b(t0Var);
            }
            v4.d.k(t0Var, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return t0Var;
        }
        h3.d dVar = new h3.d((h3.b) this.f3641v);
        dVar.f4814a.put(u0.f1600t, str);
        try {
            t0VarA = ((w0) this.f3640u).d(cls, dVar);
        } catch (AbstractMethodError unused) {
            t0VarA = ((w0) this.f3640u).a(cls);
        }
        y0 y0Var2 = (y0) this.f3639t;
        y0Var2.getClass();
        v4.d.m(t0VarA, "viewModel");
        t0 t0Var2 = (t0) y0Var2.f1616a.put(str, t0VarA);
        if (t0Var2 != null) {
            t0Var2.b();
        }
        return t0VarA;
    }

    public final boolean i(int i9, boolean z) {
        return ((TypedArray) this.f3640u).getBoolean(i9, z);
    }

    public final ColorStateList j(int i9) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!((TypedArray) this.f3640u).hasValue(i9) || (resourceId = ((TypedArray) this.f3640u).getResourceId(i9, 0)) == 0 || (colorStateListC = i2.h.c((Context) this.f3639t, resourceId)) == null) ? ((TypedArray) this.f3640u).getColorStateList(i9) : colorStateListC;
    }

    public final int k(int i9, int i10) {
        return ((TypedArray) this.f3640u).getDimensionPixelOffset(i9, i10);
    }

    public final int l(int i9, int i10) {
        return ((TypedArray) this.f3640u).getDimensionPixelSize(i9, i10);
    }

    public final Drawable m(int i9) {
        int resourceId;
        return (!((TypedArray) this.f3640u).hasValue(i9) || (resourceId = ((TypedArray) this.f3640u).getResourceId(i9, 0)) == 0) ? ((TypedArray) this.f3640u).getDrawable(i9) : j7.h.n((Context) this.f3639t, resourceId);
    }

    @Override // n2.c
    public final void n() {
        ((Animator) this.f3639t).end();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animator from operation " + ((e1) this.f3640u) + " has been canceled.");
        }
    }

    public final Drawable o(int i9) {
        int resourceId;
        Drawable drawableG;
        if (!((TypedArray) this.f3640u).hasValue(i9) || (resourceId = ((TypedArray) this.f3640u).getResourceId(i9, 0)) == 0) {
            return null;
        }
        j.x xVarA = j.x.a();
        Context context = (Context) this.f3639t;
        synchronized (xVarA) {
            drawableG = xVarA.f5562a.g(context, resourceId, true);
        }
        return drawableG;
    }

    public final Typeface p(int i9, int i10, j.x0 x0Var) {
        int resourceId = ((TypedArray) this.f3640u).getResourceId(i9, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f3641v) == null) {
            this.f3641v = new TypedValue();
        }
        Context context = (Context) this.f3639t;
        TypedValue typedValue = (TypedValue) this.f3641v;
        ThreadLocal threadLocal = j2.p.f5652a;
        if (context.isRestricted()) {
            return null;
        }
        return j2.p.b(context, resourceId, typedValue, i10, x0Var, true, false);
    }

    public final int q(int i9, int i10) {
        return ((TypedArray) this.f3640u).getInt(i9, i10);
    }

    public final Location r(String str) {
        try {
            if (((LocationManager) this.f3640u).isProviderEnabled(str)) {
                return ((LocationManager) this.f3640u).getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e9) {
            Log.d("TwilightManager", "Failed to get last known location", e9);
            return null;
        }
    }

    public final int s(int i9, int i10) {
        return ((TypedArray) this.f3640u).getResourceId(i9, i10);
    }

    public final String t(int i9) {
        return ((TypedArray) this.f3640u).getString(i9);
    }

    public final String toString() {
        switch (this.f3638s) {
            case 5:
                String string = "[ ";
                if (((y1.g) this.f3639t) != null) {
                    for (int i9 = 0; i9 < 9; i9++) {
                        StringBuilder sbR = a2.a.r(string);
                        sbR.append(((y1.g) this.f3639t).z[i9]);
                        sbR.append(" ");
                        string = sbR.toString();
                    }
                }
                return string + "] " + ((y1.g) this.f3639t);
            case 10:
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                if (((Uri) this.f3639t) != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf((Uri) this.f3639t));
                }
                if (((String) this.f3640u) != null) {
                    sb.append(" action=");
                    sb.append((String) this.f3640u);
                }
                if (((String) this.f3641v) != null) {
                    sb.append(" mimetype=");
                    sb.append((String) this.f3641v);
                }
                sb.append(" }");
                String string2 = sb.toString();
                v4.d.l(string2, "sb.toString()");
                return string2;
            default:
                return super.toString();
        }
    }

    public final CharSequence u(int i9) {
        return ((TypedArray) this.f3640u).getText(i9);
    }

    public final boolean v(int i9) {
        return ((TypedArray) this.f3640u).hasValue(i9);
    }

    public final boolean w() {
        if (((s2) this.f3639t).getValue() == this.f3641v) {
            Object obj = this.f3640u;
            if (((e) obj) == null || !((e) obj).w()) {
                return false;
            }
        }
        return true;
    }

    public final boolean x(int i9, a2.e eVar, b2.n nVar) {
        b2.b bVar = (b2.b) this.f3640u;
        int[] iArr = eVar.f196o0;
        bVar.f2247a = iArr[0];
        bVar.f2248b = iArr[1];
        bVar.f2249c = eVar.o();
        ((b2.b) this.f3640u).f2250d = eVar.l();
        b2.b bVar2 = (b2.b) this.f3640u;
        bVar2.f2255i = false;
        bVar2.f2256j = i9;
        boolean z = bVar2.f2247a == 3;
        boolean z8 = bVar2.f2248b == 3;
        boolean z9 = z && eVar.V > 0.0f;
        boolean z10 = z8 && eVar.V > 0.0f;
        int[] iArr2 = eVar.f200s;
        if (z9 && iArr2[0] == 4) {
            bVar2.f2247a = 1;
        }
        if (z10 && iArr2[1] == 4) {
            bVar2.f2248b = 1;
        }
        nVar.b(eVar, bVar2);
        eVar.K(((b2.b) this.f3640u).f2251e);
        eVar.H(((b2.b) this.f3640u).f2252f);
        b2.b bVar3 = (b2.b) this.f3640u;
        eVar.D = bVar3.f2254h;
        eVar.E(bVar3.f2253g);
        b2.b bVar4 = (b2.b) this.f3640u;
        bVar4.f2256j = 0;
        return bVar4.f2255i;
    }

    public final void z() {
        ((TypedArray) this.f3640u).recycle();
    }

    public e(int i9) {
        this.f3638s = i9;
        switch (i9) {
            case 14:
                break;
            case 15:
                this.f3639t = y5.g.a();
                break;
            case 16:
                break;
            default:
                this.f3639t = new com.google.android.gms.internal.measurement.c("", 0L, null);
                this.f3640u = new com.google.android.gms.internal.measurement.c("", 0L, null);
                this.f3641v = new ArrayList();
                break;
        }
    }

    public e(a2.f fVar) {
        this.f3638s = 6;
        this.f3639t = new ArrayList();
        this.f3640u = new b2.b();
        this.f3641v = fVar;
    }

    public e(Context context, TypedArray typedArray) {
        this.f3638s = 2;
        this.f3639t = context;
        this.f3640u = typedArray;
    }

    public e(Context context, LocationManager locationManager) {
        this.f3638s = 1;
        this.f3641v = new m0();
        this.f3639t = context;
        this.f3640u = locationManager;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Intent intent) {
        this((Object) intent.getData(), (Object) intent.getAction(), (Comparable) intent.getType(), 10);
        this.f3638s = 10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(y0 y0Var, androidx.fragment.app.n0 n0Var) {
        this(y0Var, n0Var, h3.a.f4813b);
        this.f3638s = 9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(y0 y0Var, androidx.fragment.app.n0 n0Var, int i9) {
        this(y0Var, n0Var);
        this.f3638s = 9;
        v4.d.m(y0Var, "store");
    }

    public e(y0 y0Var, w0 w0Var, h3.b bVar) {
        this.f3638s = 9;
        v4.d.m(y0Var, "store");
        v4.d.m(bVar, "defaultCreationExtras");
        this.f3639t = y0Var;
        this.f3640u = w0Var;
        this.f3641v = bVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(z0 z0Var, w0 w0Var) {
        this(z0Var.getViewModelStore(), w0Var, z0Var instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) z0Var).getDefaultViewModelCreationExtras() : h3.a.f4813b);
        this.f3638s = 9;
        v4.d.m(z0Var, "owner");
    }

    public e(com.google.android.gms.internal.measurement.c cVar) {
        this.f3638s = 12;
        this.f3639t = cVar;
        this.f3640u = (com.google.android.gms.internal.measurement.c) cVar.clone();
        this.f3641v = new ArrayList();
    }

    public e(File file) {
        this.f3638s = 11;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.f3641v = randomAccessFile;
        this.f3640u = randomAccessFile.getFD();
        this.f3639t = new BufferedOutputStream(new FileOutputStream(((RandomAccessFile) this.f3641v).getFD()));
    }

    public /* synthetic */ e(Object obj, Object obj2, Comparable comparable, int i9) {
        this.f3638s = i9;
        this.f3639t = obj;
        this.f3640u = obj2;
        this.f3641v = comparable;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i9) {
        this.f3638s = i9;
        this.f3641v = obj;
        this.f3639t = obj2;
        this.f3640u = obj3;
    }

    public e(p1.s sVar, e eVar) {
        this.f3638s = 4;
        v4.d.m(sVar, "resolveResult");
        this.f3639t = sVar;
        this.f3640u = eVar;
        this.f3641v = ((p1.r) sVar).f7043s;
    }

    public e(y1.f fVar, y1.f fVar2) {
        this.f3638s = 5;
        this.f3641v = fVar;
        this.f3640u = fVar2;
    }
}
