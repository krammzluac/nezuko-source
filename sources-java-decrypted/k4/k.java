package k4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f6095c;

    public k(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f6095c = bArr;
    }

    @Override // k4.j
    public final byte[] v() {
        return this.f6095c;
    }
}
