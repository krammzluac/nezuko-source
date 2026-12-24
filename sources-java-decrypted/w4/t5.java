package w4;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class t5 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q5 f10202e;

    public /* synthetic */ t5(q5 q5Var, String str, String str2, String str3, int i9) {
        this.f10198a = i9;
        this.f10199b = str;
        this.f10200c = str2;
        this.f10201d = str3;
        this.f10202e = q5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i9 = this.f10198a;
        String str = this.f10199b;
        String str2 = this.f10201d;
        String str3 = this.f10200c;
        q5 q5Var = this.f10202e;
        switch (i9) {
            case 0:
                q5Var.f10110a.W();
                l lVar = q5Var.f10110a.f10383c;
                y7.w(lVar);
                return lVar.Y(str, str3, str2);
            case 1:
                q5Var.f10110a.W();
                l lVar2 = q5Var.f10110a.f10383c;
                y7.w(lVar2);
                return lVar2.E(str, str3, str2);
            case 2:
                q5Var.f10110a.W();
                l lVar3 = q5Var.f10110a.f10383c;
                y7.w(lVar3);
                return lVar3.Y(str, str3, str2);
            default:
                q5Var.f10110a.W();
                l lVar4 = q5Var.f10110a.f10383c;
                y7.w(lVar4);
                return lVar4.E(str, str3, str2);
        }
    }
}
