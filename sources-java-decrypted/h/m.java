package h;

import android.view.View;
import j.z3;
import r2.j1;
import r2.k1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4776d;

    public m(n nVar) {
        this.f4773a = 0;
        this.f4776d = nVar;
        this.f4774b = false;
        this.f4775c = 0;
    }

    @Override // r2.j1
    public final void a() {
        int i9 = this.f4773a;
        Object obj = this.f4776d;
        switch (i9) {
            case 0:
                int i10 = this.f4775c + 1;
                this.f4775c = i10;
                n nVar = (n) obj;
                if (i10 == nVar.f4777a.size()) {
                    j1 j1Var = nVar.f4780d;
                    if (j1Var != null) {
                        j1Var.a();
                    }
                    this.f4775c = 0;
                    this.f4774b = false;
                    nVar.f4781e = false;
                }
                break;
            default:
                if (!this.f4774b) {
                    ((z3) obj).f5594a.setVisibility(this.f4775c);
                }
                break;
        }
    }

    @Override // r2.k1, r2.j1
    public final void b(View view) {
        switch (this.f4773a) {
            case 1:
                this.f4774b = true;
                break;
        }
    }

    @Override // r2.k1, r2.j1
    public final void c() {
        int i9 = this.f4773a;
        Object obj = this.f4776d;
        switch (i9) {
            case 0:
                if (!this.f4774b) {
                    this.f4774b = true;
                    j1 j1Var = ((n) obj).f4780d;
                    if (j1Var != null) {
                        j1Var.c();
                    }
                    break;
                }
                break;
            default:
                ((z3) obj).f5594a.setVisibility(0);
                break;
        }
    }

    public m(z3 z3Var, int i9) {
        this.f4773a = 1;
        this.f4776d = z3Var;
        this.f4775c = i9;
        this.f4774b = false;
    }
}
