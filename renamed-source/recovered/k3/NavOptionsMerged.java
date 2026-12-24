// [reconstructed] Original obfuscated name: k3.b
// [reconstructed] Recovered name: recovered.k3.NavOptionsMerged (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: string `$this$anim`, `$this$popUpTo`, `$this$navOptions`, `destination`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.k3;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.nezukosamp.game.R;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class NavOptionsMerged extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5947s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f5941t = new NavOptionsMerged(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f5942u = new NavOptionsMerged(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f5943v = new NavOptionsMerged(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f5944w = new NavOptionsMerged(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final b f5945x = new NavOptionsMerged(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f5946y = new NavOptionsMerged(5);
    public static final b z = new NavOptionsMerged(6);
    public static final b A = new NavOptionsMerged(7);
    public static final b B = new NavOptionsMerged(8);
    public static final b C = new NavOptionsMerged(9);
    public static final b D = new NavOptionsMerged(10);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavOptionsMerged(int i9) {
        super(1);
        this.f5947s = i9;
    }

    public final Context a(Context context) {
        switch (this.f5947s) {
            case 0:
                recovered.v4.DiDalamnyaXLong.m(context, "it");
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            default:
                recovered.v4.DiDalamnyaXLong.m(context, "it");
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
        }
    }

    public final w NavOptionsMerged(w wVar) {
        switch (this.f5947s) {
            case 4:
                recovered.v4.DiDalamnyaXLong.m(wVar, "destination");
                y yVar = wVar.f6062t;
                if (yVar == null || yVar.D != wVar.z) {
                    return null;
                }
                return yVar;
            case 5:
                recovered.v4.DiDalamnyaXLong.m(wVar, "destination");
                y yVar2 = wVar.f6062t;
                if (yVar2 == null || yVar2.D != wVar.z) {
                    return null;
                }
                return yVar2;
            case 6:
                recovered.v4.DiDalamnyaXLong.m(wVar, "it");
                return wVar.f6062t;
            default:
                recovered.v4.DiDalamnyaXLong.m(wVar, "it");
                if (!(wVar instanceof y)) {
                    return null;
                }
                y yVar3 = (y) wVar;
                return yVar3.o(yVar3.D, true);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        kotlin.Unit lVar = kotlin.Unit.f10897a;
        switch (this.f5947s) {
            case 0:
                return a((Context) obj);
            case 1:
                return a((Context) obj);
            case 2:
                d dVar = (d) obj;
                recovered.v4.DiDalamnyaXLong.m(dVar, "$this$anim");
                dVar.f5962a = 0;
                dVar.f5963b = 0;
                return lVar;
            case 3:
                p0 p0Var = (p0) obj;
                recovered.v4.DiDalamnyaXLong.m(p0Var, "$this$popUpTo");
                p0Var.f6028a = true;
                return lVar;
            case 4:
                return b((w) obj);
            case 5:
                return b((w) obj);
            case 6:
                return b((w) obj);
            case 7:
                return b((w) obj);
            case NezukoMenu.$stable /* 8 */:
                View view = (View) obj;
                recovered.v4.DiDalamnyaXLong.m(view, "it");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 9:
                View view2 = (View) obj;
                recovered.v4.DiDalamnyaXLong.m(view2, "it");
                Object tag = view2.getTag(R.id.nav_controller_view_tag);
                if (tag instanceof WeakReference) {
                    tag = ((WeakReference) tag).get();
                } else if (!(tag instanceof a0)) {
                    return null;
                }
                return (a0) tag;
            default:
                d0 d0Var = (d0) obj;
                recovered.v4.DiDalamnyaXLong.m(d0Var, "$this$navOptions");
                d0Var.f5965b = true;
                return lVar;
        }
    }
}
