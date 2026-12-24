package k2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import d.g0;
import j.r;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f5905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o.f f5906b;

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    static {
        g0 hVar;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            hVar = new l(15, null);
        } else if (i9 >= 28) {
            hVar = new k();
        } else if (i9 >= 26) {
            hVar = new j();
        } else if (i9 < 24) {
            hVar = new h();
        } else {
            Method method = i.f5914w;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                hVar = new i(15, null);
            } else {
                hVar = new h();
            }
        }
        f5905a = hVar;
        f5906b = new o.f(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    public static Typeface a(Context context, j2.e eVar, Resources resources, int i9, String str, int i10, int i11, i8.d dVar, boolean z) {
        Typeface typefaceO;
        Typeface typefaceCreate;
        Typeface typeface;
        int i12 = -3;
        if (eVar instanceof j2.h) {
            j2.h hVar = (j2.h) eVar;
            String str2 = hVar.f5640d;
            typefaceO = null;
            int i13 = 0;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (dVar != null) {
                    dVar.h(typefaceCreate);
                }
                return typefaceCreate;
            }
            int i14 = 1;
            boolean z8 = !z ? dVar != null : hVar.f5639c != 0;
            int i15 = z ? hVar.f5638b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            g0 g0Var = new g0(dVar);
            r rVar = hVar.f5637a;
            g4.b bVar = new g4.b(g0Var, 6, handler);
            if (z8) {
                o.f fVar = o2.g.f6846a;
                String str3 = ((String) rVar.f5474g) + "-" + i11;
                typeface = (Typeface) o2.g.f6846a.b(str3);
                if (typeface != null) {
                    handler.post(new o2.a(bVar, (g0) bVar.f4640t, typeface, i13));
                    typefaceO = typeface;
                } else if (i15 == -1) {
                    o2.f fVarA = o2.g.a(str3, context, rVar, i11);
                    bVar.z(fVarA);
                    typefaceO = fVarA.f6844a;
                } else {
                    try {
                        try {
                            o2.f fVar2 = (o2.f) o2.g.f6847b.submit(new o2.d(str3, context, rVar, i11, 0)).get(i15, TimeUnit.MILLISECONDS);
                            bVar.z(fVar2);
                            typefaceO = fVar2.f6844a;
                        } catch (InterruptedException e9) {
                            throw e9;
                        } catch (ExecutionException e10) {
                            throw new RuntimeException(e10);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) bVar.f4641u).post(new androidx.activity.g(i12, 3, bVar, (g0) bVar.f4640t));
                    }
                }
            } else {
                o.f fVar3 = o2.g.f6846a;
                String str4 = ((String) rVar.f5474g) + "-" + i11;
                typeface = (Typeface) o2.g.f6846a.b(str4);
                if (typeface != null) {
                    handler.post(new o2.a(bVar, (g0) bVar.f4640t, typeface, i13));
                    typefaceO = typeface;
                } else {
                    o2.e eVar2 = new o2.e(i13, bVar);
                    synchronized (o2.g.f6848c) {
                        try {
                            o.k kVar = o2.g.f6849d;
                            ArrayList arrayList = (ArrayList) kVar.getOrDefault(str4, null);
                            if (arrayList != null) {
                                arrayList.add(eVar2);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(eVar2);
                                kVar.put(str4, arrayList2);
                                o2.g.f6847b.execute(new o2.a(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new o2.d(str4, context, rVar, i11, 1), new o2.e(i14, str4), 2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            typefaceO = f5905a.o(context, (j2.f) eVar, resources, i11);
            if (dVar != null) {
                if (typefaceO != null) {
                    dVar.h(typefaceO);
                } else {
                    dVar.g(-3);
                }
            }
        }
        if (typefaceO != null) {
            f5906b.c(b(resources, i9, str, i10, i11), typefaceO);
        }
        return typefaceO;
    }

    public static String b(Resources resources, int i9, String str, int i10, int i11) {
        return resources.getResourcePackageName(i9) + '-' + str + '-' + i10 + '-' + i9 + '-' + i11;
    }
}
