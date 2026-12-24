package r2;

import android.os.Build;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t1 f7904a;

    public u1(int i9, DecelerateInterpolator decelerateInterpolator, long j5) {
        this.f7904a = Build.VERSION.SDK_INT >= 30 ? new s1(com.nvidia.devtech.a.j(i9, decelerateInterpolator, j5)) : new q1(i9, decelerateInterpolator, j5);
    }
}
