package p;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6892s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ List f6893t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i9, ArrayList arrayList) {
        super(1);
        this.f6892s = i9;
        this.f6893t = arrayList;
    }

    public final void a(e1.h0 h0Var) {
        int i9 = this.f6892s;
        List list = this.f6893t;
        switch (i9) {
            case 0:
                v4.d.m(h0Var, "$this$layout");
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    e1.h0.a(h0Var, (e1.i0) list.get(i10), 0, 0);
                }
                break;
            default:
                v4.d.m(h0Var, "$this$layout");
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    e1.h0.d(h0Var, (e1.i0) list.get(i11), 0, 0);
                }
                break;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f6892s) {
            case 0:
                a((e1.h0) obj);
                break;
            case 1:
                v4.d.m(obj, "state");
                List list = this.f6893t;
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((i7.c) list.get(i9)).invoke(obj);
                }
                break;
            default:
                a((e1.h0) obj);
                break;
        }
        return lVar;
    }
}
