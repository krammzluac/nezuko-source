package a6;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import f6.p;
import g6.k;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f340j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o.b f341k = new o.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f6.i f345d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k6.a f349h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f346e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f347f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f350i = new CopyOnWriteArrayList();

    /* JADX WARN: Code duplicated, block: B:14:0x0070  */
    /* JADX WARN: Code duplicated, block: B:15:0x007a  */
    /* JADX WARN: Code duplicated, block: B:18:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bb A[LOOP:0: B:24:0x00b5->B:26:0x00bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0170  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public g(Context context, j jVar, String str) {
        ?? arrayList;
        ArrayList arrayList2;
        String str2;
        final int i9 = 0;
        new CopyOnWriteArrayList();
        this.f342a = context;
        q4.a.r(str);
        this.f343b = str;
        this.f344c = jVar;
        a aVar = FirebaseInitProvider.f3511s;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList3 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    str2 = ComponentDiscoveryService.class + " has no service info.";
                } else {
                    bundle = serviceInfo.metaData;
                }
                if (bundle == null) {
                    Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                    arrayList = Collections.emptyList();
                } else {
                    arrayList = new ArrayList();
                    for (String str3 : bundle.keySet()) {
                        if (!"com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str3)) && str3.startsWith("com.google.firebase.components:")) {
                            arrayList.add(str3.substring(31));
                        }
                    }
                }
                for (final String str4 : arrayList) {
                    arrayList3.add(new k6.a() { // from class: f6.e
                        @Override // k6.a
                        public final Object get() {
                            int i10 = i9;
                            Object obj = str4;
                            switch (i10) {
                                case 0:
                                    String str5 = (String) obj;
                                    try {
                                        Class<?> cls = Class.forName(str5);
                                        if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                            return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                                        }
                                        throw new o(String.format("Class %s is not an instance of %s", str5, "com.google.firebase.components.ComponentRegistrar"));
                                    } catch (ClassNotFoundException unused) {
                                        Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str5));
                                        return null;
                                    } catch (IllegalAccessException e9) {
                                        throw new o(String.format("Could not instantiate %s.", str5), e9);
                                    } catch (InstantiationException e10) {
                                        throw new o(String.format("Could not instantiate %s.", str5), e10);
                                    } catch (NoSuchMethodException e11) {
                                        throw new o(String.format("Could not instantiate %s", str5), e11);
                                    } catch (InvocationTargetException e12) {
                                        throw new o(String.format("Could not instantiate %s", str5), e12);
                                    }
                                default:
                                    return (ComponentRegistrar) obj;
                            }
                        }
                    });
                }
                Trace.endSection();
                Trace.beginSection("Runtime");
                k kVar = k.f4689s;
                ArrayList arrayList4 = new ArrayList();
                arrayList2 = new ArrayList();
                arrayList4.addAll(arrayList3);
                final FirebaseCommonRegistrar firebaseCommonRegistrar = new FirebaseCommonRegistrar();
                final int i10 = 1;
                arrayList4.add(new k6.a() { // from class: f6.e
                    @Override // k6.a
                    public final Object get() {
                        int i11 = i10;
                        Object obj = firebaseCommonRegistrar;
                        switch (i11) {
                            case 0:
                                String str5 = (String) obj;
                                try {
                                    Class<?> cls = Class.forName(str5);
                                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                        return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                                    }
                                    throw new o(String.format("Class %s is not an instance of %s", str5, "com.google.firebase.components.ComponentRegistrar"));
                                } catch (ClassNotFoundException unused) {
                                    Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str5));
                                    return null;
                                } catch (IllegalAccessException e9) {
                                    throw new o(String.format("Could not instantiate %s.", str5), e9);
                                } catch (InstantiationException e10) {
                                    throw new o(String.format("Could not instantiate %s.", str5), e10);
                                } catch (NoSuchMethodException e11) {
                                    throw new o(String.format("Could not instantiate %s", str5), e11);
                                } catch (InvocationTargetException e12) {
                                    throw new o(String.format("Could not instantiate %s", str5), e12);
                                }
                            default:
                                return (ComponentRegistrar) obj;
                        }
                    }
                });
                final ExecutorsRegistrar executorsRegistrar = new ExecutorsRegistrar();
                arrayList4.add(new k6.a() { // from class: f6.e
                    @Override // k6.a
                    public final Object get() {
                        int i11 = i10;
                        Object obj = executorsRegistrar;
                        switch (i11) {
                            case 0:
                                String str5 = (String) obj;
                                try {
                                    Class<?> cls = Class.forName(str5);
                                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                        return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                                    }
                                    throw new o(String.format("Class %s is not an instance of %s", str5, "com.google.firebase.components.ComponentRegistrar"));
                                } catch (ClassNotFoundException unused) {
                                    Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str5));
                                    return null;
                                } catch (IllegalAccessException e9) {
                                    throw new o(String.format("Could not instantiate %s.", str5), e9);
                                } catch (InstantiationException e10) {
                                    throw new o(String.format("Could not instantiate %s.", str5), e10);
                                } catch (NoSuchMethodException e11) {
                                    throw new o(String.format("Could not instantiate %s", str5), e11);
                                } catch (InvocationTargetException e12) {
                                    throw new o(String.format("Could not instantiate %s", str5), e12);
                                }
                            default:
                                return (ComponentRegistrar) obj;
                        }
                    }
                });
                arrayList2.add(f6.c.b(context, Context.class, new Class[0]));
                arrayList2.add(f6.c.b(this, g.class, new Class[0]));
                arrayList2.add(f6.c.b(jVar, j.class, new Class[0]));
                s4.j jVar2 = new s4.j(3);
                if ((Build.VERSION.SDK_INT >= 24 || n2.h.a(context)) && FirebaseInitProvider.f3512t.get()) {
                    arrayList2.add(f6.c.b(aVar, a.class, new Class[0]));
                }
                f6.i iVar = new f6.i(arrayList4, arrayList2, jVar2);
                this.f345d = iVar;
                Trace.endSection();
                this.f348g = new p(new c(this, i9, context));
                this.f349h = iVar.c(j6.c.class);
                d dVar = new d(this);
                a();
                if (this.f346e.get()) {
                    l4.b.f6335w.f6336s.get();
                }
                this.f350i.add(dVar);
                Trace.endSection();
            }
            str2 = "Context has no PackageManager.";
            Log.w("ComponentDiscovery", str2);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                if (!"com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str3))) {
                }
            }
        }
        while (r0.hasNext()) {
            arrayList3.add(new k6.a() { // from class: f6.e
                @Override // k6.a
                public final Object get() {
                    int i11 = i9;
                    Object obj = str4;
                    switch (i11) {
                        case 0:
                            String str5 = (String) obj;
                            try {
                                Class<?> cls = Class.forName(str5);
                                if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                    return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                                }
                                throw new o(String.format("Class %s is not an instance of %s", str5, "com.google.firebase.components.ComponentRegistrar"));
                            } catch (ClassNotFoundException unused2) {
                                Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str5));
                                return null;
                            } catch (IllegalAccessException e9) {
                                throw new o(String.format("Could not instantiate %s.", str5), e9);
                            } catch (InstantiationException e10) {
                                throw new o(String.format("Could not instantiate %s.", str5), e10);
                            } catch (NoSuchMethodException e11) {
                                throw new o(String.format("Could not instantiate %s", str5), e11);
                            } catch (InvocationTargetException e12) {
                                throw new o(String.format("Could not instantiate %s", str5), e12);
                            }
                        default:
                            return (ComponentRegistrar) obj;
                    }
                }
            });
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        k kVar2 = k.f4689s;
        ArrayList arrayList5 = new ArrayList();
        arrayList2 = new ArrayList();
        arrayList5.addAll(arrayList3);
        final Object firebaseCommonRegistrar2 = new FirebaseCommonRegistrar();
        final int i11 = 1;
        arrayList5.add(new k6.a() { // from class: f6.e
            @Override // k6.a
            public final Object get() {
                int i12 = i11;
                Object obj = firebaseCommonRegistrar2;
                switch (i12) {
                    case 0:
                        String str5 = (String) obj;
                        try {
                            Class<?> cls = Class.forName(str5);
                            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            }
                            throw new o(String.format("Class %s is not an instance of %s", str5, "com.google.firebase.components.ComponentRegistrar"));
                        } catch (ClassNotFoundException unused2) {
                            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str5));
                            return null;
                        } catch (IllegalAccessException e9) {
                            throw new o(String.format("Could not instantiate %s.", str5), e9);
                        } catch (InstantiationException e10) {
                            throw new o(String.format("Could not instantiate %s.", str5), e10);
                        } catch (NoSuchMethodException e11) {
                            throw new o(String.format("Could not instantiate %s", str5), e11);
                        } catch (InvocationTargetException e12) {
                            throw new o(String.format("Could not instantiate %s", str5), e12);
                        }
                    default:
                        return (ComponentRegistrar) obj;
                }
            }
        });
        final Object executorsRegistrar2 = new ExecutorsRegistrar();
        arrayList5.add(new k6.a() { // from class: f6.e
            @Override // k6.a
            public final Object get() {
                int i12 = i11;
                Object obj = executorsRegistrar2;
                switch (i12) {
                    case 0:
                        String str5 = (String) obj;
                        try {
                            Class<?> cls = Class.forName(str5);
                            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            }
                            throw new o(String.format("Class %s is not an instance of %s", str5, "com.google.firebase.components.ComponentRegistrar"));
                        } catch (ClassNotFoundException unused2) {
                            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str5));
                            return null;
                        } catch (IllegalAccessException e9) {
                            throw new o(String.format("Could not instantiate %s.", str5), e9);
                        } catch (InstantiationException e10) {
                            throw new o(String.format("Could not instantiate %s.", str5), e10);
                        } catch (NoSuchMethodException e11) {
                            throw new o(String.format("Could not instantiate %s", str5), e11);
                        } catch (InvocationTargetException e12) {
                            throw new o(String.format("Could not instantiate %s", str5), e12);
                        }
                    default:
                        return (ComponentRegistrar) obj;
                }
            }
        });
        arrayList2.add(f6.c.b(context, Context.class, new Class[0]));
        arrayList2.add(f6.c.b(this, g.class, new Class[0]));
        arrayList2.add(f6.c.b(jVar, j.class, new Class[0]));
        s4.j jVar3 = new s4.j(3);
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList2.add(f6.c.b(aVar, a.class, new Class[0]));
        } else {
            arrayList2.add(f6.c.b(aVar, a.class, new Class[0]));
        }
        f6.i iVar2 = new f6.i(arrayList5, arrayList2, jVar3);
        this.f345d = iVar2;
        Trace.endSection();
        this.f348g = new p(new c(this, i9, context));
        this.f349h = iVar2.c(j6.c.class);
        d dVar2 = new d(this);
        a();
        if (this.f346e.get()) {
            l4.b.f6335w.f6336s.get();
        }
        this.f350i.add(dVar2);
        Trace.endSection();
    }

    public static g b() {
        g gVar;
        synchronized (f340j) {
            try {
                gVar = (g) f341k.getOrDefault("[DEFAULT]", null);
                if (gVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + p4.c.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((j6.c) gVar.f349h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static g e(Context context) {
        synchronized (f340j) {
            try {
                if (f341k.containsKey("[DEFAULT]")) {
                    return b();
                }
                j jVarA = j.a(context);
                if (jVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return f(context, jVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g f(Context context, j jVar) {
        g gVar;
        e.a(context);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f340j) {
            o.b bVar = f341k;
            q4.a.x("FirebaseApp name [DEFAULT] already exists!", !bVar.containsKey("[DEFAULT]"));
            q4.a.w(context, "Application context cannot be null.");
            gVar = new g(context, jVar, "[DEFAULT]");
            bVar.put("[DEFAULT]", gVar);
        }
        gVar.d();
        return gVar;
    }

    public final void a() {
        q4.a.x("FirebaseApp was deleted", !this.f347f.get());
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f343b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.f344c.f357b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void d() {
        HashMap map;
        if (!(Build.VERSION.SDK_INT >= 24 ? n2.h.a(this.f342a) : true)) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.f343b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.f342a;
            AtomicReference atomicReference = f.f338b;
            if (atomicReference.get() == null) {
                f fVar = new f(context);
                while (!atomicReference.compareAndSet(null, fVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(fVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.f343b);
        Log.i("FirebaseApp", sb2.toString());
        f6.i iVar = this.f345d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.f343b);
        AtomicReference atomicReference2 = iVar.f4386f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                ((j6.c) this.f349h.get()).b();
            }
        }
        synchronized (iVar) {
            map = new HashMap(iVar.f4381a);
        }
        iVar.f(map, zEquals);
        ((j6.c) this.f349h.get()).b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        gVar.a();
        return this.f343b.equals(gVar.f343b);
    }

    public final boolean g() {
        boolean z;
        a();
        o6.a aVar = (o6.a) this.f348g.get();
        synchronized (aVar) {
            z = aVar.f6866a;
        }
        return z;
    }

    public final int hashCode() {
        return this.f343b.hashCode();
    }

    public final String toString() {
        g4.b bVar = new g4.b(this);
        bVar.c(this.f343b, "name");
        bVar.c(this.f344c, "options");
        return bVar.toString();
    }
}
