package w0;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s0.n f9490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9491c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f9492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s0.n f9495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9500l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9501m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9502n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9503o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9504p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public u0.k f9505q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s0.g f9506r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s0.g f9507s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final y6.c f9508t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final q0.d f9509u;

    public g() {
        int i9 = b1.f9434a;
        this.f9492d = z6.q.f11103s;
        this.f9493e = 1.0f;
        this.f9496h = 0;
        this.f9497i = 0;
        this.f9498j = 4.0f;
        this.f9500l = 1.0f;
        this.f9502n = true;
        this.f9503o = true;
        this.f9504p = true;
        this.f9506r = androidx.compose.ui.graphics.a.e();
        this.f9507s = androidx.compose.ui.graphics.a.e();
        this.f9508t = v4.d.R(f.f9481t);
        this.f9509u = new q0.d(1);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 ??, still in use, count: 1, list:
          (r1v1 ?? I:u0.k) from 0x0069: IPUT (r1v1 ?? I:u0.k), (r14v0 'this' ?? I:w0.g A[IMMUTABLE_TYPE, THIS]) (LINE:106) w0.g.q u0.k
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // w0.v
    public final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 ??, still in use, count: 1, list:
          (r1v1 ?? I:u0.k) from 0x0069: IPUT (r1v1 ?? I:u0.k), (r14v0 'this' ?? I:w0.g A[IMMUTABLE_TYPE, THIS]) (LINE:106) w0.g.q u0.k
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public final void e() {
        Path path;
        s0.g gVar = this.f9507s;
        gVar.c();
        float f9 = this.f9499k;
        s0.g gVar2 = this.f9506r;
        if (f9 == 0.0f && this.f9500l == 1.0f) {
            long j5 = r0.c.f7783b;
            gVar.getClass();
            v4.d.m(gVar2, "path");
            gVar.f8379a.addPath(gVar2.f8379a, r0.c.c(j5), r0.c.d(j5));
            return;
        }
        y6.c cVar = this.f9508t;
        s0.h hVar = (s0.h) cVar.getValue();
        if (gVar2 != null) {
            hVar.getClass();
            path = gVar2.f8379a;
        } else {
            path = null;
        }
        hVar.f8383a.setPath(path, false);
        float length = ((s0.h) cVar.getValue()).f8383a.getLength();
        float f10 = this.f9499k;
        float f11 = this.f9501m;
        float f12 = ((f10 + f11) % 1.0f) * length;
        float f13 = ((this.f9500l + f11) % 1.0f) * length;
        if (f12 <= f13) {
            ((s0.h) cVar.getValue()).a(f12, f13, gVar);
        } else {
            ((s0.h) cVar.getValue()).a(f12, length, gVar);
            ((s0.h) cVar.getValue()).a(0.0f, f13, gVar);
        }
    }

    public final String toString() {
        return this.f9506r.toString();
    }
}
