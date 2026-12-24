package r2;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements OnReceiveContentListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f7905a;

    public v0(z zVar) {
        this.f7905a = zVar;
    }

    @Override // android.view.OnReceiveContentListener
    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        h hVar = new h(new d.g0(contentInfo));
        h hVarA = ((v2.v) this.f7905a).a(view, hVar);
        if (hVarA == null) {
            return null;
        }
        if (hVarA == hVar) {
            return contentInfo;
        }
        ContentInfo contentInfoI = hVarA.f7856a.i();
        Objects.requireNonNull(contentInfoI);
        return androidx.compose.ui.platform.n.g(contentInfoI);
    }
}
