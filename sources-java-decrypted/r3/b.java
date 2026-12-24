package r3;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f7936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f7937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f7938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f7939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7941f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f7942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f7943h;

    public b(AssetManager assetManager, k.a aVar, d dVar, String str, File file) {
        this.f7936a = aVar;
        this.f7937b = dVar;
        this.f7940e = str;
        this.f7939d = file;
        int i9 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i9 >= 24 && i9 <= 33) {
            switch (i9) {
                case 24:
                case 25:
                    bArr = e.f7960h;
                    break;
                case 26:
                    bArr = e.f7959g;
                    break;
                case 27:
                    bArr = e.f7958f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = e.f7957e;
                    break;
                case 31:
                case 32:
                case 33:
                    bArr = e.f7956d;
                    break;
            }
        }
        this.f7938c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e9) {
            String message = e9.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f7937b.h();
            }
            return null;
        }
    }

    public final void b(int i9, Serializable serializable) {
        this.f7936a.execute(new a(i9, 0, this, serializable));
    }
}
