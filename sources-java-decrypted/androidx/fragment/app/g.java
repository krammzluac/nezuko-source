package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d.z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f1356e;

    /* JADX WARN: Code duplicated, block: B:18:0x0027  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db A[Catch: RuntimeException -> 0x00e1, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x00e1, blocks: (B:79:0x00d5, B:81:0x00db), top: B:92:0x00d5 }] */
    public final v h(Context context) {
        int i9;
        v vVar;
        Animator animatorLoadAnimator;
        int iP0;
        int i10;
        if (this.f1355d) {
            return this.f1356e;
        }
        e1 e1Var = (e1) this.f3787a;
        r rVar = e1Var.f1337c;
        boolean z = e1Var.f1335a == 2;
        p pVar = rVar.f1448a0;
        int i11 = pVar == null ? 0 : pVar.f1432f;
        if (this.f1354c) {
            if (z) {
                if (pVar == null) {
                    i9 = 0;
                } else {
                    i9 = pVar.f1430d;
                }
            } else if (pVar == null) {
                i9 = 0;
            } else {
                i9 = pVar.f1431e;
            }
        } else if (z) {
            if (pVar == null) {
                i9 = 0;
            } else {
                i9 = pVar.f1428b;
            }
        } else if (pVar == null) {
            i9 = 0;
        } else {
            i9 = pVar.f1429c;
        }
        rVar.F(0, 0, 0, 0);
        ViewGroup viewGroup = rVar.W;
        v vVar2 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            rVar.W.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = rVar.W;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            if (i9 == 0 && i11 != 0) {
                if (i11 == 4097) {
                    iP0 = z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                } else if (i11 != 8194) {
                    if (i11 == 8197) {
                        i10 = z ? android.R.attr.activityCloseEnterAnimation : android.R.attr.activityCloseExitAnimation;
                    } else if (i11 == 4099) {
                        iP0 = z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                    } else if (i11 != 4100) {
                        i9 = -1;
                    } else {
                        i10 = z ? android.R.attr.activityOpenEnterAnimation : android.R.attr.activityOpenExitAnimation;
                    }
                    iP0 = s4.h.p0(context, i10);
                } else {
                    iP0 = z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                }
                i9 = iP0;
            }
            if (i9 != 0) {
                boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i9));
                if (zEquals) {
                    try {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i9);
                        if (animationLoadAnimation != null) {
                            vVar = new v(animationLoadAnimation);
                            vVar2 = vVar;
                        }
                    } catch (Resources.NotFoundException e9) {
                        throw e9;
                    } catch (RuntimeException unused) {
                        try {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i9);
                            if (animatorLoadAnimator != null) {
                                vVar = new v(animatorLoadAnimator);
                                vVar2 = vVar;
                            }
                        } catch (RuntimeException e10) {
                            if (zEquals) {
                                throw e10;
                            }
                            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i9);
                            if (animationLoadAnimation2 != null) {
                                vVar2 = new v(animationLoadAnimation2);
                            }
                        }
                    }
                } else {
                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i9);
                    if (animatorLoadAnimator != null) {
                        vVar = new v(animatorLoadAnimator);
                        vVar2 = vVar;
                    }
                }
            }
        }
        this.f1356e = vVar2;
        this.f1355d = true;
        return vVar2;
    }
}
