package u5;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i9 = message.what;
        if (i9 == 0) {
            a2.a.v(message.obj);
            throw null;
        }
        if (i9 != 1) {
            return false;
        }
        a2.a.v(message.obj);
        throw null;
    }
}
