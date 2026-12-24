package androidx.compose.ui.platform;

import android.view.View;
import com.nezukosamp.game.R;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d3 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f954s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ WrappedComposition f955t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i7.e f956u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d3(WrappedComposition wrappedComposition, i7.e eVar, int i9) {
        super(2);
        this.f954s = i9;
        this.f955t = wrappedComposition;
        this.f956u = eVar;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f954s) {
            case 0:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
        }
        return lVar;
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10 = this.f954s;
        i7.e eVar = this.f956u;
        WrappedComposition wrappedComposition = this.f955t;
        switch (i10) {
            case 0:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                    }
                }
                o0.a(wrappedComposition.f897s, eVar, mVar, 8);
                break;
            default:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var2 = (c0.d0) mVar;
                    if (d0Var2.x()) {
                        d0Var2.P();
                    }
                }
                Object tag = wrappedComposition.f897s.getTag(R.id.inspection_slot_table_set);
                int i11 = 0;
                Set set = (tag instanceof Set) && (!(tag instanceof k7.a) || (tag instanceof k7.e)) ? (Set) tag : null;
                AndroidComposeView androidComposeView = wrappedComposition.f897s;
                if (set == null) {
                    Object parent = androidComposeView.getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                    set = (!(tag2 instanceof Set) || ((tag2 instanceof k7.a) && !(tag2 instanceof k7.e))) ? null : (Set) tag2;
                }
                if (set != null) {
                    c0.d0 d0Var3 = (c0.d0) mVar;
                    set.add(d0Var3.f2431c);
                    d0Var3.f2444p = true;
                }
                c0.e0.c(androidComposeView, new c3(wrappedComposition, null), mVar);
                c0.e0.a(new c0.t1[]{m0.b.f6368a.b(set)}, q4.a.C(mVar, -1193460702, new d3(wrappedComposition, eVar, i11)), mVar, 56);
                break;
        }
    }
}
