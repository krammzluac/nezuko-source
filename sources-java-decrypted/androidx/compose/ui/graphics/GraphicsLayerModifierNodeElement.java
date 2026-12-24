package androidx.compose.ui.graphics;

import g1.c1;
import g1.h;
import g1.u0;
import n0.n;
import r.y1;
import s0.d0;
import s0.e0;
import s0.f0;
import s0.j0;
import s0.r;
import s0.z;
import v4.d;
import y6.j;

/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerModifierNodeElement extends u0 {
    public final float A;
    public final float B;
    public final long C;
    public final d0 D;
    public final boolean E;
    public final long F;
    public final long G;
    public final int H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f849s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f850t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f851u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f852v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f853w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f854x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f855y;
    public final float z;

    public GraphicsLayerModifierNodeElement(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, long j5, d0 d0Var, boolean z, long j9, long j10, int i9) {
        this.f849s = f9;
        this.f850t = f10;
        this.f851u = f11;
        this.f852v = f12;
        this.f853w = f13;
        this.f854x = f14;
        this.f855y = f15;
        this.z = f16;
        this.A = f17;
        this.B = f18;
        this.C = j5;
        this.D = d0Var;
        this.E = z;
        this.F = j9;
        this.G = j10;
        this.H = i9;
    }

    @Override // g1.u0
    public final n d() {
        f0 f0Var = new f0();
        f0Var.C = this.f849s;
        f0Var.D = this.f850t;
        f0Var.E = this.f851u;
        f0Var.F = this.f852v;
        f0Var.G = this.f853w;
        f0Var.H = this.f854x;
        f0Var.I = this.f855y;
        f0Var.J = this.z;
        f0Var.K = this.A;
        f0Var.L = this.B;
        f0Var.M = this.C;
        f0Var.N = this.D;
        f0Var.O = this.E;
        f0Var.P = this.F;
        f0Var.Q = this.G;
        f0Var.R = this.H;
        f0Var.S = new e0(f0Var);
        return f0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerModifierNodeElement)) {
            return false;
        }
        GraphicsLayerModifierNodeElement graphicsLayerModifierNodeElement = (GraphicsLayerModifierNodeElement) obj;
        if (Float.compare(this.f849s, graphicsLayerModifierNodeElement.f849s) != 0 || Float.compare(this.f850t, graphicsLayerModifierNodeElement.f850t) != 0 || Float.compare(this.f851u, graphicsLayerModifierNodeElement.f851u) != 0 || Float.compare(this.f852v, graphicsLayerModifierNodeElement.f852v) != 0 || Float.compare(this.f853w, graphicsLayerModifierNodeElement.f853w) != 0 || Float.compare(this.f854x, graphicsLayerModifierNodeElement.f854x) != 0 || Float.compare(this.f855y, graphicsLayerModifierNodeElement.f855y) != 0 || Float.compare(this.z, graphicsLayerModifierNodeElement.z) != 0 || Float.compare(this.A, graphicsLayerModifierNodeElement.A) != 0 || Float.compare(this.B, graphicsLayerModifierNodeElement.B) != 0) {
            return false;
        }
        int i9 = j0.f8387c;
        return this.C == graphicsLayerModifierNodeElement.C && d.c(this.D, graphicsLayerModifierNodeElement.D) && this.E == graphicsLayerModifierNodeElement.E && d.c(null, null) && r.c(this.F, graphicsLayerModifierNodeElement.F) && r.c(this.G, graphicsLayerModifierNodeElement.G) && z.b(this.H, graphicsLayerModifierNodeElement.H);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        f0 f0Var = (f0) nVar;
        d.m(f0Var, "node");
        f0Var.C = this.f849s;
        f0Var.D = this.f850t;
        f0Var.E = this.f851u;
        f0Var.F = this.f852v;
        f0Var.G = this.f853w;
        f0Var.H = this.f854x;
        f0Var.I = this.f855y;
        f0Var.J = this.z;
        f0Var.K = this.A;
        f0Var.L = this.B;
        f0Var.M = this.C;
        d0 d0Var = this.D;
        d.m(d0Var, "<set-?>");
        f0Var.N = d0Var;
        f0Var.O = this.E;
        f0Var.P = this.F;
        f0Var.Q = this.G;
        f0Var.R = this.H;
        c1 c1Var = h.p(f0Var, 2).z;
        if (c1Var != null) {
            e0 e0Var = f0Var.S;
            c1Var.D = e0Var;
            c1Var.t0(e0Var, true);
        }
        return f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    public final int hashCode() {
        int i9 = a2.a.i(this.B, a2.a.i(this.A, a2.a.i(this.z, a2.a.i(this.f855y, a2.a.i(this.f854x, a2.a.i(this.f853w, a2.a.i(this.f852v, a2.a.i(this.f851u, a2.a.i(this.f850t, Float.floatToIntBits(this.f849s) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i10 = j0.f8387c;
        long j5 = this.C;
        int iHashCode = (this.D.hashCode() + ((((int) (j5 ^ (j5 >>> 32))) + i9) * 31)) * 31;
        boolean z = this.E;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        int i11 = (iHashCode + r8) * 961;
        int i12 = r.f8403h;
        return ((j.a(this.G) + ((j.a(this.F) + i11) * 31)) * 31) + this.H;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerModifierNodeElement(scaleX=");
        sb.append(this.f849s);
        sb.append(", scaleY=");
        sb.append(this.f850t);
        sb.append(", alpha=");
        sb.append(this.f851u);
        sb.append(", translationX=");
        sb.append(this.f852v);
        sb.append(", translationY=");
        sb.append(this.f853w);
        sb.append(", shadowElevation=");
        sb.append(this.f854x);
        sb.append(", rotationX=");
        sb.append(this.f855y);
        sb.append(", rotationY=");
        sb.append(this.z);
        sb.append(", rotationZ=");
        sb.append(this.A);
        sb.append(", cameraDistance=");
        sb.append(this.B);
        sb.append(", transformOrigin=");
        sb.append((Object) j0.a(this.C));
        sb.append(", shape=");
        sb.append(this.D);
        sb.append(", clip=");
        sb.append(this.E);
        sb.append(", renderEffect=null, ambientShadowColor=");
        y1.n(this.F, sb, ", spotShadowColor=");
        sb.append((Object) r.i(this.G));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.H + ')'));
        sb.append(')');
        return sb.toString();
    }
}
