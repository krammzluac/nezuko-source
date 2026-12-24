package l0;

import c0.s2;

/* JADX INFO: loaded from: classes.dex */
public final class x extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6232s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ y f6233t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(y yVar, int i9) {
        super(1);
        this.f6232s = i9;
        this.f6233t = yVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        y yVar = this.f6233t;
        int i9 = this.f6232s;
        switch (i9) {
            case 0:
                s2 s2Var = (s2) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(s2Var, "it");
                        yVar.f6243j++;
                        break;
                    default:
                        v4.d.m(s2Var, "it");
                        yVar.f6243j--;
                        break;
                }
                break;
            default:
                s2 s2Var2 = (s2) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(s2Var2, "it");
                        yVar.f6243j++;
                        break;
                    default:
                        v4.d.m(s2Var2, "it");
                        yVar.f6243j--;
                        break;
                }
                break;
        }
        return lVar;
    }
}
