package j;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5315b;

    public /* synthetic */ d(int i9, Object obj) {
        this.f5314a = i9;
        this.f5315b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f5314a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f5315b;
                actionBarOverlayLayout.O = null;
                actionBarOverlayLayout.C = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i9 = this.f5314a;
        Object obj = this.f5315b;
        switch (i9) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.O = null;
                actionBarOverlayLayout.C = false;
                return;
            case 1:
                ((y3.r) obj).n();
                animator.removeListener(this);
                return;
            case 2:
                z3.f fVar = (z3.f) obj;
                ArrayList arrayList = new ArrayList(fVar.f11013w);
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((z3.c) arrayList.get(i10)).a(fVar);
                }
                return;
            case 3:
                ((HideBottomViewOnScrollBehavior) obj).f3268h = null;
                return;
            case 4:
            case 6:
            default:
                super.onAnimationEnd(animator);
                return;
            case 5:
                a2.a.v(obj);
                throw null;
            case 7:
                v5.l lVar = (v5.l) obj;
                lVar.q();
                lVar.f9195r.start();
                return;
            case NezukoMenu.$stable /* 8 */:
                ((ExpandableTransformationBehavior) obj).getClass();
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f5314a) {
            case 6:
                super.onAnimationRepeat(animator);
                n5.m mVar = (n5.m) this.f5315b;
                mVar.f6720g = (mVar.f6720g + 1) % mVar.f6719f.f6697c.length;
                mVar.f6721h = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i9 = this.f5314a;
        Object obj = this.f5315b;
        switch (i9) {
            case 2:
                z3.f fVar = (z3.f) obj;
                ArrayList arrayList = new ArrayList(fVar.f11013w);
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((z3.c) arrayList.get(i10)).b(fVar);
                }
                return;
            case 5:
                a2.a.v(obj);
                throw null;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
