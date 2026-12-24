package g4;

import d.e;
import d.j;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h4.b f4644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f4645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InputStream f4648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f4649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f4.a f4650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4655l;

    public d(h4.b bVar) {
        this.f4644a = bVar;
    }

    public static void c(InputStream inputStream) throws Throwable {
        if (inputStream != null) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
                    do {
                        try {
                        } catch (IOException unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader == null) {
                                return;
                            } else {
                                bufferedReader.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException | NullPointerException unused2) {
                                }
                            }
                            throw th;
                        }
                    } while (bufferedReader2.readLine() != null);
                    bufferedReader2.close();
                } catch (IOException | NullPointerException unused3) {
                }
            } catch (IOException unused4) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final boolean a(e4.c cVar) throws IllegalAccessException {
        String str;
        String str2;
        if (this.f4652i != 416 && ((str = this.f4653j) == null || cVar == null || (str2 = cVar.f4180c) == null || str2.equals(str))) {
            return false;
        }
        h4.b bVar = this.f4644a;
        a aVar = a.f4632f;
        if (cVar != null) {
            aVar.a().remove(bVar.f4831l);
        }
        e();
        bVar.f4824e = 0L;
        bVar.f4825f = 0L;
        f4.a aVarB = aVar.b();
        this.f4650g = aVarB;
        aVarB.a(bVar);
        f4.a aVarW = q4.a.W(this.f4650g, bVar);
        this.f4650g = aVarW;
        this.f4652i = aVarW.b();
        return true;
    }

    public final void b(e eVar) {
        InputStream inputStream = this.f4648e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        }
        try {
            if (eVar != null) {
                try {
                    h(eVar);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            if (eVar != null) {
                try {
                    ((BufferedOutputStream) eVar.f3639t).close();
                    ((RandomAccessFile) eVar.f3641v).close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
        } catch (Throwable th) {
            try {
                ((BufferedOutputStream) eVar.f3639t).close();
                ((RandomAccessFile) eVar.f3641v).close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
            throw th;
        }
    }

    public final void d() {
        e4.c cVar = new e4.c();
        h4.b bVar = this.f4644a;
        cVar.f4178a = bVar.f4831l;
        cVar.f4179b = bVar.f4820a;
        cVar.f4180c = this.f4653j;
        cVar.f4181d = bVar.f4821b;
        cVar.f4182e = bVar.f4822c;
        cVar.f4184g = bVar.f4824e;
        cVar.f4183f = this.f4651h;
        cVar.f4185h = System.currentTimeMillis();
        a.f4632f.a().d(cVar);
    }

    public final void e() {
        File file = new File(this.f4655l);
        if (file.exists()) {
            file.delete();
        }
    }

    public final e4.c f() {
        return a.f4632f.a().f(this.f4644a.f4831l);
    }

    public final void g() {
        j jVar;
        h4.b bVar = this.f4644a;
        if (bVar.f4832m == 5 || (jVar = this.f4645b) == null) {
            return;
        }
        long j5 = bVar.f4824e;
        long j9 = this.f4651h;
        c4.a aVar = new c4.a();
        aVar.f2712s = j5;
        aVar.f2713t = j9;
        jVar.obtainMessage(1, aVar).sendToTarget();
    }

    public final void h(e eVar) {
        try {
            ((BufferedOutputStream) eVar.f3639t).flush();
            ((FileDescriptor) eVar.f3640u).sync();
            if (this.f4654k) {
                e4.b bVarA = a.f4632f.a();
                h4.b bVar = this.f4644a;
                bVarA.c(bVar.f4831l, bVar.f4824e, System.currentTimeMillis());
            }
        } catch (IOException e9) {
            e9.printStackTrace();
        }
    }

    public final void i(e eVar) {
        long j5 = this.f4644a.f4824e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j9 = j5 - this.f4647d;
        long j10 = jCurrentTimeMillis - this.f4646c;
        if (j9 <= 65536 || j10 <= 2000) {
            return;
        }
        h(eVar);
        this.f4647d = j5;
        this.f4646c = jCurrentTimeMillis;
    }
}
