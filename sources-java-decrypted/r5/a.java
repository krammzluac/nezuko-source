package r5;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f7976i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f7977j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f7978k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f7979l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f7980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f7981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f7982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f7986g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f7987h;

    public a() {
        Paint paint = new Paint();
        this.f7987h = paint;
        this.f7980a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f7981b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f7982c = new Paint(paint2);
    }

    public final void a(int i9) {
        this.f7983d = k2.a.e(i9, 68);
        this.f7984e = k2.a.e(i9, 20);
        this.f7985f = k2.a.e(i9, 0);
        this.f7980a.setColor(this.f7983d);
    }
}
