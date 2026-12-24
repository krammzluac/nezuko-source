package t7;

import android.os.Looper;
import java.util.List;
import s7.i1;
import x7.p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements p {
    @Override // x7.p
    public int a() {
        return 1073741823;
    }

    @Override // x7.p
    public String b() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // x7.p
    public i1 c(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new c(e.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }
}
