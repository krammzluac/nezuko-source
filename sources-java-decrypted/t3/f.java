package t3;

import android.view.View;
import com.nezukosamp.game.R;
import j7.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final f f8796t = new f(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final f f8797u = new f(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8798s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i9) {
        super(1);
        this.f8798s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        switch (this.f8798s) {
            case 0:
                View view = (View) obj;
                v4.d.m(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                v4.d.m(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof e) {
                    return (e) tag;
                }
                return null;
        }
    }
}
