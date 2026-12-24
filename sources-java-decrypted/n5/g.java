package n5;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.provider.Settings;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {
    public static final f I = new f("indicatorLevel");
    public final j D;
    public final a3.i E;
    public final a3.h F;
    public float G;
    public boolean H;

    public g(Context context, p pVar, l lVar) {
        super(context, pVar);
        this.H = false;
        this.D = lVar;
        lVar.f6711b = this;
        a3.i iVar = new a3.i();
        this.E = iVar;
        iVar.f290b = 1.0f;
        iVar.f291c = false;
        iVar.f289a = Math.sqrt(50.0f);
        iVar.f291c = false;
        a3.h hVar = new a3.h(this);
        this.F = hVar;
        hVar.f286m = iVar;
        if (this.z != 1.0f) {
            this.z = 1.0f;
            invalidateSelf();
        }
    }

    @Override // n5.i
    public final boolean d(boolean z, boolean z8, boolean z9) {
        boolean zD = super.d(z, z8, z9);
        a aVar = this.f6705u;
        ContentResolver contentResolver = this.f6703s.getContentResolver();
        aVar.getClass();
        float f9 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f9 == 0.0f) {
            this.H = true;
        } else {
            this.H = false;
            float f10 = 50.0f / f9;
            a3.i iVar = this.E;
            iVar.getClass();
            if (f10 <= 0.0f) {
                throw new IllegalArgumentException("Spring stiffness constant must be positive.");
            }
            iVar.f289a = Math.sqrt(f10);
            iVar.f291c = false;
        }
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.D.c(canvas, getBounds(), b());
            j jVar = this.D;
            Paint paint = this.A;
            jVar.b(canvas, paint);
            this.D.a(canvas, paint, 0.0f, this.G, i8.d.m(this.f6704t.f6697c[0], this.B));
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((p) ((l) this.D).f6710a).f6695a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.D.getClass();
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.F.b();
        this.G = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        boolean z = this.H;
        a3.h hVar = this.F;
        if (z) {
            hVar.b();
            this.G = i9 / 10000.0f;
            invalidateSelf();
        } else {
            hVar.f275b = this.G * 10000.0f;
            hVar.f276c = true;
            float f9 = i9;
            if (hVar.f279f) {
                hVar.f287n = f9;
            } else {
                if (hVar.f286m == null) {
                    hVar.f286m = new a3.i(f9);
                }
                a3.i iVar = hVar.f286m;
                double d9 = f9;
                iVar.f297i = d9;
                double d10 = (float) d9;
                if (d10 > hVar.f280g) {
                    throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
                }
                if (d10 < hVar.f281h) {
                    throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
                }
                double dAbs = Math.abs(hVar.f283j * 0.75f);
                iVar.f292d = dAbs;
                iVar.f293e = dAbs * 62.5d;
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                boolean z8 = hVar.f279f;
                if (!z8 && !z8) {
                    hVar.f279f = true;
                    if (!hVar.f276c) {
                        hVar.f275b = hVar.f278e.h(hVar.f277d);
                    }
                    float f10 = hVar.f275b;
                    if (f10 > hVar.f280g || f10 < hVar.f281h) {
                        throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                    }
                    ThreadLocal threadLocal = a3.d.f258g;
                    if (threadLocal.get() == null) {
                        threadLocal.set(new a3.d());
                    }
                    a3.d dVar = (a3.d) threadLocal.get();
                    ArrayList arrayList = dVar.f260b;
                    if (arrayList.size() == 0) {
                        if (dVar.f262d == null) {
                            dVar.f262d = new a3.c(dVar.f261c);
                        }
                        dVar.f262d.p();
                    }
                    if (!arrayList.contains(hVar)) {
                        arrayList.add(hVar);
                    }
                }
            }
        }
        return true;
    }
}
