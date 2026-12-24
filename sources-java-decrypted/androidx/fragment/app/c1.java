package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends Writer {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final StringBuilder f1319t = new StringBuilder(128);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f1318s = "FragmentManager";

    public final void a() {
        StringBuilder sb = this.f1319t;
        if (sb.length() > 0) {
            Log.d(this.f1318s, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            char c9 = cArr[i9 + i11];
            if (c9 == '\n') {
                a();
            } else {
                this.f1319t.append(c9);
            }
        }
    }
}
