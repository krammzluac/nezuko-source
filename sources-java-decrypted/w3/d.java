package w3;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f9637a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f9638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f9639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f9640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f9645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9649m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9650n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Path f9651o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f9652p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f9653q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9654r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9655s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9656t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9657u;

    public d() {
        Paint paint = new Paint();
        this.f9638b = paint;
        Paint paint2 = new Paint();
        this.f9639c = paint2;
        Paint paint3 = new Paint();
        this.f9640d = paint3;
        this.f9641e = 0.0f;
        this.f9642f = 0.0f;
        this.f9643g = 0.0f;
        this.f9644h = 5.0f;
        this.f9652p = 1.0f;
        this.f9656t = 255;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint3.setColor(0);
    }

    public final void a(int i9) {
        this.f9646j = i9;
        this.f9657u = this.f9645i[i9];
    }
}
