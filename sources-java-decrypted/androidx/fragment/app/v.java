package androidx.fragment.app;

import android.animation.Animator;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Animation f1486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Animator f1487b;

    public v(Animator animator) {
        this.f1486a = null;
        this.f1487b = animator;
    }

    public v(Animation animation) {
        this.f1486a = animation;
        this.f1487b = null;
    }
}
