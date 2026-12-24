package m7;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends d {
    @Override // m7.d
    public final int a() {
        return b().nextInt();
    }

    public abstract Random b();
}
