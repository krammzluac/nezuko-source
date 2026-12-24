package n7;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m7.a {
    @Override // m7.a
    public final Random b() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        d.l(threadLocalRandomCurrent, "current()");
        return threadLocalRandomCurrent;
    }
}
