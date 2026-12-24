package k3;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.nezukosamp.game.R;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5947s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f5941t = new b(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f5942u = new b(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f5943v = new b(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f5944w = new b(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final b f5945x = new b(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f5946y = new b(5);
    public static final b z = new b(6);
    public static final b A = new b(7);
    public static final b B = new b(8);
    public static final b C = new b(9);
    public static final b D = new b(10);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i9) {
        super(1);
        this.f5947s = i9;
    }

    public final Context a(Context context) {
        switch (this.f5947s) {
            case 0:
                v4.d.m(context, "it");
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            default:
                v4.d.m(context, "it");
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
        }
    }

    public final w b(w wVar) {
        switch (this.f5947s) {
            case 4:
                v4.d.m(wVar, "destination");
                y yVar = wVar.f6062t;
                if (yVar == null || yVar.D != wVar.z) {
                    return null;
                }
                return yVar;
            case 5:
                v4.d.m(wVar, "destination");
                y yVar2 = wVar.f6062t;
                if (yVar2 == null || yVar2.D != wVar.z) {
                    return null;
                }
                return yVar2;
            case 6:
                v4.d.m(wVar, "it");
                return wVar.f6062t;
            default:
                v4.d.m(wVar, "it");
                if (!(wVar instanceof y)) {
                    return null;
                }
                y yVar3 = (y) wVar;
                return yVar3.o(yVar3.D, true);
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f5947s) {
            case 0:
                return a((Context) obj);
            case 1:
                return a((Context) obj);
            case 2:
                d dVar = (d) obj;
                v4.d.m(dVar, "$this$anim");
                dVar.f5962a = 0;
                dVar.f5963b = 0;
                return lVar;
            case 3:
                p0 p0Var = (p0) obj;
                v4.d.m(p0Var, "$this$popUpTo");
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
                v4.d.m(view, "it");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 9:
                View view2 = (View) obj;
                v4.d.m(view2, "it");
                Object tag = view2.getTag(R.id.nav_controller_view_tag);
                if (tag instanceof WeakReference) {
                    tag = ((WeakReference) tag).get();
                } else if (!(tag instanceof a0)) {
                    return null;
                }
                return (a0) tag;
            default:
                d0 d0Var = (d0) obj;
                v4.d.m(d0Var, "$this$navOptions");
                d0Var.f5965b = true;
                return lVar;
        }
    }
}
