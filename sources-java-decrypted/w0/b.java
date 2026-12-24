package w0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f9417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9418c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f9419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s0.g f9421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q0.d f9422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i7.a f9423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f9431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9432q;

    public b() {
        int i9 = b1.f9434a;
        this.f9419d = z6.q.f11103s;
        this.f9420e = true;
        this.f9424i = "";
        this.f9428m = 1.0f;
        this.f9429n = 1.0f;
        this.f9432q = true;
    }

    @Override // w0.v
    public final void a(u0.h hVar) {
        v4.d.m(hVar, "<this>");
        if (this.f9432q) {
            float[] fArr = this.f9417b;
            if (fArr == null) {
                fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
                this.f9417b = fArr;
            } else {
                s0.z.f(fArr);
            }
            s0.z.g(fArr, this.f9430o + this.f9426k, this.f9431p + this.f9427l);
            double d9 = (((double) this.f9425j) * 3.141592653589793d) / 180.0d;
            float fCos = (float) Math.cos(d9);
            float fSin = (float) Math.sin(d9);
            float f9 = fArr[0];
            float f10 = fArr[4];
            float f11 = (fSin * f10) + (fCos * f9);
            float f12 = -fSin;
            float f13 = (f10 * fCos) + (f9 * f12);
            float f14 = fArr[1];
            float f15 = fArr[5];
            float f16 = (fSin * f15) + (fCos * f14);
            float f17 = (f15 * fCos) + (f14 * f12);
            float f18 = fArr[2];
            float f19 = fArr[6];
            float f20 = (fSin * f19) + (fCos * f18);
            float f21 = (f19 * fCos) + (f18 * f12);
            float f22 = fArr[3];
            float f23 = fArr[7];
            float f24 = (fSin * f23) + (fCos * f22);
            float f25 = (fCos * f23) + (f12 * f22);
            fArr[0] = f11;
            fArr[1] = f16;
            fArr[2] = f20;
            fArr[3] = f24;
            fArr[4] = f13;
            fArr[5] = f17;
            fArr[6] = f21;
            fArr[7] = f25;
            float f26 = this.f9428m;
            float f27 = this.f9429n;
            fArr[0] = f11 * f26;
            fArr[1] = f16 * f26;
            fArr[2] = f20 * f26;
            fArr[3] = f24 * f26;
            fArr[4] = f13 * f27;
            fArr[5] = f17 * f27;
            fArr[6] = f21 * f27;
            fArr[7] = f25 * f27;
            fArr[8] = fArr[8] * 1.0f;
            fArr[9] = fArr[9] * 1.0f;
            fArr[10] = fArr[10] * 1.0f;
            fArr[11] = fArr[11] * 1.0f;
            s0.z.g(fArr, -this.f9426k, -this.f9427l);
            this.f9432q = false;
        }
        if (this.f9420e) {
            if (!this.f9419d.isEmpty()) {
                q0.d dVar = this.f9422g;
                if (dVar == null) {
                    dVar = new q0.d(1);
                    this.f9422g = dVar;
                } else {
                    ((List) dVar.f7339s).clear();
                }
                s0.g gVarE = this.f9421f;
                if (gVarE == null) {
                    gVarE = androidx.compose.ui.graphics.a.e();
                    this.f9421f = gVarE;
                } else {
                    gVarE.c();
                }
                List list = this.f9419d;
                v4.d.m(list, "nodes");
                ((List) dVar.f7339s).addAll(list);
                dVar.b(gVarE);
            }
            this.f9420e = false;
        }
        u0.b bVarA = hVar.A();
        long jB = bVarA.b();
        bVarA.a().e();
        float[] fArr2 = this.f9417b;
        u0.d dVar2 = bVarA.f8940a;
        if (fArr2 != null) {
            dVar2.getClass();
            dVar2.f8946a.a().k(fArr2);
        }
        s0.g gVar = this.f9421f;
        if ((!this.f9419d.isEmpty()) && gVar != null) {
            dVar2.getClass();
            dVar2.f8946a.a().p(gVar, 1);
        }
        ArrayList arrayList = this.f9418c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((v) arrayList.get(i9)).a(hVar);
        }
        bVarA.a().a();
        bVarA.c(jB);
    }

    @Override // w0.v
    public final i7.a b() {
        return this.f9423h;
    }

    @Override // w0.v
    public final void d(i7.a aVar) {
        this.f9423h = aVar;
        ArrayList arrayList = this.f9418c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((v) arrayList.get(i9)).d(aVar);
        }
    }

    public final void e(int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            ArrayList arrayList = this.f9418c;
            if (i9 < arrayList.size()) {
                ((v) arrayList.get(i9)).d(null);
                arrayList.remove(i9);
            }
        }
        c();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f9424i);
        ArrayList arrayList = this.f9418c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            v vVar = (v) arrayList.get(i9);
            sb.append("\t");
            sb.append(vVar.toString());
            sb.append("\n");
        }
        String string = sb.toString();
        v4.d.l(string, "sb.toString()");
        return string;
    }
}
