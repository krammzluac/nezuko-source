package androidx.lifecycle;

import android.view.View;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final n0 f1569t = new n0(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final n0 f1570u = new n0(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final n0 f1571v = new n0(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1572s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(int i9) {
        super(1);
        this.f1572s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        switch (this.f1572s) {
            case 0:
                v4.d.m((h3.b) obj, "$this$initializer");
                return new q0();
            case 1:
                View view = (View) obj;
                v4.d.m(view, "currentView");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                v4.d.m(view2, "viewParent");
                Object tag = view2.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof v) {
                    return (v) tag;
                }
                return null;
        }
    }
}
