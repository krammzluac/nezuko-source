package r2;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ContentInfo.Builder f7832s;

    public d(ClipData clipData, int i9) {
        this.f7832s = androidx.compose.ui.platform.n.e(clipData, i9);
    }

    @Override // r2.e
    public final h a() {
        return new h(new d.g0(this.f7832s.build()));
    }

    @Override // r2.e
    public final void b(Bundle bundle) {
        this.f7832s.setExtras(bundle);
    }

    @Override // r2.e
    public final void d(Uri uri) {
        this.f7832s.setLinkUri(uri);
    }

    @Override // r2.e
    public final void e(int i9) {
        this.f7832s.setFlags(i9);
    }
}
