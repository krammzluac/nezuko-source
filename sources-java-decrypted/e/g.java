package e;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends Drawable.ConstantState {
    public boolean A;
    public ColorFilter B;
    public boolean C;
    public ColorStateList D;
    public PorterDuff.Mode E;
    public boolean F;
    public boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources f4057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray f4061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable[] f4062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f4066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4073r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4074s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4075t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4076u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4077v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4078w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4079x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4080y;
    public int z;

    public g(g gVar, h hVar, Resources resources) {
        this.f4064i = false;
        this.f4067l = false;
        this.f4078w = true;
        this.f4080y = 0;
        this.z = 0;
        this.f4056a = hVar;
        this.f4057b = resources != null ? resources : gVar != null ? gVar.f4057b : null;
        int i9 = gVar != null ? gVar.f4058c : 0;
        int i10 = h.E;
        i9 = resources != null ? resources.getDisplayMetrics().densityDpi : i9;
        i9 = i9 == 0 ? 160 : i9;
        this.f4058c = i9;
        if (gVar == null) {
            this.f4062g = new Drawable[10];
            this.f4063h = 0;
            return;
        }
        this.f4059d = gVar.f4059d;
        this.f4060e = gVar.f4060e;
        this.f4076u = true;
        this.f4077v = true;
        this.f4064i = gVar.f4064i;
        this.f4067l = gVar.f4067l;
        this.f4078w = gVar.f4078w;
        this.f4079x = gVar.f4079x;
        this.f4080y = gVar.f4080y;
        this.z = gVar.z;
        this.A = gVar.A;
        this.B = gVar.B;
        this.C = gVar.C;
        this.D = gVar.D;
        this.E = gVar.E;
        this.F = gVar.F;
        this.G = gVar.G;
        if (gVar.f4058c == i9) {
            if (gVar.f4065j) {
                this.f4066k = gVar.f4066k != null ? new Rect(gVar.f4066k) : null;
                this.f4065j = true;
            }
            if (gVar.f4068m) {
                this.f4069n = gVar.f4069n;
                this.f4070o = gVar.f4070o;
                this.f4071p = gVar.f4071p;
                this.f4072q = gVar.f4072q;
                this.f4068m = true;
            }
        }
        if (gVar.f4073r) {
            this.f4074s = gVar.f4074s;
            this.f4073r = true;
        }
        if (gVar.f4075t) {
            this.f4075t = true;
        }
        Drawable[] drawableArr = gVar.f4062g;
        this.f4062g = new Drawable[drawableArr.length];
        this.f4063h = gVar.f4063h;
        SparseArray sparseArray = gVar.f4061f;
        this.f4061f = sparseArray != null ? sparseArray.clone() : new SparseArray(this.f4063h);
        int i11 = this.f4063h;
        for (int i12 = 0; i12 < i11; i12++) {
            Drawable drawable = drawableArr[i12];
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    this.f4061f.put(i12, constantState);
                } else {
                    this.f4062g[i12] = drawableArr[i12];
                }
            }
        }
    }

    public final int a(Drawable drawable) {
        int i9 = this.f4063h;
        if (i9 >= this.f4062g.length) {
            int i10 = i9 + 10;
            i iVar = (i) this;
            Drawable[] drawableArr = new Drawable[i10];
            Drawable[] drawableArr2 = iVar.f4062g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i9);
            }
            iVar.f4062g = drawableArr;
            int[][] iArr = new int[i10][];
            System.arraycopy(iVar.H, 0, iArr, 0, i9);
            iVar.H = iArr;
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.f4056a);
        this.f4062g[i9] = drawable;
        this.f4063h++;
        this.f4060e = drawable.getChangingConfigurations() | this.f4060e;
        this.f4073r = false;
        this.f4075t = false;
        this.f4066k = null;
        this.f4065j = false;
        this.f4068m = false;
        this.f4076u = false;
        return i9;
    }

    public final void b() {
        this.f4068m = true;
        c();
        int i9 = this.f4063h;
        Drawable[] drawableArr = this.f4062g;
        this.f4070o = -1;
        this.f4069n = -1;
        this.f4072q = 0;
        this.f4071p = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            Drawable drawable = drawableArr[i10];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.f4069n) {
                this.f4069n = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.f4070o) {
                this.f4070o = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.f4071p) {
                this.f4071p = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.f4072q) {
                this.f4072q = minimumHeight;
            }
        }
    }

    public final void c() {
        SparseArray sparseArray = this.f4061f;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i9 = 0; i9 < size; i9++) {
                int iKeyAt = this.f4061f.keyAt(i9);
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f4061f.valueAt(i9);
                Drawable[] drawableArr = this.f4062g;
                Drawable drawableNewDrawable = constantState.newDrawable(this.f4057b);
                if (Build.VERSION.SDK_INT >= 23) {
                    s4.h.i0(drawableNewDrawable, this.f4079x);
                }
                Drawable drawableMutate = drawableNewDrawable.mutate();
                drawableMutate.setCallback(this.f4056a);
                drawableArr[iKeyAt] = drawableMutate;
            }
            this.f4061f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        int i9 = this.f4063h;
        Drawable[] drawableArr = this.f4062g;
        for (int i10 = 0; i10 < i9; i10++) {
            Drawable drawable = drawableArr[i10];
            if (drawable == null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f4061f.get(i10);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            } else if (l2.b.b(drawable)) {
                return true;
            }
        }
        return false;
    }

    public final Drawable d(int i9) {
        int iIndexOfKey;
        Drawable drawable = this.f4062g[i9];
        if (drawable != null) {
            return drawable;
        }
        SparseArray sparseArray = this.f4061f;
        if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i9)) < 0) {
            return null;
        }
        Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f4061f.valueAt(iIndexOfKey)).newDrawable(this.f4057b);
        if (Build.VERSION.SDK_INT >= 23) {
            s4.h.i0(drawableNewDrawable, this.f4079x);
        }
        Drawable drawableMutate = drawableNewDrawable.mutate();
        drawableMutate.setCallback(this.f4056a);
        this.f4062g[i9] = drawableMutate;
        this.f4061f.removeAt(iIndexOfKey);
        if (this.f4061f.size() == 0) {
            this.f4061f = null;
        }
        return drawableMutate;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f4059d | this.f4060e;
    }
}
