package r3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7968d;

    public j(int i9, int i10, long j5, long j9) {
        this.f7965a = i9;
        this.f7966b = i10;
        this.f7967c = j5;
        this.f7968d = j9;
    }

    public static j a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            j jVar = new j(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return jVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f7965a);
            dataOutputStream.writeInt(this.f7966b);
            dataOutputStream.writeLong(this.f7967c);
            dataOutputStream.writeLong(this.f7968d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f7966b == jVar.f7966b && this.f7967c == jVar.f7967c && this.f7965a == jVar.f7965a && this.f7968d == jVar.f7968d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f7966b), Long.valueOf(this.f7967c), Integer.valueOf(this.f7965a), Long.valueOf(this.f7968d));
    }
}
