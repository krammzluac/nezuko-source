/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.Animator$AnimatorPauseListener
 *  android.animation.ObjectAnimator
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Canvas
 *  android.graphics.Matrix
 *  android.graphics.Picture
 *  android.graphics.RectF
 *  android.util.Property
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.ViewGroup
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  androidx.compose.ui.platform.m2
 *  androidx.recyclerview.widget.o
 *  y3.a0
 *  y3.g
 *  y3.g0
 *  y3.h0
 *  y3.i0
 *  y3.q
 *  y3.r
 *  y3.x
 *  y3.y
 */
package y3;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.ui.platform.m2;
import androidx.recyclerview.widget.o;
import java.util.HashMap;
import y3.a0;
import y3.g;
import y3.g0;
import y3.h0;
import y3.i0;
import y3.q;
import y3.r;
import y3.x;
import y3.y;

public final class h
extends r {
    public static final String[] Q = new String[]{"android:visibility:visibility", "android:visibility:parent"};
    public int P = 3;

    public h(int n) {
        if ((n & 0xFFFFFFFC) == 0) {
            this.P = n;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    public static void I(y y2) {
        int n = y2.b.getVisibility();
        HashMap hashMap = y2.a;
        hashMap.put("android:visibility:visibility", n);
        y2 = y2.b;
        hashMap.put("android:visibility:parent", y2.getParent());
        int[] nArray = new int[2];
        y2.getLocationOnScreen(nArray);
        hashMap.put("android:visibility:screenLocation", nArray);
    }

    /*
     * Unable to fully structure code
     */
    public static i0 K(y var0, y var1_1) {
        block11: {
            block10: {
                block12: {
                    var5_2 = new Object();
                    var5_2.a = false;
                    var5_2.b = false;
                    var4_3 = null;
                    if (var0 != null && (var6_4 = var0.a).containsKey("android:visibility:visibility")) {
                        var5_2.c = (Integer)var6_4.get("android:visibility:visibility");
                        var5_2.e = (ViewGroup)var6_4.get("android:visibility:parent");
                    } else {
                        var5_2.c = -1;
                        var5_2.e = null;
                    }
                    if (var1_1 != null && (var6_4 = var1_1.a).containsKey("android:visibility:visibility")) {
                        var5_2.d = (Integer)var6_4.get("android:visibility:visibility");
                        var4_3 = (ViewGroup)var6_4.get("android:visibility:parent");
lbl14:
                        // 2 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var5_2.d = -1;
                    ** while (true)
                    var5_2.f = var4_3;
                    if (var0 == null || var1_1 == null) break block10;
                    var3_5 = var5_2.c;
                    var2_6 = var5_2.d;
                    if (var3_5 == var2_6 && var5_2.e == var5_2.f) break block11;
                    if (var3_5 == var2_6) break block12;
                    if (var3_5 == 0) lbl-1000:
                    // 3 sources

                    {
                        while (true) {
                            var5_2.b = false;
lbl27:
                            // 2 sources

                            while (true) {
                                var5_2.a = true;
                                ** GOTO lbl44
                                break;
                            }
                            break;
                        }
                    } else if (var2_6 == 0) lbl-1000:
                    // 3 sources

                    {
                        while (true) {
                            var5_2.b = true;
                            ** continue;
                            break;
                        }
                    }
                    break block11;
                }
                if (var5_2.f == null) ** GOTO lbl-1000
                if (var5_2.e != null) break block11;
                ** GOTO lbl-1000
            }
            if (var0 != null || var5_2.d != 0) ** break;
            ** while (true)
            if (var1_1 != null || var5_2.c != 0) ** break;
            ** while (true)
        }
        return var5_2;
    }

    public final ObjectAnimator J(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        a0.a.n(view, f);
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)view, (Property)a0.b, (float[])new float[]{f2});
        objectAnimator.addListener((Animator.AnimatorListener)new o(view));
        this.a((q)new g((Object)this, 0, (Object)view));
        return objectAnimator;
    }

    public final void e(y y2) {
        h.I(y2);
    }

    public final void h(y y2) {
        h.I(y2);
        y2.a.put("android:fade:transitionAlpha", Float.valueOf(a0.a.m(y2.b)));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Animator l(ViewGroup var1_1, y var2_2, y var3_3) {
        block31: {
            block29: {
                block35: {
                    block33: {
                        block38: {
                            block39: {
                                block36: {
                                    block37: {
                                        block34: {
                                            block28: {
                                                block32: {
                                                    block30: {
                                                        var17_4 = h.K((y)var2_2, var3_3 /* !! */ );
                                                        if (!var17_4.a || var17_4.e == null && var17_4.f == null) ** GOTO lbl-1000
                                                        var15_5 = var17_4.b;
                                                        var5_6 = 0.0f;
                                                        var7_7 /* !! */  = 0;
                                                        if (!var15_5) break block30;
                                                        if ((this.P & 1) != 1 || var3_3 /* !! */  == null) ** GOTO lbl-1000
                                                        var1_1 = var3_3 /* !! */ .b;
                                                        if (var2_2 == null) {
                                                            var3_3 /* !! */  = (View)var1_1.getParent();
                                                            ** if (!h.K((y)this.o((View)var3_3 /* !! */ , (boolean)false), (y)this.r((View)var3_3 /* !! */ , (boolean)false)).a) goto lbl-1000
                                                        }
                                                        ** GOTO lbl-1000
lbl-1000:
                                                        // 2 sources

                                                        {
                                                            var2_2 = null;
                                                            ** GOTO lbl183
                                                        }
lbl-1000:
                                                        // 2 sources

                                                        {
                                                            if ((var4_8 = var2_2 != null && (var2_2 = (Float)var2_2.a.get("android:fade:transitionAlpha")) != null ? var2_2.floatValue() : 0.0f) == 1.0f) {
                                                                var4_8 = var5_6;
                                                            }
                                                            var2_2 = this.J((View)var1_1, var4_8, 1.0f);
                                                        }
                                                        break block31;
                                                    }
                                                    var8_10 /* !! */  = var17_4.d;
                                                    if ((this.P & 2) != 2 || var2_2 == null) ** GOTO lbl-1000
                                                    var3_3 /* !! */  = var3_3 /* !! */  != null ? var3_3 /* !! */ .b : null;
                                                    var20_11 = var2_2.b;
                                                    var17_4 = (View)var20_11.getTag(2131296750);
                                                    if (var17_4 == null) break block32;
                                                    var3_3 /* !! */  = null;
                                                    var6_12 = 1;
                                                    break block29;
                                                }
                                                if (var3_3 /* !! */  != null && var3_3 /* !! */ .getParent() != null) {
                                                    if (var8_10 /* !! */  == 4 || var20_11 == var3_3 /* !! */ ) {
                                                        var17_4 = null;
lbl33:
                                                        // 2 sources

                                                        while (true) {
                                                            var6_12 = 0;
                                                            break block28;
                                                            break;
                                                        }
                                                    }
lbl36:
                                                    // 3 sources

                                                    while (true) {
                                                        var17_4 = null;
                                                        var3_3 /* !! */  = null;
                                                        var6_12 = 1;
                                                        break block28;
                                                        break;
                                                    }
                                                }
                                                ** while (var3_3 /* !! */  == null)
lbl42:
                                                // 1 sources

                                                var18_13 = null;
                                                var17_4 = var3_3 /* !! */ ;
                                                var3_3 /* !! */  = var18_13;
                                                ** while (true)
                                            }
                                            if (var6_12 == 0) break block33;
                                            if (var20_11.getParent() != null) break block34;
                                            var17_4 = var20_11;
                                            var6_12 = var7_7 /* !! */ ;
                                            break block29;
                                        }
                                        if (!(var20_11.getParent() instanceof View)) break block33;
                                        var18_13 = (View)var20_11.getParent();
                                        if (h.K((y)this.r((View)var18_13, (boolean)true), (y)this.o((View)var18_13, (boolean)true)).a) break block35;
                                        var15_5 = x.a;
                                        var19_14 = new Matrix();
                                        var19_14.setTranslate((float)(-var18_13.getScrollX()), (float)(-var18_13.getScrollY()));
                                        var17_4 = a0.a;
                                        var17_4.o(var20_11, var19_14);
                                        var17_4.p((View)var1_1, var19_14);
                                        var17_4 = new RectF(0.0f, 0.0f, (float)var20_11.getWidth(), (float)var20_11.getHeight());
                                        var19_14.mapRect((RectF)var17_4);
                                        var10_15 = Math.round(var17_4.left);
                                        var12_16 = Math.round(var17_4.top);
                                        var11_17 = Math.round(var17_4.right);
                                        var9_18 = Math.round(var17_4.bottom);
                                        var21_19 = new ImageView(var20_11.getContext());
                                        var21_19.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        if (x.a) {
                                            var6_12 = var20_11.isAttachedToWindow() ^ 1;
                                            var15_5 = var1_1.isAttachedToWindow();
                                        } else {
                                            var6_12 = 0;
                                            var15_5 = false;
                                        }
                                        var16_20 = x.b;
                                        if (!var16_20 || var6_12 == 0) break block36;
                                        if (var15_5) break block37;
                                        var19_14 = null;
                                        break block38;
                                    }
                                    var18_13 = (ViewGroup)var20_11.getParent();
                                    var7_7 /* !! */  = var18_13.indexOfChild(var20_11);
                                    var1_1.getOverlay().add(var20_11);
                                    break block39;
                                }
                                var18_13 = null;
                                var7_7 /* !! */  = 0;
                            }
                            var14_21 = Math.round(var17_4.width());
                            var13_22 = Math.round(var17_4.height());
                            if (var14_21 > 0 && var13_22 > 0) {
                                var4_9 = Math.min(1.0f, 1048576.0f / (float)(var14_21 * var13_22));
                                var14_21 = Math.round((float)var14_21 * var4_9);
                                var13_22 = Math.round((float)var13_22 * var4_9);
                                var19_14.postTranslate(-var17_4.left, -var17_4.top);
                                var19_14.postScale(var4_9, var4_9);
                                if (x.c) {
                                    var22_23 = new Picture();
                                    var17_4 = var22_23.beginRecording(var14_21, var13_22);
                                    var17_4.concat(var19_14);
                                    var20_11.draw((Canvas)var17_4);
                                    var22_23.endRecording();
                                    var17_4 = m2.d((Picture)var22_23);
                                } else {
                                    var17_4 = Bitmap.createBitmap((int)var14_21, (int)var13_22, (Bitmap.Config)Bitmap.Config.ARGB_8888);
                                    var22_24 = new Canvas((Bitmap)var17_4);
                                    var22_24.concat(var19_14);
                                    var20_11.draw(var22_24);
                                }
                            } else {
                                var17_4 = null;
                            }
                            var19_14 = var17_4;
                            if (var16_20) {
                                var19_14 = var17_4;
                                if (var6_12 != 0) {
                                    var1_1.getOverlay().remove(var20_11);
                                    var18_13.addView(var20_11, var7_7 /* !! */ );
                                    var19_14 = var17_4;
                                }
                            }
                        }
                        if (var19_14 != null) {
                            var21_19.setImageBitmap((Bitmap)var19_14);
                        }
                        var21_19.measure(View.MeasureSpec.makeMeasureSpec((int)(var11_17 - var10_15), (int)0x40000000), View.MeasureSpec.makeMeasureSpec((int)(var9_18 - var12_16), (int)0x40000000));
                        var21_19.layout(var10_15, var12_16, var11_17, var9_18);
                        var17_4 = var21_19;
                    }
lbl129:
                    // 3 sources

                    while (true) {
                        var6_12 = 0;
                        break block29;
                        break;
                    }
                }
                var6_12 = var18_13.getId();
                if (var18_13.getParent() != null || var6_12 == -1) ** GOTO lbl129
                var1_1.findViewById(var6_12);
                ** while (true)
            }
            var2_2 = var2_2.a;
            if (var17_4 != null) {
                if (var6_12 == 0) {
                    var3_3 /* !! */  = (y)((int[])var2_2.get("android:visibility:screenLocation"));
                    var7_7 /* !! */  = (int)var3_3 /* !! */ [0];
                    var8_10 /* !! */  = (int)var3_3 /* !! */ [1];
                    var3_3 /* !! */  = (y)new int[2];
                    var1_1.getLocationOnScreen((int[])var3_3 /* !! */ );
                    var17_4.offsetLeftAndRight(var7_7 /* !! */  - var3_3 /* !! */ [0] - var17_4.getLeft());
                    var17_4.offsetTopAndBottom(var8_10 /* !! */  - var3_3 /* !! */ [1] - var17_4.getTop());
                    var1_1.getOverlay().add((View)var17_4);
                }
                a0.a.getClass();
                var2_2 = (Float)var2_2.get("android:fade:transitionAlpha");
                var4_9 = var2_2 != null ? var2_2.floatValue() : 1.0f;
                var3_3 /* !! */  = this.J((View)var17_4, var4_9, 0.0f);
                var2_2 = var3_3 /* !! */ ;
                if (var6_12 == 0) {
                    if (var3_3 /* !! */  == null) {
                        var1_1.getOverlay().remove((View)var17_4);
                        var2_2 = var3_3 /* !! */ ;
                    } else {
                        var20_11.setTag(2131296750, (Object)var17_4);
                        this.a((q)new g0(this, var1_1, (View)var17_4, var20_11));
                        var2_2 = var3_3 /* !! */ ;
                    }
                }
            } else if (var3_3 /* !! */  != null) {
                var6_12 = var3_3 /* !! */ .getVisibility();
                var1_1 = a0.a;
                var1_1.l((View)var3_3 /* !! */ , 0);
                var1_1.getClass();
                var2_2 = (Float)var2_2.get("android:fade:transitionAlpha");
                var4_9 = var2_2 != null ? var2_2.floatValue() : 1.0f;
                var2_2 = this.J((View)var3_3 /* !! */ , var4_9, 0.0f);
                if (var2_2 != null) {
                    var1_1 = new h0((View)var3_3 /* !! */ , var8_10 /* !! */ );
                    var2_2.addListener((Animator.AnimatorListener)var1_1);
                    var2_2.addPauseListener((Animator.AnimatorPauseListener)var1_1);
                    this.a((q)var1_1);
                } else {
                    var1_1.l((View)var3_3 /* !! */ , var6_12);
                }
            } else lbl-1000:
            // 3 sources

            {
                var2_2 = null;
            }
        }
        return var2_2;
    }

    public final boolean s(y y2, y y3) {
        boolean bl;
        block3: {
            block5: {
                boolean bl2;
                block4: {
                    block2: {
                        bl2 = false;
                        if (y2 != null || y3 != null) break block2;
                        bl = bl2;
                        break block3;
                    }
                    if (y2 == null || y3 == null || y3.a.containsKey("android:visibility:visibility") == y2.a.containsKey("android:visibility:visibility")) break block4;
                    bl = bl2;
                    break block3;
                }
                y2 = h.K(y2, y3);
                bl = bl2;
                if (!y2.a) break block3;
                if (y2.c == 0) break block5;
                bl = bl2;
                if (y2.d != 0) break block3;
            }
            bl = true;
        }
        return bl;
    }
}
