package s2;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f8446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8447c;

    public a(int i9, k kVar, int i10) {
        this.f8445a = i9;
        this.f8446b = kVar;
        this.f8447c = i10;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f8445a);
        this.f8446b.f8467a.performAction(this.f8447c, bundle);
    }
}
