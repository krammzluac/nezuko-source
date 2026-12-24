package androidx.compose.ui.platform;

import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class m implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f1039a;

    public m(Context context) {
        Object systemService = context.getSystemService("clipboard");
        v4.d.k(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f1039a = (ClipboardManager) systemService;
    }
}
