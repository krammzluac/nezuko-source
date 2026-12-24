package e;

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;
import i8.l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends l {
    public final boolean A;
    public final ObjectAnimator z;

    public c(AnimationDrawable animationDrawable, boolean z, boolean z8) {
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        int i9 = z ? numberOfFrames - 1 : 0;
        int i10 = z ? 0 : numberOfFrames - 1;
        d dVar = new d();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        dVar.f4052b = numberOfFrames2;
        int[] iArr = dVar.f4051a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            dVar.f4051a = new int[numberOfFrames2];
        }
        int[] iArr2 = dVar.f4051a;
        int i11 = 0;
        for (int i12 = 0; i12 < numberOfFrames2; i12++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i12) - 1 : i12);
            iArr2[i12] = duration;
            i11 += duration;
        }
        dVar.f4053c = i11;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i9, i10);
        f.a.a(objectAnimatorOfInt, true);
        objectAnimatorOfInt.setDuration(dVar.f4053c);
        objectAnimatorOfInt.setInterpolator(dVar);
        this.A = z8;
        this.z = objectAnimatorOfInt;
    }

    @Override // i8.l
    public final void C() {
        this.z.reverse();
    }

    @Override // i8.l
    public final void F() {
        this.z.start();
    }

    @Override // i8.l
    public final void G() {
        this.z.cancel();
    }

    @Override // i8.l
    public final boolean b() {
        return this.A;
    }
}
