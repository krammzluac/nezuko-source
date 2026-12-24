package i4;

import e4.c;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5228s = 30;

    @Override // java.lang.Runnable
    public final void run() {
        g4.a aVar = g4.a.f4632f;
        List<c> listG = aVar.a().g(this.f5228s);
        if (listG != null) {
            for (c cVar : listG) {
                String str = cVar.f4181d;
                String str2 = cVar.f4182e;
                StringBuilder sb = new StringBuilder();
                StringBuilder sbR = a2.a.r(str);
                sbR.append(File.separator);
                sbR.append(str2);
                sb.append(sbR.toString());
                sb.append(".temp");
                String string = sb.toString();
                aVar.a().remove(cVar.f4178a);
                File file = new File(string);
                if (file.exists()) {
                    file.delete();
                }
            }
        }
    }
}
