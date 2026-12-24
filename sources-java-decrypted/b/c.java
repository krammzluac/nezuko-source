package b;

import android.content.Intent;
import androidx.activity.m;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    @Override // b.a
    public final Intent a(m mVar, Object obj) {
        Intent intent = (Intent) obj;
        d.m(mVar, "context");
        d.m(intent, "input");
        return intent;
    }

    @Override // b.a
    public final Object c(Intent intent, int i9) {
        return new androidx.activity.result.b(intent, i9);
    }
}
