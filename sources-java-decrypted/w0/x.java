package w0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.util.DisplayMetrics;
import c0.m1;
import c0.v2;

/* JADX INFO: loaded from: classes.dex */
public final class x extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f9579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i7.a f9580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m1 f9581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p.d0 f9585j;

    public x() {
        b bVar = new b();
        bVar.f9426k = 0.0f;
        bVar.f9432q = true;
        bVar.c();
        bVar.f9427l = 0.0f;
        bVar.f9432q = true;
        bVar.c();
        bVar.d(new r.j0(7, this));
        this.f9577b = bVar;
        this.f9578c = true;
        this.f9579d = new a();
        this.f9580e = f.f9482u;
        this.f9581f = c0.e0.z(null, v2.f2645a);
        this.f9584i = r0.f.f7802c;
        this.f9585j = new p.d0(11, this);
    }

    @Override // w0.v
    public final void a(u0.h hVar) {
        v4.d.m(hVar, "<this>");
        e(hVar, 1.0f, null);
    }

    public final void e(u0.h hVar, float f9, s0.s sVar) {
        a aVar;
        a aVar2;
        Bitmap bitmapCreateBitmap;
        v4.d.m(hVar, "<this>");
        s0.s sVar2 = sVar != null ? sVar : (s0.s) this.f9581f.getValue();
        boolean z = this.f9578c;
        a aVar3 = this.f9579d;
        if (z || !r0.f.a(this.f9584i, hVar.d())) {
            float fD = r0.f.d(hVar.d()) / this.f9582g;
            b bVar = this.f9577b;
            bVar.f9428m = fD;
            bVar.f9432q = true;
            bVar.c();
            bVar.f9429n = r0.f.b(hVar.d()) / this.f9583h;
            bVar.f9432q = true;
            bVar.c();
            long jE = q4.a.e((int) Math.ceil(r0.f.d(hVar.d())), (int) Math.ceil(r0.f.b(hVar.d())));
            w1.i layoutDirection = hVar.getLayoutDirection();
            aVar3.getClass();
            v4.d.m(layoutDirection, "layoutDirection");
            p.d0 d0Var = this.f9585j;
            v4.d.m(d0Var, "block");
            s0.d dVar = aVar3.f9405a;
            s0.b bVar2 = aVar3.f9406b;
            if (dVar == null || bVar2 == null) {
                aVar = aVar3;
            } else {
                int i9 = (int) (jE >> 32);
                Bitmap bitmap = dVar.f8371a;
                if (i9 <= bitmap.getWidth()) {
                    aVar = aVar3;
                    if (((int) (jE & 4294967295L)) <= bitmap.getHeight()) {
                        aVar2 = aVar;
                    }
                    aVar2.f9407c = jE;
                    long jG0 = q4.a.G0(jE);
                    u0.c cVar = aVar2.f9408d;
                    u0.a aVar4 = cVar.f8942s;
                    w1.b bVar3 = aVar4.f8936a;
                    w1.i iVar = aVar4.f8937b;
                    s0.p pVar = aVar4.f8938c;
                    long j5 = aVar4.f8939d;
                    aVar4.f8936a = hVar;
                    aVar4.f8937b = layoutDirection;
                    aVar4.f8938c = bVar2;
                    aVar4.f8939d = jG0;
                    bVar2.e();
                    u0.f.e(cVar, s0.r.f8397b, 0L, 62);
                    d0Var.invoke(cVar);
                    bVar2.a();
                    u0.a aVar5 = cVar.f8942s;
                    aVar5.getClass();
                    v4.d.m(bVar3, "<set-?>");
                    aVar5.f8936a = bVar3;
                    v4.d.m(iVar, "<set-?>");
                    aVar5.f8937b = iVar;
                    v4.d.m(pVar, "<set-?>");
                    aVar5.f8938c = pVar;
                    aVar5.f8939d = j5;
                    dVar.f8371a.prepareToDraw();
                    this.f9578c = false;
                    this.f9584i = hVar.d();
                } else {
                    aVar = aVar3;
                }
            }
            int i10 = (int) (jE >> 32);
            int i11 = (int) (4294967295L & jE);
            t0.p pVar2 = t0.e.f8720c;
            v4.d.m(pVar2, "colorSpace");
            Bitmap.Config configM = androidx.compose.ui.graphics.a.m(0);
            if (Build.VERSION.SDK_INT >= 26) {
                bitmapCreateBitmap = s0.j.c(i10, i11, 0, true, pVar2);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i10, i11, configM);
                v4.d.l(bitmapCreateBitmap, "createBitmap(\n          …   bitmapConfig\n        )");
                bitmapCreateBitmap.setHasAlpha(true);
            }
            dVar = new s0.d(bitmapCreateBitmap);
            Canvas canvas = s0.c.f8366a;
            bVar2 = new s0.b();
            bVar2.f8356a = new Canvas(dVar.f8371a);
            aVar2 = aVar;
            aVar2.f9405a = dVar;
            aVar2.f9406b = bVar2;
            aVar2.f9407c = jE;
            long jG1 = q4.a.G0(jE);
            u0.c cVar2 = aVar2.f9408d;
            u0.a aVar6 = cVar2.f8942s;
            w1.b bVar4 = aVar6.f8936a;
            w1.i iVar2 = aVar6.f8937b;
            s0.p pVar3 = aVar6.f8938c;
            long j9 = aVar6.f8939d;
            aVar6.f8936a = hVar;
            aVar6.f8937b = layoutDirection;
            aVar6.f8938c = bVar2;
            aVar6.f8939d = jG1;
            bVar2.e();
            u0.f.e(cVar2, s0.r.f8397b, 0L, 62);
            d0Var.invoke(cVar2);
            bVar2.a();
            u0.a aVar7 = cVar2.f8942s;
            aVar7.getClass();
            v4.d.m(bVar4, "<set-?>");
            aVar7.f8936a = bVar4;
            v4.d.m(iVar2, "<set-?>");
            aVar7.f8937b = iVar2;
            v4.d.m(pVar3, "<set-?>");
            aVar7.f8938c = pVar3;
            aVar7.f8939d = j9;
            dVar.f8371a.prepareToDraw();
            this.f9578c = false;
            this.f9584i = hVar.d();
        } else {
            aVar2 = aVar3;
        }
        aVar2.getClass();
        s0.d dVar2 = aVar2.f9405a;
        if (dVar2 == null) {
            throw new IllegalStateException("drawCachedImage must be invoked first before attempting to draw the result into another destination".toString());
        }
        long j10 = aVar2.f9407c;
        int i12 = u0.f.f8948a;
        long j11 = w1.g.f9609b;
        u0.j jVar = u0.j.f8953b;
        u0.h.f8952p.getClass();
        hVar.G(dVar2, j11, j10, j11, j10, f9, jVar, sVar2, u0.g.f8950b, u0.g.f8951c);
    }

    public final String toString() {
        String str = "Params: \tname: " + this.f9577b.f9424i + "\n\tviewportWidth: " + this.f9582g + "\n\tviewportHeight: " + this.f9583h + "\n";
        v4.d.l(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }
}
