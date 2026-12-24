package r;

/* JADX INFO: loaded from: classes.dex */
public final class l2 implements e1.m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final j2 f7659s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f7660t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f7661u;

    public l2(j2 j2Var, boolean z, boolean z8) {
        v4.d.m(j2Var, "scrollerState");
        this.f7659s = j2Var;
        this.f7660t = z;
        this.f7661u = z8;
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        v4.d.m(yVar, "$this$measure");
        s.r0 r0Var = s.r0.f8222s;
        boolean z = this.f7661u;
        if ((z ? r0Var : s.r0.f8223t) == r0Var) {
            if (w1.a.e(j5) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else if (w1.a.f(j5) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
        }
        e1.i0 i0VarA = uVar.a(w1.a.a(j5, 0, z ? w1.a.f(j5) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : w1.a.e(j5), 5));
        int i9 = i0VarA.f4108s;
        int iF = w1.a.f(j5);
        if (i9 > iF) {
            i9 = iF;
        }
        int i10 = i0VarA.f4109t;
        int iE = w1.a.e(j5);
        if (i10 > iE) {
            i10 = iE;
        }
        int i11 = i0VarA.f4109t - i10;
        int i12 = i0VarA.f4108s - i9;
        if (!z) {
            i11 = i12;
        }
        j2 j2Var = this.f7659s;
        j2Var.f7630d.a(Integer.valueOf(i11));
        if (j2Var.f() > i11) {
            j2Var.f7627a.a(Integer.valueOf(i11));
        }
        j2Var.f7628b.a(Integer.valueOf(z ? i10 : i9));
        return yVar.f(i9, i10, z6.r.f11104s, new k2(i11, 0, this, i0VarA));
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return v4.d.c(this.f7659s, l2Var.f7659s) && this.f7660t == l2Var.f7660t && this.f7661u == l2Var.f7661u;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = this.f7659s.hashCode() * 31;
        boolean z = this.f7660t;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        int i9 = (iHashCode + r8) * 31;
        boolean z8 = this.f7661u;
        return i9 + (z8 ? 1 : z8);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    public final String toString() {
        return "ScrollingLayoutModifier(scrollerState=" + this.f7659s + ", isReversed=" + this.f7660t + ", isVertical=" + this.f7661u + ')';
    }
}
