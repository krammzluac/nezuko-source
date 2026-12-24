package r;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7562s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7563t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f7564u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i9, int i10, e1.i0 i0Var) {
        super(1);
        this.f7562s = i10;
        this.f7563t = i0Var;
        this.f7564u = i9;
    }

    public final void a(e1.h0 h0Var) {
        int i9 = this.f7562s;
        int i10 = this.f7564u;
        Object obj = this.f7563t;
        switch (i9) {
            case 0:
                v4.d.m(h0Var, "$this$layout");
                e1.i0 i0Var = (e1.i0) obj;
                int i11 = (-i10) / 2;
                e1.h0.e(h0Var, i0Var, i11 - ((i0Var.f4108s - i0Var.J()) / 2), i11 - ((i0Var.f4109t - i0Var.I()) / 2), null, 12);
                break;
            default:
                v4.d.m(h0Var, "$this$layout");
                int i12 = i10 / 2;
                e1.h0.a(h0Var, (e1.i0) obj, i12, i12);
                break;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f7562s) {
            case 0:
                a((e1.h0) obj);
                return lVar;
            case 1:
                a((e1.h0) obj);
                return lVar;
            default:
                List list = (List) obj;
                v4.d.m(list, "it");
                return Boolean.valueOf(list.addAll(this.f7564u, (Collection) this.f7563t));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i9, Collection collection) {
        super(1);
        this.f7562s = 2;
        this.f7564u = i9;
        this.f7563t = collection;
    }
}
