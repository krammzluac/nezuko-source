package c3;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import androidx.emoji2.text.l;
import v1.s;

/* JADX INFO: loaded from: classes.dex */
public final class h extends s {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final g f2706t;

    public h(TextView textView) {
        this.f2706t = new g(textView);
    }

    @Override // v1.s
    public final InputFilter[] n(InputFilter[] inputFilterArr) {
        return l.c() ^ true ? inputFilterArr : this.f2706t.n(inputFilterArr);
    }

    @Override // v1.s
    public final boolean s() {
        return this.f2706t.f2705v;
    }

    @Override // v1.s
    public final void t(boolean z) {
        if (!l.c()) {
            return;
        }
        this.f2706t.t(z);
    }

    @Override // v1.s
    public final void u(boolean z) {
        boolean z8 = !l.c();
        g gVar = this.f2706t;
        if (z8) {
            gVar.f2705v = z;
        } else {
            gVar.u(z);
        }
    }

    @Override // v1.s
    public final TransformationMethod v(TransformationMethod transformationMethod) {
        return l.c() ^ true ? transformationMethod : this.f2706t.v(transformationMethod);
    }
}
