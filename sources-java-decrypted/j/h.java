package j;

import android.content.Context;
import android.view.View;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i.a0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f5359m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f5360n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Context context, i.o oVar, l lVar) {
        super(R.attr.actionOverflowMenuStyle, 0, context, lVar, oVar, true);
        this.f5360n = mVar;
        this.f5028g = 8388613;
        d.g0 g0Var = mVar.O;
        this.f5030i = g0Var;
        i.x xVar = this.f5031j;
        if (xVar != null) {
            xVar.f(g0Var);
        }
    }

    @Override // i.a0
    public final void c() {
        int i9 = this.f5359m;
        m mVar = this.f5360n;
        switch (i9) {
            case 0:
                mVar.L = null;
                super.c();
                break;
            default:
                i.o oVar = mVar.f5407u;
                if (oVar != null) {
                    oVar.c(true);
                }
                mVar.K = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Context context, i.i0 i0Var, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, i0Var, false);
        this.f5360n = mVar;
        if (!i0Var.A.f()) {
            View view2 = mVar.A;
            this.f5027f = view2 == null ? (View) mVar.z : view2;
        }
        d.g0 g0Var = mVar.O;
        this.f5030i = g0Var;
        i.x xVar = this.f5031j;
        if (xVar != null) {
            xVar.f(g0Var);
        }
    }
}
