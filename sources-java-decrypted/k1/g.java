package k1;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import s0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f5784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f5785h;

    public g(i iVar, long j5, int i9, boolean z) {
        boolean z8;
        int iE;
        this.f5778a = iVar;
        this.f5779b = i9;
        if (w1.a.h(j5) != 0 || w1.a.g(j5) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = iVar.f5792e;
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        float f9 = 0.0f;
        while (true) {
            if (i10 >= size) {
                z8 = false;
                break;
            }
            k kVar = (k) arrayList2.get(i10);
            l lVar = kVar.f5800a;
            int iF = w1.a.f(j5);
            if (w1.a.c(j5)) {
                iE = w1.a.e(j5) - ((int) Math.ceil(f9));
                if (iE < 0) {
                    iE = 0;
                }
            } else {
                iE = w1.a.e(j5);
            }
            long jB = a6.b.b(iF, iE, 5);
            int i12 = this.f5779b - i11;
            v4.d.m(lVar, "paragraphIntrinsics");
            a aVar = new a((s1.c) lVar, i12, z, jB);
            float fB = aVar.b() + f9;
            l1.s sVar = aVar.f5757d;
            int i13 = i11 + sVar.f6306e;
            arrayList.add(new j(aVar, kVar.f5801b, kVar.f5802c, i11, i13, f9, fB));
            if (sVar.f6304c) {
                i11 = i13;
            } else {
                i11 = i13;
                if (i11 != this.f5779b || i10 == v4.d.K(this.f5778a.f5792e)) {
                    i10++;
                    f9 = fB;
                }
            }
            z8 = true;
            f9 = fB;
            break;
        }
        this.f5782e = f9;
        this.f5783f = i11;
        this.f5780c = z8;
        this.f5785h = arrayList;
        this.f5781d = w1.a.f(j5);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i14 = 0; i14 < size2; i14++) {
            j jVar = (j) arrayList.get(i14);
            List list = jVar.f5793a.f5759f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i15 = 0; i15 < size3; i15++) {
                r0.d dVar = (r0.d) list.get(i15);
                arrayList4.add(dVar != null ? dVar.f(s7.z.f(0.0f, jVar.f5798f)) : null);
            }
            z6.m.A0(arrayList4, arrayList3);
        }
        if (arrayList3.size() < this.f5778a.f5789b.size()) {
            int size4 = this.f5778a.f5789b.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i16 = 0; i16 < size4; i16++) {
                arrayList5.add(null);
            }
            arrayList3 = z6.o.M0(arrayList5, arrayList3);
        }
        this.f5784g = arrayList3;
    }

    public static void a(g gVar, s0.p pVar, long j5, s0.c0 c0Var, v1.l lVar, u0.e eVar) {
        u0.h.f8952p.getClass();
        int i9 = u0.g.f8950b;
        gVar.getClass();
        pVar.e();
        ArrayList arrayList = gVar.f5785h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            j jVar = (j) arrayList.get(i10);
            a aVar = jVar.f5793a;
            aVar.getClass();
            s1.c cVar = aVar.f5754a;
            s1.d dVar = cVar.f8428g;
            s0.e eVar2 = dVar.f8434a;
            int i11 = eVar2.f8373b;
            if (j5 != s0.r.f8402g) {
                eVar2.c(j5);
                eVar2.d(null);
            }
            dVar.c(c0Var);
            dVar.d(lVar);
            dVar.b(eVar);
            dVar.f8434a.b(i9);
            aVar.d(pVar);
            cVar.f8428g.f8434a.b(i11);
            pVar.o(0.0f, jVar.f5793a.b());
        }
        pVar.a();
    }

    public static void b(g gVar, s0.p pVar, s0.n nVar, float f9, s0.c0 c0Var, v1.l lVar, u0.e eVar) {
        u0.h.f8952p.getClass();
        int i9 = u0.g.f8950b;
        gVar.getClass();
        pVar.e();
        ArrayList arrayList = gVar.f5785h;
        if (arrayList.size() <= 1 || (nVar instanceof g0)) {
            q4.a.M(gVar, pVar, nVar, f9, c0Var, lVar, eVar, i9);
        } else if (nVar instanceof s0.o) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i10 = 0; i10 < size; i10++) {
                j jVar = (j) arrayList.get(i10);
                fB += jVar.f5793a.b();
                fMax = Math.max(fMax, jVar.f5793a.c());
            }
            s7.z.i(fMax, fB);
            Matrix matrix = new Matrix();
            Shader shader = ((s0.o) nVar).f8395c;
            shader.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                j jVar2 = (j) arrayList.get(i11);
                jVar2.f5793a.e(pVar, new s0.o(shader), f9, c0Var, lVar, eVar, i9);
                a aVar = jVar2.f5793a;
                pVar.o(0.0f, aVar.b());
                matrix.setTranslate(0.0f, -aVar.b());
                shader.setLocalMatrix(matrix);
            }
        }
        pVar.a();
    }

    public final void c(int i9) {
        int i10 = this.f5783f;
        if (i9 < 0 || i9 >= i10) {
            throw new IllegalArgumentException(("lineIndex(" + i9 + ") is out of bounds [0, " + i10 + ')').toString());
        }
    }
}
