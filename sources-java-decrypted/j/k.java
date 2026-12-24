package j;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a2 {
    public final /* synthetic */ int B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ View D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(View view, View view2, Object obj, int i9) {
        super(view2);
        this.B = i9;
        this.D = view;
        this.C = obj;
    }

    @Override // j.a2
    public final i.g0 b() {
        switch (this.B) {
            case 0:
                h hVar = ((l) this.D).f5393v.K;
                if (hVar == null) {
                    return null;
                }
                return hVar.a();
            default:
                return (s0) this.C;
        }
    }

    @Override // j.a2
    public final boolean c() {
        int i9 = this.B;
        View view = this.D;
        switch (i9) {
            case 0:
                ((l) view).f5393v.l();
                break;
            default:
                v0 v0Var = (v0) view;
                if (!v0Var.getInternalPopup().b()) {
                    v0Var.f5533x.d(n0.b(v0Var), n0.a(v0Var));
                }
                break;
        }
        return true;
    }

    @Override // j.a2
    public final boolean d() {
        switch (this.B) {
            case 0:
                m mVar = ((l) this.D).f5393v;
                if (mVar.M != null) {
                    return false;
                }
                mVar.i();
                return true;
            default:
                super.d();
                return true;
        }
    }
}
