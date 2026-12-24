package j3;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.emoji2.text.w;
import i8.l;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final File f5669s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f5670t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final File f5671u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RandomAccessFile f5672v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FileChannel f5673w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FileLock f5674x;

    public d(File file, File file2) throws Throwable {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f5669s = file;
        this.f5671u = file2;
        this.f5670t = e(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f5672v = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f5673w = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f5674x = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e9) {
                e = e9;
                a(this.f5673w);
                throw e;
            } catch (Error e10) {
                e = e10;
                a(this.f5673w);
                throw e;
            } catch (RuntimeException e11) {
                e = e11;
                a(this.f5673w);
                throw e;
            }
        } catch (IOException e12) {
            e = e12;
            a(this.f5672v);
            throw e;
        } catch (Error e13) {
            e = e13;
            a(this.f5672v);
            throw e;
        } catch (RuntimeException e14) {
            e = e14;
            a(this.f5672v);
            throw e;
        }
    }

    public static void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e9) {
            Log.w("MultiDex", "Failed to close resource", e9);
        }
    }

    public static void b(ZipFile zipFile, ZipEntry zipEntry, c cVar, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-" + str, ".zip", cVar.getParentFile());
        Log.i("MultiDex", "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i9 = inputStream.read(bArr);
                    if (i9 == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, i9);
                    }
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + cVar.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + cVar.getPath());
                if (fileCreateTempFile.renameTo(cVar)) {
                    a(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + cVar.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            a(inputStream);
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    public static long e(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            w wVarG = l.g(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j5 = wVarG.f1268b;
            randomAccessFile.seek(wVarG.f1267a);
            byte[] bArr = new byte[16384];
            int i9 = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j5));
            while (i9 != -1) {
                crc32.update(bArr, 0, i9);
                j5 -= (long) i9;
                if (j5 == 0) {
                    break;
                }
                i9 = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j5));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public static void q(Context context, long j5, long j9, ArrayList arrayList) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("multidex.version", 4).edit();
        editorEdit.putLong("timestamp", j5);
        editorEdit.putLong("crc", j9);
        editorEdit.putInt("dex.number", arrayList.size() + 1);
        Iterator it = arrayList.iterator();
        int i9 = 2;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            editorEdit.putLong(a2.a.k("dex.crc.", i9), cVar.f5668s);
            editorEdit.putLong("dex.time." + i9, cVar.lastModified());
            i9++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f5674x.release();
        this.f5673w.close();
        this.f5672v.close();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    public final ArrayList f(Context context, boolean z) throws Throwable {
        String str;
        ArrayList arrayListK;
        long jLastModified;
        ArrayList arrayListG;
        StringBuilder sb = new StringBuilder("MultiDexExtractor.load(");
        File file = this.f5669s;
        sb.append(file.getPath());
        sb.append(", ");
        sb.append(z);
        sb.append(", )");
        Log.i("MultiDex", sb.toString());
        if (!this.f5674x.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (z) {
            if (z) {
                str = "Forced extraction must be performed.";
            } else {
                str = "Detected that extraction must be performed.";
            }
            Log.i("MultiDex", str);
            arrayListK = k();
            jLastModified = file.lastModified();
            if (jLastModified == -1) {
                jLastModified--;
            }
            q(context, jLastModified, this.f5670t, arrayListK);
            arrayListG = arrayListK;
        } else {
            SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
            long j5 = sharedPreferences.getLong("timestamp", -1L);
            long jLastModified2 = file.lastModified();
            if (jLastModified2 == -1) {
                jLastModified2--;
            }
            if (j5 == jLastModified2 && sharedPreferences.getLong("crc", -1L) == this.f5670t) {
                try {
                    arrayListG = g(context);
                } catch (IOException e9) {
                    Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e9);
                    arrayListK = k();
                    jLastModified = file.lastModified();
                    if (jLastModified == -1) {
                        jLastModified--;
                    }
                    q(context, jLastModified, this.f5670t, arrayListK);
                    arrayListG = arrayListK;
                }
            } else {
                if (z) {
                    str = "Forced extraction must be performed.";
                } else {
                    str = "Detected that extraction must be performed.";
                }
                Log.i("MultiDex", str);
                arrayListK = k();
                jLastModified = file.lastModified();
                if (jLastModified == -1) {
                    jLastModified--;
                }
            }
            q(context, jLastModified, this.f5670t, arrayListK);
            arrayListG = arrayListK;
        }
        Log.i("MultiDex", "load found " + arrayListG.size() + " secondary dex files");
        return arrayListG;
    }

    public final ArrayList g(Context context) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str = this.f5669s.getName() + ".classes";
        SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
        int i9 = sharedPreferences.getInt("dex.number", 1);
        ArrayList arrayList = new ArrayList(i9 - 1);
        for (int i10 = 2; i10 <= i9; i10++) {
            c cVar = new c(this.f5671u, str + i10 + ".zip");
            if (!cVar.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + cVar.getPath() + "'");
            }
            cVar.f5668s = e(cVar);
            long j5 = sharedPreferences.getLong("dex.crc." + i10, -1L);
            long j9 = sharedPreferences.getLong("dex.time." + i10, -1L);
            long jLastModified = cVar.lastModified();
            if (j9 != jLastModified || j5 != cVar.f5668s) {
                throw new IOException("Invalid extracted dex: " + cVar + " (key \"\"), expected modification time: " + j9 + ", modification time: " + jLastModified + ", expected crc: " + j5 + ", file crc: " + cVar.f5668s);
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public final ArrayList k() throws Throwable {
        Throwable th;
        boolean z;
        StringBuilder sb = new StringBuilder();
        File file = this.f5669s;
        sb.append(file.getName());
        sb.append(".classes");
        String string = sb.toString();
        b bVar = new b();
        File file2 = this.f5671u;
        File[] fileArrListFiles = file2.listFiles(bVar);
        String str = "MultiDex";
        if (fileArrListFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + file2.getPath() + ").");
        } else {
            for (File file3 : fileArrListFiles) {
                Log.i("MultiDex", "Trying to delete old file " + file3.getPath() + " of size " + file3.length());
                if (file3.delete()) {
                    Log.i("MultiDex", "Deleted old file " + file3.getPath());
                } else {
                    Log.w("MultiDex", "Failed to delete old file " + file3.getPath());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i9 = 2;
            while (entry != null) {
                c cVar = new c(file2, string + i9 + ".zip");
                arrayList.add(cVar);
                Log.i(str, "Extraction is needed for file " + cVar);
                int i10 = 0;
                boolean z8 = false;
                while (i10 < 3 && !z8) {
                    int i11 = i10 + 1;
                    b(zipFile, entry, cVar, string);
                    String str2 = str;
                    try {
                        cVar.f5668s = e(cVar);
                        z = true;
                        str = str2;
                    } catch (IOException e9) {
                        try {
                            str = str2;
                            Log.w(str, "Failed to read crc from " + cVar.getAbsolutePath(), e9);
                            z = false;
                        } catch (Throwable th2) {
                            th = th2;
                            str = str2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str = str2;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Extraction ");
                    sb2.append(z ? "succeeded" : "failed");
                    sb2.append(" '");
                    sb2.append(cVar.getAbsolutePath());
                    sb2.append("': length ");
                    ZipEntry zipEntry = entry;
                    String str3 = string;
                    sb2.append(cVar.length());
                    sb2.append(" - crc: ");
                    sb2.append(cVar.f5668s);
                    Log.i(str, sb2.toString());
                    if (!z) {
                        cVar.delete();
                        if (cVar.exists()) {
                            Log.w(str, "Failed to delete corrupted secondary dex '" + cVar.getPath() + "'");
                        }
                    }
                    string = str3;
                    entry = zipEntry;
                    z8 = z;
                    i10 = i11;
                }
                String str4 = string;
                if (!z8) {
                    throw new IOException("Could not create zip file " + cVar.getAbsolutePath() + " for secondary dex (" + i9 + ")");
                }
                i9++;
                entry = zipFile.getEntry("classes" + i9 + ".dex");
                string = str4;
                th = th;
                try {
                    zipFile.close();
                    throw th;
                } catch (IOException e10) {
                    Log.w(str, "Failed to close resource", e10);
                    throw th;
                }
            }
            try {
                zipFile.close();
            } catch (IOException e11) {
                Log.w(str, "Failed to close resource", e11);
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
