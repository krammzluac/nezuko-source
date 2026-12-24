package androidx.activity.result;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public final void a(Object obj) {
        e eVar = (e) this;
        int i9 = eVar.f574a;
        b.a aVar = eVar.f576c;
        String str = eVar.f575b;
        h hVar = eVar.f577d;
        switch (i9) {
            case 0:
                Integer num = (Integer) hVar.f584c.get(str);
                if (num != null) {
                    hVar.f586e.add(str);
                    try {
                        hVar.b(num.intValue(), aVar, obj);
                        return;
                    } catch (Exception e9) {
                        hVar.f586e.remove(str);
                        throw e9;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            default:
                Integer num2 = (Integer) hVar.f584c.get(str);
                if (num2 != null) {
                    hVar.f586e.add(str);
                    try {
                        hVar.b(num2.intValue(), aVar, obj);
                        return;
                    } catch (Exception e10) {
                        hVar.f586e.remove(str);
                        throw e10;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }
    }
}
