package m5;

import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6521c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f6523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p5.d f6524f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f6519a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h5.a f6520b = new h5.a(1, this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6522d = true;

    public i(h hVar) {
        this.f6523e = new WeakReference(null);
        this.f6523e = new WeakReference(hVar);
    }
}
