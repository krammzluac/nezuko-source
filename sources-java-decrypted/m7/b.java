package m7;

import androidx.compose.ui.platform.q0;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final q0 f6545u = new q0(2);

    @Override // m7.a
    public final Random b() {
        Object obj = this.f6545u.get();
        v4.d.l(obj, "implStorage.get()");
        return (Random) obj;
    }
}
