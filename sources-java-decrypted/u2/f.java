package u2;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InputContentInfo f8966s;

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f8966s = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // u2.g
    public final void a() {
        this.f8966s.requestPermission();
    }

    @Override // u2.g
    public final Uri b() {
        return this.f8966s.getLinkUri();
    }

    @Override // u2.g
    public final ClipDescription c() {
        return this.f8966s.getDescription();
    }

    @Override // u2.g
    public final Object d() {
        return this.f8966s;
    }

    @Override // u2.g
    public final Uri e() {
        return this.f8966s.getContentUri();
    }

    public f(Object obj) {
        this.f8966s = (InputContentInfo) obj;
    }
}
