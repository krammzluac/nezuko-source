package q;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f7136b;

    public c0(float f9, float f10, float f11) {
        this.f7135a = f11;
        l0 l0Var = new l0();
        l0Var.f7231a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        l0Var.f7232b = dSqrt;
        l0Var.f7237g = 1.0f;
        if (f9 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        l0Var.f7237g = f9;
        l0Var.f7233c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        l0Var.f7232b = Math.sqrt(f10);
        l0Var.f7233c = false;
        this.f7136b = l0Var;
    }

    @Override // q.a0
    public final float a(long j5, float f9, float f10, float f11) {
        l0 l0Var = this.f7136b;
        l0Var.f7231a = f10;
        return Float.intBitsToFloat((int) (l0Var.a(f9, f11, j5 / 1000000) >> 32));
    }

    @Override // q.a0
    public final float b(long j5, float f9, float f10, float f11) {
        l0 l0Var = this.f7136b;
        l0Var.f7231a = f10;
        return Float.intBitsToFloat((int) (l0Var.a(f9, f11, j5 / 1000000) & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:107:0x029d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    @Override // q.a0
    public final long c(float f9, float f10, float f11) {
        boolean z;
        boolean z8;
        double d9;
        double dLog;
        double d10;
        long j5;
        double d11;
        l0 l0Var = this.f7136b;
        double d12 = l0Var.f7232b;
        float f12 = l0Var.f7237g;
        float f13 = this.f7135a;
        double d13 = (float) (d12 * d12);
        double d14 = f12;
        double d15 = f11 / f13;
        double d16 = (f9 - f10) / f13;
        double d17 = 1.0f;
        double dSqrt = d14 * 2.0d * Math.sqrt(d13);
        double d18 = -dSqrt;
        double d19 = (dSqrt * dSqrt) - (4.0d * d13);
        s sVar = d19 < 0.0d ? new s(0.0d, Math.sqrt(Math.abs(d19))) : new s(Math.sqrt(d19), 0.0d);
        sVar.f7288a = (sVar.f7288a + d18) / 2.0d;
        sVar.f7289b /= 2.0d;
        s sVar2 = d19 < 0.0d ? new s(0.0d, Math.sqrt(Math.abs(d19))) : new s(Math.sqrt(d19), 0.0d);
        double d20 = -1;
        double d21 = sVar2.f7288a * d20;
        double d22 = sVar2.f7289b * d20;
        sVar2.f7288a = (d21 + d18) / 2.0d;
        sVar2.f7289b = d22 / 2.0d;
        if (d16 == 0.0d && d15 == 0.0d) {
            j5 = 0;
        } else {
            if (d16 < 0.0d) {
                d15 = -d15;
            }
            double dAbs = Math.abs(d16);
            double dAbs2 = Double.MAX_VALUE;
            int i9 = 0;
            if (d14 > 1.0d) {
                double d23 = sVar.f7288a;
                double d24 = sVar2.f7288a;
                double d25 = (d23 * dAbs) - d15;
                double d26 = d23 - d24;
                double d27 = d25 / d26;
                double d28 = dAbs - d27;
                dLog = Math.log(Math.abs(d17 / d28)) / d23;
                double dLog2 = Math.log(Math.abs(d17 / d27)) / d24;
                if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
                    dLog = dLog2;
                } else if (!(!((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true))) {
                    dLog = Math.max(dLog, dLog2);
                }
                double d29 = d28 * d23;
                double dLog3 = Math.log(d29 / ((-d27) * d24)) / (d24 - d23);
                if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                    d11 = -d17;
                } else if (dLog3 <= 0.0d) {
                    dLog = Math.log((-((d27 * d24) * d24)) / (d29 * d23)) / d26;
                    d11 = d17;
                } else if ((-((Math.exp(dLog3 * d24) * d27) + (Math.exp(d23 * dLog3) * d28))) < d17) {
                    d11 = -d17;
                    dLog = (d27 <= 0.0d || d28 >= 0.0d) ? dLog : 0.0d;
                } else {
                    dLog = Math.log((-((d27 * d24) * d24)) / (d29 * d23)) / d26;
                    d11 = d17;
                }
                k0 k0Var = new k0(d28, d23, d27, d24, d11);
                i0 i0Var = new i0(d28, d23, d27, d24, 1);
                if (Math.abs(((Number) k0Var.invoke(Double.valueOf(dLog))).doubleValue()) >= 1.0E-4d) {
                    while (dAbs2 > 0.001d && i9 < 100) {
                        i9++;
                        double dDoubleValue = dLog - (((Number) k0Var.invoke(Double.valueOf(dLog))).doubleValue() / ((Number) i0Var.invoke(Double.valueOf(dLog))).doubleValue());
                        dAbs2 = Math.abs(dLog - dDoubleValue);
                        dLog = dDoubleValue;
                    }
                }
            } else if (d14 < 1.0d) {
                double d30 = sVar.f7288a;
                double d31 = (d15 - (d30 * dAbs)) / sVar.f7289b;
                dLog = Math.log(d17 / Math.sqrt((d31 * d31) + (dAbs * dAbs))) / d30;
            } else {
                double d32 = sVar.f7288a;
                double d33 = d32 * dAbs;
                double d34 = d15 - d33;
                double dLog4 = Math.log(Math.abs(d17 / dAbs)) / d32;
                double dLog5 = Math.log(Math.abs(d17 / d34));
                double dLog6 = dLog5;
                for (int i10 = 0; i10 < 6; i10++) {
                    dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d32));
                }
                double d35 = dLog6 / d32;
                if (Double.isInfinite(dLog4) || Double.isNaN(dLog4)) {
                    z = true;
                    z8 = false;
                } else {
                    z = true;
                    z8 = true;
                }
                if (z8 ^ z) {
                    dLog4 = d35;
                } else if (!(z ^ ((Double.isInfinite(d35) || Double.isNaN(d35)) ? false : true))) {
                    dLog4 = Math.max(dLog4, d35);
                }
                double d36 = (-(d33 + d34)) / (d32 * d34);
                if (Double.isNaN(d36) || d36 <= 0.0d) {
                    d9 = -d17;
                } else {
                    if (d36 > 0.0d) {
                        double d37 = d32 * d36;
                        if ((-((Math.exp(d37) * d36 * d34) + (Math.exp(d37) * dAbs))) < d17) {
                            d10 = -d17;
                            dLog4 = (d34 >= 0.0d || dAbs <= 0.0d) ? dLog4 : 0.0d;
                        } else {
                            d10 = d17;
                            dLog4 = (-(2.0d / d32)) - (dAbs / d34);
                        }
                    } else {
                        d10 = d17;
                        dLog4 = (-(2.0d / d32)) - (dAbs / d34);
                    }
                    d9 = d10;
                }
                i0 i0Var2 = new i0(dAbs, d34, d32, d9, 0);
                j0 j0Var = new j0(d34, d32, dAbs);
                dLog = dLog4;
                while (dAbs2 > 0.001d && i9 < 100) {
                    i9++;
                    double dDoubleValue2 = dLog - (((Number) i0Var2.invoke(Double.valueOf(dLog))).doubleValue() / ((Number) j0Var.invoke(Double.valueOf(dLog))).doubleValue());
                    dAbs2 = Math.abs(dLog - dDoubleValue2);
                    dLog = dDoubleValue2;
                }
            }
            j5 = (long) (dLog * 1000.0d);
        }
        return j5 * 1000000;
    }

    @Override // q.a0
    public final float e(float f9, float f10, float f11) {
        return 0.0f;
    }

    @Override // q.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final k1 d(g1 g1Var) {
        v4.d.m(g1Var, "converter");
        return new k1(this);
    }
}
