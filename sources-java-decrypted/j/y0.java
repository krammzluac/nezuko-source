package j;

import android.content.Intent;
import android.graphics.Typeface;
import android.widget.TextView;
import w4.k7;
import w4.p4;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5579s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f5580t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f5581u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f5582v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f5583w;

    public /* synthetic */ y0(h.a aVar, int i9, p4 p4Var, Intent intent) {
        this.f5581u = aVar;
        this.f5580t = i9;
        this.f5582v = p4Var;
        this.f5583w = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5579s) {
            case 0:
                ((TextView) this.f5581u).setTypeface((Typeface) this.f5582v, this.f5580t);
                break;
            default:
                h.a aVar = (h.a) this.f5581u;
                int i9 = this.f5580t;
                p4 p4Var = (p4) this.f5582v;
                Intent intent = (Intent) this.f5583w;
                if (((k7) aVar.f4718a).c(i9)) {
                    p4Var.f10090n.c(Integer.valueOf(i9), "Local AppMeasurementService processed last upload request. StartId");
                    aVar.d().f10090n.d("Completed wakeful intent.");
                    ((k7) aVar.f4718a).b(intent);
                }
                break;
        }
    }

    public y0(e1 e1Var, TextView textView, Typeface typeface, int i9) {
        this.f5583w = e1Var;
        this.f5581u = textView;
        this.f5582v = typeface;
        this.f5580t = i9;
    }
}
