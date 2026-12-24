package g1;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f4607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f4608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c1 f4609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f4610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n0.n f4611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0.h f4612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d0.h f4613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w0 f4614h;

    public x0(i0 i0Var) {
        v4.d.m(i0Var, "layoutNode");
        this.f4607a = i0Var;
        v vVar = new v(i0Var);
        this.f4608b = vVar;
        this.f4609c = vVar;
        u uVar = vVar.V;
        this.f4610d = uVar;
        this.f4611e = uVar;
    }

    public static n0.n b(n0.m mVar, n0.n nVar) {
        n0.n nVarD;
        if (mVar instanceof u0) {
            nVarD = ((u0) mVar).d();
            v4.d.m(nVarD, "node");
            int i9 = nVarD instanceof a0 ? 3 : 1;
            if (nVarD instanceof o) {
                i9 |= 4;
            }
            if (nVarD instanceof q1) {
                i9 |= 8;
            }
            if (nVarD instanceof n1) {
                i9 |= 16;
            }
            if (nVarD instanceof f1.f) {
                i9 |= 32;
            }
            if (nVarD instanceof m1) {
                i9 |= 64;
            }
            if (nVarD instanceof z) {
                i9 |= 128;
            }
            if (nVarD instanceof p) {
                i9 |= 256;
            }
            if (nVarD instanceof w) {
                i9 |= 512;
            }
            if (nVarD instanceof q0.q) {
                i9 |= 1024;
            }
            if (nVarD instanceof q0.j) {
                i9 |= 2048;
            }
            if (nVarD instanceof q0.c) {
                i9 |= 4096;
            }
            if (nVarD instanceof z0.d) {
                i9 |= 8192;
            }
            if (nVarD instanceof d1.a) {
                i9 |= 16384;
            }
            nVarD.f6640t = i9;
        } else {
            v4.d.m(mVar, "element");
            e eVar = new e();
            eVar.f6640t = h.h(mVar);
            eVar.C = mVar;
            eVar.D = true;
            eVar.F = new HashSet();
            nVarD = eVar;
        }
        if (!(!nVarD.B)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        nVarD.z = true;
        n0.n nVar2 = nVar.f6642v;
        if (nVar2 != null) {
            nVar2.f6643w = nVarD;
            nVarD.f6642v = nVar2;
        }
        nVar.f6642v = nVarD;
        nVarD.f6643w = nVar;
        return nVarD;
    }

    public static n0.n c(n0.n nVar) {
        if (nVar.B) {
            h.g(nVar, 2);
            nVar.j();
        }
        n0.n nVar2 = nVar.f6643w;
        n0.n nVar3 = nVar.f6642v;
        if (nVar2 != null) {
            nVar2.f6642v = nVar3;
            nVar.f6643w = null;
        }
        if (nVar3 != null) {
            nVar3.f6643w = nVar2;
            nVar.f6642v = null;
        }
        v4.d.j(nVar2);
        return nVar2;
    }

    public static n0.n e(n0.m mVar, n0.m mVar2, n0.n nVar) {
        if (!(mVar instanceof u0) || !(mVar2 instanceof u0)) {
            if (!(nVar instanceof e)) {
                throw new IllegalStateException("Unknown Modifier.Node type".toString());
            }
            e eVar = (e) nVar;
            eVar.getClass();
            v4.d.m(mVar2, "value");
            if (eVar.B) {
                eVar.r();
            }
            eVar.C = mVar2;
            eVar.f6640t = h.h(mVar2);
            if (eVar.B) {
                eVar.n(false);
            }
            if (nVar.B) {
                h.g(nVar, 0);
            } else {
                nVar.A = true;
            }
            return nVar;
        }
        u0 u0Var = (u0) mVar2;
        u uVar = y0.f4624a;
        v4.d.k(nVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        n0.n nVarF = u0Var.f(nVar);
        if (nVarF == nVar) {
            if (u0Var.e()) {
                if (nVarF.B) {
                    h.g(nVarF, 0);
                } else {
                    nVarF.A = true;
                }
            }
            return nVarF;
        }
        if (!(!nVarF.B)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        nVarF.z = true;
        if (nVar.B) {
            h.g(nVar, 2);
            nVar.j();
        }
        n0.n nVar2 = nVar.f6642v;
        if (nVar2 != null) {
            nVarF.f6642v = nVar2;
            nVar2.f6643w = nVarF;
            nVar.f6642v = null;
        }
        n0.n nVar3 = nVar.f6643w;
        if (nVar3 != null) {
            nVarF.f6643w = nVar3;
            nVar3.f6642v = nVarF;
            nVar.f6643w = null;
        }
        nVarF.f6645y = nVar.f6645y;
        return nVarF;
    }

    public final void a() {
        for (n0.n nVar = this.f4611e; nVar != null; nVar = nVar.f6643w) {
            boolean z = nVar.B;
            if (!z) {
                if (!(!z)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (nVar.f6645y == null) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                nVar.B = true;
                nVar.k();
                if (nVar.z) {
                    h.g(nVar, 1);
                }
                if (nVar.A) {
                    h.g(nVar, 0);
                }
                nVar.z = false;
                nVar.A = false;
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v4 ??, still in use, count: 1, list:
          (r9v4 ?? I:g1.w0) from 0x001c: IPUT (r9v4 ?? I:g1.w0), (r29v0 'this' ?? I:g1.x0 A[IMMUTABLE_TYPE, THIS]) (LINE:29) g1.x0.h g1.w0
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void d(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v4 ??, still in use, count: 1, list:
          (r9v4 ?? I:g1.w0) from 0x001c: IPUT (r9v4 ?? I:g1.w0), (r29v0 'this' ?? I:g1.x0 A[IMMUTABLE_TYPE, THIS]) (LINE:29) g1.x0.h g1.w0
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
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

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        n0.n nVar = this.f4611e;
        u uVar = this.f4610d;
        if (nVar == uVar) {
            sb.append("]");
        } else {
            while (nVar != null && nVar != uVar) {
                sb.append(String.valueOf(nVar));
                if (nVar.f6643w == uVar) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                nVar = nVar.f6643w;
            }
        }
        String string = sb.toString();
        v4.d.l(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
