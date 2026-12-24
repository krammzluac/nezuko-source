package m8;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public interface s extends Closeable, Flushable {
    v c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    void u(e eVar, long j5);
}
