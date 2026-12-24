package i;

import androidx.appcompat.view.menu.ActionMenuItemView;
import j.a2;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a2 {
    public final /* synthetic */ ActionMenuItemView B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.B = actionMenuItemView;
    }

    @Override // j.a2
    public final g0 b() {
        j.h hVar;
        c cVar = this.B.D;
        if (cVar == null || (hVar = ((j.i) cVar).f5370a.L) == null) {
            return null;
        }
        return hVar.a();
    }

    @Override // j.a2
    public final boolean c() {
        g0 g0VarB;
        ActionMenuItemView actionMenuItemView = this.B;
        n nVar = actionMenuItemView.B;
        return nVar != null && nVar.a(actionMenuItemView.f610y) && (g0VarB = b()) != null && g0VarB.b();
    }
}
