package e1;

import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1.i0 f4146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c0.g0 f4147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r0 f4148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f4150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f4151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f4152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f4153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f4154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4156k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f4157l;

    public s(g1.i0 i0Var) {
        i iVar = i.f4107b;
        v4.d.m(i0Var, "root");
        this.f4146a = i0Var;
        this.f4148c = iVar;
        this.f4150e = new LinkedHashMap();
        this.f4151f = new LinkedHashMap();
        this.f4152g = new p(this);
        this.f4153h = new LinkedHashMap();
        this.f4154i = new q0();
        this.f4157l = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing,, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public final void a(int i9) {
        boolean z = false;
        this.f4155j = 0;
        int size = (this.f4146a.j().size() - this.f4156k) - 1;
        if (i9 <= size) {
            this.f4154i.clear();
            if (i9 <= size) {
                int i10 = i9;
                while (true) {
                    q0 q0Var = this.f4154i;
                    Object obj = this.f4150e.get((g1.i0) this.f4146a.j().get(i10));
                    v4.d.j(obj);
                    q0Var.f4143s.add(((o) obj).f4125a);
                    if (i10 == size) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            r0 r0Var = this.f4148c;
            q0 q0Var2 = this.f4154i;
            ((i) r0Var).getClass();
            v4.d.m(q0Var2, "slotIds");
            q0Var2.clear();
            l0.i iVarG = l0.o.g((l0.i) l0.o.f6210a.s(), null, false);
            try {
                l0.i iVarI = iVarG.i();
                boolean z8 = false;
                while (size >= i9) {
                    try {
                        g1.i0 i0Var = (g1.i0) this.f4146a.j().get(size);
                        Object obj2 = this.f4150e.get(i0Var);
                        v4.d.j(obj2);
                        o oVar = (o) obj2;
                        Object obj3 = oVar.f4125a;
                        if (this.f4154i.f4143s.contains(obj3)) {
                            i0Var.getClass();
                            i0Var.Z = 3;
                            this.f4155j++;
                            if (((Boolean) oVar.f4129e.getValue()).booleanValue()) {
                                oVar.f4129e.a(Boolean.FALSE);
                                z8 = true;
                            }
                        } else {
                            g1.i0 i0Var2 = this.f4146a;
                            i0Var2.B = true;
                            this.f4150e.remove(i0Var);
                            c0.f0 f0Var = oVar.f4127c;
                            if (f0Var != null) {
                                f0Var.a();
                            }
                            this.f4146a.E(size, 1);
                            i0Var2.B = false;
                        }
                        this.f4151f.remove(obj3);
                        size--;
                    } catch (Throwable th) {
                        l0.i.o(iVarI);
                        throw th;
                    }
                }
                l0.i.o(iVarI);
                iVarG.c();
                if (z8) {
                    synchronized (l0.o.f6211b) {
                        Set set = ((l0.b) l0.o.f6217h.get()).f6157g;
                        if (set != null && (!set.isEmpty())) {
                            z = true;
                        }
                    }
                    if (z) {
                        l0.o.a();
                    }
                }
            } catch (Throwable th2) {
                iVarG.c();
                throw th2;
            }
        }
        b();
    }

    public final void b() {
        LinkedHashMap linkedHashMap = this.f4150e;
        int size = linkedHashMap.size();
        g1.i0 i0Var = this.f4146a;
        if (size != i0Var.j().size()) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + linkedHashMap.size() + ") and the children count on the SubcomposeLayout (" + i0Var.j().size() + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i0Var.j().size() - this.f4155j) - this.f4156k < 0) {
            throw new IllegalArgumentException(("Incorrect state. Total children " + i0Var.j().size() + ". Reusable children " + this.f4155j + ". Precomposed children " + this.f4156k).toString());
        }
        LinkedHashMap linkedHashMap2 = this.f4153h;
        if (linkedHashMap2.size() == this.f4156k) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f4156k + ". Map size " + linkedHashMap2.size()).toString());
    }
}
