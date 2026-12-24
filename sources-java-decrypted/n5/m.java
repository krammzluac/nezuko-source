package n5;

import android.animation.ObjectAnimator;
import j.n3;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m extends i.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n3 f6716j = new n3(Float.class, "animationFraction", 13);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f6717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f3.b f6718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f6719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6722i;

    public m(p pVar) {
        super(3);
        this.f6720g = 1;
        this.f6719f = pVar;
        this.f6718e = new f3.b();
    }

    @Override // i.d
    public final void c() {
        ObjectAnimator objectAnimator = this.f6717d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // i.d
    public final void o() {
        v();
    }

    @Override // i.d
    public final void p(c cVar) {
    }

    @Override // i.d
    public final void q() {
    }

    @Override // i.d
    public final void s() {
        if (this.f6717d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f6716j, 0.0f, 1.0f);
            this.f6717d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f6717d.setInterpolator(null);
            this.f6717d.setRepeatCount(-1);
            this.f6717d.addListener(new j.d(6, this));
        }
        v();
        this.f6717d.start();
    }

    @Override // i.d
    public final void u() {
    }

    public final void v() {
        this.f6721h = true;
        this.f6720g = 1;
        Arrays.fill((int[]) this.f5036c, i8.d.m(this.f6719f.f6697c[0], ((k) this.f5034a).B));
    }
}
