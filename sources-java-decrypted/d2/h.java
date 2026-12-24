package d2;

import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f3888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f3889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f3890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f3891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f3892f;

    public h() {
        k kVar = new k();
        kVar.f3943a = 0;
        kVar.f3944b = 0;
        kVar.f3945c = 1.0f;
        kVar.f3946d = Float.NaN;
        this.f3888b = kVar;
        j jVar = new j();
        jVar.f3934a = -1;
        jVar.f3935b = 0;
        jVar.f3936c = -1;
        jVar.f3937d = Float.NaN;
        jVar.f3938e = Float.NaN;
        jVar.f3939f = Float.NaN;
        jVar.f3940g = -1;
        jVar.f3941h = null;
        jVar.f3942i = -1;
        this.f3889c = jVar;
        i iVar = new i();
        iVar.f3894a = false;
        iVar.f3900d = -1;
        iVar.f3902e = -1;
        iVar.f3904f = -1.0f;
        iVar.f3906g = -1;
        iVar.f3908h = -1;
        iVar.f3910i = -1;
        iVar.f3912j = -1;
        iVar.f3914k = -1;
        iVar.f3916l = -1;
        iVar.f3918m = -1;
        iVar.f3920n = -1;
        iVar.f3922o = -1;
        iVar.f3923p = -1;
        iVar.f3924q = -1;
        iVar.f3925r = -1;
        iVar.f3926s = -1;
        iVar.f3927t = -1;
        iVar.f3928u = -1;
        iVar.f3929v = 0.5f;
        iVar.f3930w = 0.5f;
        iVar.f3931x = null;
        iVar.f3932y = -1;
        iVar.z = 0;
        iVar.A = 0.0f;
        iVar.B = -1;
        iVar.C = -1;
        iVar.D = -1;
        iVar.E = 0;
        iVar.F = 0;
        iVar.G = 0;
        iVar.H = 0;
        iVar.I = 0;
        iVar.J = 0;
        iVar.K = 0;
        iVar.L = Integer.MIN_VALUE;
        iVar.M = Integer.MIN_VALUE;
        iVar.N = Integer.MIN_VALUE;
        iVar.O = Integer.MIN_VALUE;
        iVar.P = Integer.MIN_VALUE;
        iVar.Q = Integer.MIN_VALUE;
        iVar.R = Integer.MIN_VALUE;
        iVar.S = -1.0f;
        iVar.T = -1.0f;
        iVar.U = 0;
        iVar.V = 0;
        iVar.W = 0;
        iVar.X = 0;
        iVar.Y = 0;
        iVar.Z = 0;
        iVar.f3895a0 = 0;
        iVar.f3897b0 = 0;
        iVar.f3899c0 = 1.0f;
        iVar.f3901d0 = 1.0f;
        iVar.f3903e0 = -1;
        iVar.f3905f0 = 0;
        iVar.f3907g0 = -1;
        iVar.f3915k0 = false;
        iVar.f3917l0 = false;
        iVar.f3919m0 = true;
        iVar.f3921n0 = 0;
        this.f3890d = iVar;
        l lVar = new l();
        lVar.f3948a = 0.0f;
        lVar.f3949b = 0.0f;
        lVar.f3950c = 0.0f;
        lVar.f3951d = 1.0f;
        lVar.f3952e = 1.0f;
        lVar.f3953f = Float.NaN;
        lVar.f3954g = Float.NaN;
        lVar.f3955h = -1;
        lVar.f3956i = 0.0f;
        lVar.f3957j = 0.0f;
        lVar.f3958k = 0.0f;
        lVar.f3959l = false;
        lVar.f3960m = 0.0f;
        this.f3891e = lVar;
        this.f3892f = new HashMap();
    }

    public final void a(d dVar) {
        i iVar = this.f3890d;
        dVar.f3834d = iVar.f3906g;
        dVar.f3836e = iVar.f3908h;
        dVar.f3838f = iVar.f3910i;
        dVar.f3840g = iVar.f3912j;
        dVar.f3842h = iVar.f3914k;
        dVar.f3844i = iVar.f3916l;
        dVar.f3846j = iVar.f3918m;
        dVar.f3848k = iVar.f3920n;
        dVar.f3850l = iVar.f3922o;
        dVar.f3852m = iVar.f3923p;
        dVar.f3854n = iVar.f3924q;
        dVar.f3860r = iVar.f3925r;
        dVar.f3861s = iVar.f3926s;
        dVar.f3862t = iVar.f3927t;
        dVar.f3863u = iVar.f3928u;
        ((ViewGroup.MarginLayoutParams) dVar).leftMargin = iVar.E;
        ((ViewGroup.MarginLayoutParams) dVar).rightMargin = iVar.F;
        ((ViewGroup.MarginLayoutParams) dVar).topMargin = iVar.G;
        ((ViewGroup.MarginLayoutParams) dVar).bottomMargin = iVar.H;
        dVar.z = iVar.Q;
        dVar.A = iVar.P;
        dVar.f3865w = iVar.M;
        dVar.f3867y = iVar.O;
        dVar.D = iVar.f3929v;
        dVar.E = iVar.f3930w;
        dVar.f3856o = iVar.f3932y;
        dVar.f3858p = iVar.z;
        dVar.f3859q = iVar.A;
        dVar.F = iVar.f3931x;
        dVar.S = iVar.B;
        dVar.T = iVar.C;
        dVar.H = iVar.S;
        dVar.G = iVar.T;
        dVar.J = iVar.V;
        dVar.I = iVar.U;
        dVar.V = iVar.f3915k0;
        dVar.W = iVar.f3917l0;
        dVar.K = iVar.W;
        dVar.L = iVar.X;
        dVar.O = iVar.Y;
        dVar.P = iVar.Z;
        dVar.M = iVar.f3895a0;
        dVar.N = iVar.f3897b0;
        dVar.Q = iVar.f3899c0;
        dVar.R = iVar.f3901d0;
        dVar.U = iVar.D;
        dVar.f3832c = iVar.f3904f;
        dVar.f3828a = iVar.f3900d;
        dVar.f3830b = iVar.f3902e;
        ((ViewGroup.MarginLayoutParams) dVar).width = iVar.f3896b;
        ((ViewGroup.MarginLayoutParams) dVar).height = iVar.f3898c;
        String str = iVar.f3913j0;
        if (str != null) {
            dVar.X = str;
        }
        dVar.Y = iVar.f3921n0;
        dVar.setMarginStart(iVar.J);
        dVar.setMarginEnd(iVar.I);
        dVar.a();
    }

    public final Object clone() {
        h hVar = new h();
        i iVar = hVar.f3890d;
        iVar.getClass();
        i iVar2 = this.f3890d;
        iVar.f3894a = iVar2.f3894a;
        iVar.f3896b = iVar2.f3896b;
        iVar.f3898c = iVar2.f3898c;
        iVar.f3900d = iVar2.f3900d;
        iVar.f3902e = iVar2.f3902e;
        iVar.f3904f = iVar2.f3904f;
        iVar.f3906g = iVar2.f3906g;
        iVar.f3908h = iVar2.f3908h;
        iVar.f3910i = iVar2.f3910i;
        iVar.f3912j = iVar2.f3912j;
        iVar.f3914k = iVar2.f3914k;
        iVar.f3916l = iVar2.f3916l;
        iVar.f3918m = iVar2.f3918m;
        iVar.f3920n = iVar2.f3920n;
        iVar.f3922o = iVar2.f3922o;
        iVar.f3923p = iVar2.f3923p;
        iVar.f3924q = iVar2.f3924q;
        iVar.f3925r = iVar2.f3925r;
        iVar.f3926s = iVar2.f3926s;
        iVar.f3927t = iVar2.f3927t;
        iVar.f3928u = iVar2.f3928u;
        iVar.f3929v = iVar2.f3929v;
        iVar.f3930w = iVar2.f3930w;
        iVar.f3931x = iVar2.f3931x;
        iVar.f3932y = iVar2.f3932y;
        iVar.z = iVar2.z;
        iVar.A = iVar2.A;
        iVar.B = iVar2.B;
        iVar.C = iVar2.C;
        iVar.D = iVar2.D;
        iVar.E = iVar2.E;
        iVar.F = iVar2.F;
        iVar.G = iVar2.G;
        iVar.H = iVar2.H;
        iVar.I = iVar2.I;
        iVar.J = iVar2.J;
        iVar.K = iVar2.K;
        iVar.L = iVar2.L;
        iVar.M = iVar2.M;
        iVar.N = iVar2.N;
        iVar.O = iVar2.O;
        iVar.P = iVar2.P;
        iVar.Q = iVar2.Q;
        iVar.R = iVar2.R;
        iVar.S = iVar2.S;
        iVar.T = iVar2.T;
        iVar.U = iVar2.U;
        iVar.V = iVar2.V;
        iVar.W = iVar2.W;
        iVar.X = iVar2.X;
        iVar.Y = iVar2.Y;
        iVar.Z = iVar2.Z;
        iVar.f3895a0 = iVar2.f3895a0;
        iVar.f3897b0 = iVar2.f3897b0;
        iVar.f3899c0 = iVar2.f3899c0;
        iVar.f3901d0 = iVar2.f3901d0;
        iVar.f3903e0 = iVar2.f3903e0;
        iVar.f3905f0 = iVar2.f3905f0;
        iVar.f3907g0 = iVar2.f3907g0;
        iVar.f3913j0 = iVar2.f3913j0;
        int[] iArr = iVar2.f3909h0;
        if (iArr == null || iVar2.f3911i0 != null) {
            iVar.f3909h0 = null;
        } else {
            iVar.f3909h0 = Arrays.copyOf(iArr, iArr.length);
        }
        iVar.f3911i0 = iVar2.f3911i0;
        iVar.f3915k0 = iVar2.f3915k0;
        iVar.f3917l0 = iVar2.f3917l0;
        iVar.f3919m0 = iVar2.f3919m0;
        iVar.f3921n0 = iVar2.f3921n0;
        j jVar = hVar.f3889c;
        jVar.getClass();
        j jVar2 = this.f3889c;
        jVar2.getClass();
        jVar.f3934a = jVar2.f3934a;
        jVar.f3936c = jVar2.f3936c;
        jVar.f3938e = jVar2.f3938e;
        jVar.f3937d = jVar2.f3937d;
        k kVar = hVar.f3888b;
        kVar.getClass();
        k kVar2 = this.f3888b;
        kVar2.getClass();
        kVar.f3943a = kVar2.f3943a;
        kVar.f3945c = kVar2.f3945c;
        kVar.f3946d = kVar2.f3946d;
        kVar.f3944b = kVar2.f3944b;
        l lVar = hVar.f3891e;
        lVar.getClass();
        l lVar2 = this.f3891e;
        lVar2.getClass();
        lVar.f3948a = lVar2.f3948a;
        lVar.f3949b = lVar2.f3949b;
        lVar.f3950c = lVar2.f3950c;
        lVar.f3951d = lVar2.f3951d;
        lVar.f3952e = lVar2.f3952e;
        lVar.f3953f = lVar2.f3953f;
        lVar.f3954g = lVar2.f3954g;
        lVar.f3955h = lVar2.f3955h;
        lVar.f3956i = lVar2.f3956i;
        lVar.f3957j = lVar2.f3957j;
        lVar.f3958k = lVar2.f3958k;
        lVar.f3959l = lVar2.f3959l;
        lVar.f3960m = lVar2.f3960m;
        hVar.f3887a = this.f3887a;
        return hVar;
    }
}
