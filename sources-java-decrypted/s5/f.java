package s5;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f8506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k5.a f8507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f8508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f8509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ColorStateList f8510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f8511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f8512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f8513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f8514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8518m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8519n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f8520o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f8521p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8522q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8523r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f8524s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f8525t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Paint.Style f8526u;

    public f(f fVar) {
        this.f8508c = null;
        this.f8509d = null;
        this.f8510e = null;
        this.f8511f = null;
        this.f8512g = PorterDuff.Mode.SRC_IN;
        this.f8513h = null;
        this.f8514i = 1.0f;
        this.f8515j = 1.0f;
        this.f8517l = 255;
        this.f8518m = 0.0f;
        this.f8519n = 0.0f;
        this.f8520o = 0.0f;
        this.f8521p = 0;
        this.f8522q = 0;
        this.f8523r = 0;
        this.f8524s = 0;
        this.f8525t = false;
        this.f8526u = Paint.Style.FILL_AND_STROKE;
        this.f8506a = fVar.f8506a;
        this.f8507b = fVar.f8507b;
        this.f8516k = fVar.f8516k;
        this.f8508c = fVar.f8508c;
        this.f8509d = fVar.f8509d;
        this.f8512g = fVar.f8512g;
        this.f8511f = fVar.f8511f;
        this.f8517l = fVar.f8517l;
        this.f8514i = fVar.f8514i;
        this.f8523r = fVar.f8523r;
        this.f8521p = fVar.f8521p;
        this.f8525t = fVar.f8525t;
        this.f8515j = fVar.f8515j;
        this.f8518m = fVar.f8518m;
        this.f8519n = fVar.f8519n;
        this.f8520o = fVar.f8520o;
        this.f8522q = fVar.f8522q;
        this.f8524s = fVar.f8524s;
        this.f8510e = fVar.f8510e;
        this.f8526u = fVar.f8526u;
        if (fVar.f8513h != null) {
            this.f8513h = new Rect(fVar.f8513h);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f8531w = true;
        return gVar;
    }

    public f(k kVar) {
        this.f8508c = null;
        this.f8509d = null;
        this.f8510e = null;
        this.f8511f = null;
        this.f8512g = PorterDuff.Mode.SRC_IN;
        this.f8513h = null;
        this.f8514i = 1.0f;
        this.f8515j = 1.0f;
        this.f8517l = 255;
        this.f8518m = 0.0f;
        this.f8519n = 0.0f;
        this.f8520o = 0.0f;
        this.f8521p = 0;
        this.f8522q = 0;
        this.f8523r = 0;
        this.f8524s = 0;
        this.f8525t = false;
        this.f8526u = Paint.Style.FILL_AND_STROKE;
        this.f8506a = kVar;
        this.f8507b = null;
    }
}
