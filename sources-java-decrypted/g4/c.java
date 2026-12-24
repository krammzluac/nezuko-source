package g4;

import d.e;
import d.j;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4642s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h4.b f4643t;

    public c(h4.b bVar) {
        this.f4643t = bVar;
        this.f4642s = bVar.f4823d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        b1.b bVar;
        boolean z8;
        boolean z9;
        byte[] bArr;
        long j5;
        h4.b bVar2 = this.f4643t;
        int i9 = 2;
        bVar2.f4832m = 2;
        d dVar = new d(bVar2);
        String str = bVar2.f4822c;
        String str2 = bVar2.f4821b;
        try {
            try {
                if (bVar2.f4829j != null) {
                    dVar.f4645b = new j(bVar2.f4829j);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str2 + File.separator + str);
                sb.append(".temp");
                dVar.f4655l = sb.toString();
                File file = new File(dVar.f4655l);
                e4.c cVarF = dVar.f();
                a aVar = a.f4632f;
                if (cVarF != null) {
                    if (file.exists()) {
                        bVar2.f4825f = cVarF.f4183f;
                        bVar2.f4824e = cVarF.f4184g;
                    } else {
                        aVar.a().remove(bVar2.f4831l);
                        bVar2.f4824e = 0L;
                        bVar2.f4825f = 0L;
                        cVarF = null;
                    }
                }
                f4.a aVarB = aVar.b();
                dVar.f4650g = aVarB;
                aVarB.a(bVar2);
                int i10 = bVar2.f4832m;
                if (i10 != 5) {
                    if (i10 != 3) {
                        f4.a aVarW = q4.a.W(dVar.f4650g, bVar2);
                        dVar.f4650g = aVarW;
                        dVar.f4652i = aVarW.b();
                        dVar.f4653j = dVar.f4650g.f4359s.getHeaderField("ETag");
                        if (dVar.a(cVarF)) {
                            cVarF = null;
                        }
                        int i11 = dVar.f4652i;
                        if (i11 < 200 || i11 >= 300) {
                            b1.b bVar3 = new b1.b();
                            bVar3.f2147a = true;
                            URLConnection uRLConnection = dVar.f4650g.f4359s;
                            d.c(uRLConnection instanceof HttpURLConnection ? ((HttpURLConnection) uRLConnection).getErrorStream() : null);
                            dVar.f4650g.f4359s.getHeaderFields();
                            dVar.b(dVar.f4649f);
                            bVar = bVar3;
                            z8 = false;
                            z = false;
                        } else {
                            boolean z10 = i11 == 206;
                            dVar.f4654k = z10;
                            dVar.f4651h = bVar2.f4825f;
                            if (!z10) {
                                dVar.e();
                            }
                            if (dVar.f4651h == 0) {
                                try {
                                    j5 = Long.parseLong(dVar.f4650g.f4359s.getHeaderField("Content-Length"));
                                } catch (NumberFormatException unused) {
                                    j5 = -1;
                                }
                                dVar.f4651h = j5;
                                bVar2.f4825f = j5;
                            }
                            if (dVar.f4654k && cVarF == null) {
                                dVar.d();
                            }
                            int i12 = bVar2.f4832m;
                            if (i12 != 5) {
                                if (i12 != 3) {
                                    bVar2.b();
                                    dVar.f4648e = dVar.f4650g.f4359s.getInputStream();
                                    byte[] bArr2 = new byte[4096];
                                    if (!file.exists() && (file.getParentFile() == null || file.getParentFile().exists() || file.getParentFile().mkdirs())) {
                                        file.createNewFile();
                                    }
                                    e eVar = new e(file);
                                    dVar.f4649f = eVar;
                                    if (dVar.f4654k) {
                                        bArr = bArr2;
                                        long j9 = bVar2.f4824e;
                                        if (j9 != 0) {
                                            ((RandomAccessFile) eVar.f3641v).seek(j9);
                                        }
                                    } else {
                                        bArr = bArr2;
                                    }
                                    int i13 = bVar2.f4832m;
                                    if (i13 != 5) {
                                        if (i13 != 3) {
                                            while (true) {
                                                int i14 = dVar.f4648e.read(bArr, 0, 4096);
                                                if (i14 == -1) {
                                                    q4.a.s0(dVar.f4655l, str2 + File.separator + str);
                                                    try {
                                                        if (dVar.f4654k) {
                                                            aVar.a().remove(dVar.f4644a.f4831l);
                                                        }
                                                        dVar.b(dVar.f4649f);
                                                        z = true;
                                                        bVar = null;
                                                    } catch (IOException | IllegalAccessException unused2) {
                                                        z = true;
                                                        if (!dVar.f4654k) {
                                                            dVar.e();
                                                        }
                                                        bVar = new b1.b();
                                                        bVar.f2148b = true;
                                                        dVar.b(dVar.f4649f);
                                                    }
                                                    z8 = false;
                                                } else {
                                                    ((BufferedOutputStream) dVar.f4649f.f3639t).write(bArr, 0, i14);
                                                    bVar2.f4824e += (long) i14;
                                                    dVar.g();
                                                    dVar.i(dVar.f4649f);
                                                    int i15 = bVar2.f4832m;
                                                    if (i15 != 5) {
                                                        if (i15 == 3) {
                                                            dVar.h(dVar.f4649f);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            dVar.b(dVar.f4649f);
                            z8 = true;
                            z = false;
                            bVar = null;
                        }
                        z9 = false;
                    }
                    dVar.b(dVar.f4649f);
                    z8 = false;
                    z = false;
                    bVar = null;
                    z9 = true;
                } else {
                    dVar.b(dVar.f4649f);
                    z8 = true;
                    z = false;
                    bVar = null;
                    z9 = false;
                }
            } catch (IOException | IllegalAccessException unused3) {
                z = false;
            }
            if (z) {
                if (bVar2.f4832m != 5) {
                    bVar2.f4832m = 4;
                    d4.a.a().f3980a.f3984c.execute(new h4.a(bVar2, 0));
                    return;
                }
                return;
            }
            if (z9) {
                if (bVar2.f4832m != 5) {
                    d4.a.a().f3980a.f3984c.execute(new h4.a(bVar2, i9));
                }
            } else if (bVar != null) {
                bVar2.a(bVar);
            } else {
                if (z8) {
                    return;
                }
                bVar2.a(new b1.b());
            }
        } catch (Throwable th) {
            dVar.b(dVar.f4649f);
            throw th;
        }
    }
}
