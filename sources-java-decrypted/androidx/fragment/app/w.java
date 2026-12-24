package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class w extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ViewGroup f1490s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final View f1491t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1492u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1493v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1494w;

    public w(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f1494w = true;
        this.f1490s = viewGroup;
        this.f1491t = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j5, Transformation transformation) {
        this.f1494w = true;
        if (this.f1492u) {
            return !this.f1493v;
        }
        if (!super.getTransformation(j5, transformation)) {
            this.f1492u = true;
            r2.b0.a(this.f1490s, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f1492u;
        ViewGroup viewGroup = this.f1490s;
        if (z || !this.f1494w) {
            viewGroup.endViewTransition(this.f1491t);
            this.f1493v = true;
        } else {
            this.f1494w = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j5, Transformation transformation, float f9) {
        this.f1494w = true;
        if (this.f1492u) {
            return !this.f1493v;
        }
        if (!super.getTransformation(j5, transformation, f9)) {
            this.f1492u = true;
            r2.b0.a(this.f1490s, this);
        }
        return true;
    }
}
