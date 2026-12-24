package m8;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public interface f extends s, WritableByteChannel {
    f B(int i9);

    f d(byte[] bArr);

    @Override // m8.s, java.io.Flushable
    void flush();

    f h(long j5);

    f n(int i9);

    f o(h hVar);

    f s(int i9);

    f x(String str);
}
