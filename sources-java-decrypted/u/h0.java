package u;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i7.h f8869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q4.a f8871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f8872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e1.i0[] f8873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0[] f8874g;

    public h0(int i9, i7.h hVar, float f9, int i10, q4.a aVar, List list, e1.i0[] i0VarArr) {
        this.f8868a = i9;
        this.f8869b = hVar;
        this.f8870c = i10;
        this.f8871d = aVar;
        this.f8872e = list;
        this.f8873f = i0VarArr;
        int size = list.size();
        i0[] i0VarArr2 = new i0[size];
        for (int i11 = 0; i11 < size; i11++) {
            e1.u uVar = (e1.u) this.f8872e.get(i11);
            v4.d.m(uVar, "<this>");
            Object objN = uVar.n();
            i0VarArr2[i11] = objN instanceof i0 ? (i0) objN : null;
        }
        this.f8874g = i0VarArr2;
    }

    public final int a(e1.i0 i0Var) {
        return this.f8868a == 1 ? i0Var.f4109t : i0Var.f4108s;
    }

    public final int b(e1.i0 i0Var) {
        v4.d.m(i0Var, "<this>");
        return this.f8868a == 1 ? i0Var.f4108s : i0Var.f4109t;
    }
}
