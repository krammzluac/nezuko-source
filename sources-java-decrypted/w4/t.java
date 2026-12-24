package w4;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10185s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f10186t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f10187u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ b f10188v;

    public /* synthetic */ t(b bVar, String str, long j5, int i9) {
        this.f10185s = i9;
        this.f10186t = str;
        this.f10187u = j5;
        this.f10188v = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objValueOf;
        int i9 = this.f10185s;
        long j5 = this.f10187u;
        String str = this.f10186t;
        b bVar = this.f10188v;
        switch (i9) {
            case 0:
                bVar.o();
                q4.a.r(str);
                o.b bVar2 = bVar.f9693c;
                Integer num = (Integer) bVar2.getOrDefault(str, null);
                if (num == null) {
                    bVar.e().f10082f.c(str, "Call to endAdUnitExposure for unknown ad unit id");
                } else {
                    v6 v6VarZ = bVar.s().z(false);
                    int iIntValue = num.intValue() - 1;
                    if (iIntValue != 0) {
                        bVar2.put(str, Integer.valueOf(iIntValue));
                    } else {
                        bVar2.remove(str);
                        o.b bVar3 = bVar.f9692b;
                        Long l9 = (Long) bVar3.getOrDefault(str, null);
                        if (l9 == null) {
                            bVar.e().f10082f.d("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j5 - l9.longValue();
                            bVar3.remove(str);
                            bVar.y(str, jLongValue, v6VarZ);
                        }
                        if (bVar2.isEmpty()) {
                            long j9 = bVar.f9694d;
                            if (j9 != 0) {
                                bVar.w(j5 - j9, v6VarZ);
                                bVar.f9694d = 0L;
                            } else {
                                bVar.e().f10082f.d("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
            default:
                bVar.o();
                q4.a.r(str);
                o.b bVar4 = bVar.f9693c;
                if (bVar4.isEmpty()) {
                    bVar.f9694d = j5;
                }
                Integer num2 = (Integer) bVar4.getOrDefault(str, null);
                if (num2 != null) {
                    objValueOf = Integer.valueOf(num2.intValue() + 1);
                } else if (bVar4.f6805u >= 100) {
                    bVar.e().f10085i.d("Too many ads visible");
                } else {
                    bVar4.put(str, 1);
                    bVar4 = bVar.f9692b;
                    objValueOf = Long.valueOf(j5);
                }
                bVar4.put(str, objValueOf);
                break;
        }
    }
}
