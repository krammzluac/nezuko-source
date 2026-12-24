package s0;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends n0.n implements g1.a0 {
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public long M;
    public d0 N;
    public boolean O;
    public long P;
    public long Q;
    public int R;
    public e0 S;

    @Override // g1.a0
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        v4.d.m(yVar, "$this$measure");
        e1.i0 i0VarA = uVar.a(j5);
        return yVar.f(i0VarA.f4108s, i0VarA.f4109t, z6.r.f11104s, new r.p(i0VarA, 15, this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.C);
        sb.append(", scaleY=");
        sb.append(this.D);
        sb.append(", alpha = ");
        sb.append(this.E);
        sb.append(", translationX=");
        sb.append(this.F);
        sb.append(", translationY=");
        sb.append(this.G);
        sb.append(", shadowElevation=");
        sb.append(this.H);
        sb.append(", rotationX=");
        sb.append(this.I);
        sb.append(", rotationY=");
        sb.append(this.J);
        sb.append(", rotationZ=");
        sb.append(this.K);
        sb.append(", cameraDistance=");
        sb.append(this.L);
        sb.append(", transformOrigin=");
        sb.append((Object) j0.a(this.M));
        sb.append(", shape=");
        sb.append(this.N);
        sb.append(", clip=");
        sb.append(this.O);
        sb.append(", renderEffect=null, ambientShadowColor=");
        y1.n(this.P, sb, ", spotShadowColor=");
        y1.n(this.Q, sb, ", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.R + ')'));
        sb.append(')');
        return sb.toString();
    }
}
