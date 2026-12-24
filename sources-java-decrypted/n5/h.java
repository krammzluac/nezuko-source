package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f6702b;

    public /* synthetic */ h(i iVar, int i9) {
        this.f6701a = i9;
        this.f6702b = iVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6701a) {
            case 1:
                super.onAnimationEnd(animator);
                i iVar = this.f6702b;
                super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
                ArrayList arrayList = iVar.f6708x;
                if (arrayList != null && !iVar.f6709y) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((z3.c) it.next()).a(iVar);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f6701a) {
            case 0:
                super.onAnimationStart(animator);
                i iVar = this.f6702b;
                ArrayList arrayList = iVar.f6708x;
                if (arrayList != null && !iVar.f6709y) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((z3.c) it.next()).b(iVar);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
