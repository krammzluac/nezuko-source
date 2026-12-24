package h2;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f4809a;

    static {
        new HashSet();
    }

    public p(Context context) {
        this.f4809a = (NotificationManager) context.getSystemService("notification");
    }
}
