package e;

import android.graphics.drawable.Animatable;
import i8.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends l {
    public final Animatable A;
    public final /* synthetic */ int z;

    public /* synthetic */ a(Animatable animatable, int i9) {
        this.z = i9;
        this.A = animatable;
    }

    @Override // i8.l
    public final void F() {
        int i9 = this.z;
        Animatable animatable = this.A;
        switch (i9) {
            case 0:
                animatable.start();
                break;
            default:
                ((z3.f) animatable).start();
                break;
        }
    }

    @Override // i8.l
    public final void G() {
        int i9 = this.z;
        Animatable animatable = this.A;
        switch (i9) {
            case 0:
                animatable.stop();
                break;
            default:
                ((z3.f) animatable).stop();
                break;
        }
    }
}
