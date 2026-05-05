package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.constraintlayout.motion.widget.r;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.core.view.z;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import w6.e;

/* JADX INFO: compiled from: MotionLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class p extends ConstraintLayout implements z {
    public static boolean O2;
    private j A;
    int A2;
    private float B;
    HashMap<View, y6.e> B2;
    private float C;
    private int C2;
    int D;
    private int D2;
    e E;
    private int E2;
    private boolean F;
    Rect F2;
    private boolean G2;
    private y6.b H;
    k H2;
    f I2;
    private boolean J2;
    private RectF K2;
    private d L;
    private View L2;
    private androidx.constraintlayout.motion.widget.b M;
    private Matrix M2;
    boolean N;
    ArrayList<Integer> N2;
    int Q;
    float W1;
    float X1;
    long Y1;
    float Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    r f5479a;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private boolean f5480a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Interpolator f5481b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private ArrayList<n> f5482b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Interpolator f5483c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private ArrayList<n> f5484c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f5485d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    int f5486d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private ArrayList<n> f5487d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5488e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private CopyOnWriteArrayList<j> f5489e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f5490f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private int f5491f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5492g;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private long f5493g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5494h;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private float f5495h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5496i;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f5497i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5498j;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private float f5499j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    HashMap<View, m> f5500k;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    boolean f5501k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f5502l;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    protected boolean f5503l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5504m;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    int f5505m2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f5506n;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    int f5507n2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f5508o;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    int f5509o2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f5510p;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    int f5511p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f5512q;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    int f5513q2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5514r;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    int f5515r2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    int f5516s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    float f5517s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private r6.d f5518t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private boolean f5519u2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private i f5520v2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private Runnable f5521w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f5522x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    int f5523x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int[] f5524x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f5525y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    boolean f5526y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    int f5527y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f5528z2;

    /* JADX INFO: compiled from: MotionLayout.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.f5520v2.a();
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f5530a;

        b(View view) {
            this.f5530a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5530a.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.f5520v2.a();
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    class d extends o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f5533a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f5534b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f5535c;

        d() {
        }

        @Override // androidx.constraintlayout.motion.widget.o
        public float a() {
            return p.this.f5485d;
        }

        public void b(float f11, float f12, float f13) {
            this.f5533a = f11;
            this.f5534b = f12;
            this.f5535c = f13;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12;
            float f13;
            float f14 = this.f5533a;
            if (f14 > 0.0f) {
                float f15 = this.f5535c;
                if (f14 / f15 < f11) {
                    f11 = f14 / f15;
                }
                p.this.f5485d = f14 - (f15 * f11);
                f12 = (f14 * f11) - (((f15 * f11) * f11) / 2.0f);
                f13 = this.f5534b;
            } else {
                float f16 = this.f5535c;
                if ((-f14) / f16 < f11) {
                    f11 = (-f14) / f16;
                }
                p.this.f5485d = (f16 * f11) + f14;
                f12 = (f14 * f11) + (((f16 * f11) * f11) / 2.0f);
                f13 = this.f5534b;
            }
            return f12 + f13;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    private class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f5537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f5538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float[] f5539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Path f5540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f5541e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Paint f5542f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Paint f5543g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Paint f5544h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Paint f5545i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float[] f5546j;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        DashPathEffect f5552p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f5553q;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f5556t;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final int f5547k = -21965;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final int f5548l = -2067046;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final int f5549m = -13391360;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final int f5550n = 1996488704;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final int f5551o = 10;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Rect f5554r = new Rect();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f5555s = false;

        e() {
            this.f5556t = 1;
            Paint paint = new Paint();
            this.f5541e = paint;
            paint.setAntiAlias(true);
            this.f5541e.setColor(-21965);
            this.f5541e.setStrokeWidth(2.0f);
            Paint paint2 = this.f5541e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f5542f = paint3;
            paint3.setAntiAlias(true);
            this.f5542f.setColor(-2067046);
            this.f5542f.setStrokeWidth(2.0f);
            this.f5542f.setStyle(style);
            Paint paint4 = new Paint();
            this.f5543g = paint4;
            paint4.setAntiAlias(true);
            this.f5543g.setColor(-13391360);
            this.f5543g.setStrokeWidth(2.0f);
            this.f5543g.setStyle(style);
            Paint paint5 = new Paint();
            this.f5544h = paint5;
            paint5.setAntiAlias(true);
            this.f5544h.setColor(-13391360);
            this.f5544h.setTextSize(p.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f5546j = new float[8];
            Paint paint6 = new Paint();
            this.f5545i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f5552p = dashPathEffect;
            this.f5543g.setPathEffect(dashPathEffect);
            this.f5539c = new float[100];
            this.f5538b = new int[50];
            if (this.f5555s) {
                this.f5541e.setStrokeWidth(8.0f);
                this.f5545i.setStrokeWidth(8.0f);
                this.f5542f.setStrokeWidth(8.0f);
                this.f5556t = 4;
            }
        }

        private void c(Canvas canvas) {
            canvas.drawLines(this.f5537a, this.f5541e);
        }

        private void d(Canvas canvas) {
            boolean z11 = false;
            boolean z12 = false;
            for (int i11 = 0; i11 < this.f5553q; i11++) {
                int i12 = this.f5538b[i11];
                if (i12 == 1) {
                    z11 = true;
                }
                if (i12 == 0) {
                    z12 = true;
                }
            }
            if (z11) {
                g(canvas);
            }
            if (z12) {
                e(canvas);
            }
        }

        private void e(Canvas canvas) {
            float[] fArr = this.f5537a;
            float f11 = fArr[0];
            float f12 = fArr[1];
            float f13 = fArr[fArr.length - 2];
            float f14 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f11, f13), Math.max(f12, f14), Math.max(f11, f13), Math.max(f12, f14), this.f5543g);
            canvas.drawLine(Math.min(f11, f13), Math.min(f12, f14), Math.min(f11, f13), Math.max(f12, f14), this.f5543g);
        }

        private void f(Canvas canvas, float f11, float f12) {
            float[] fArr = this.f5537a;
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr[fArr.length - 2];
            float f16 = fArr[fArr.length - 1];
            float fMin = Math.min(f13, f15);
            float fMax = Math.max(f14, f16);
            float fMin2 = f11 - Math.min(f13, f15);
            float fMax2 = Math.max(f14, f16) - f12;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            l(str, this.f5544h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f5554r.width() / 2)) + fMin, f12 - 20.0f, this.f5544h);
            canvas.drawLine(f11, f12, Math.min(f13, f15), f12, this.f5543g);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f16 - f14))) + 0.5d)) / 100.0f);
            l(str2, this.f5544h);
            canvas.drawText(str2, f11 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f5554r.height() / 2)), this.f5544h);
            canvas.drawLine(f11, f12, f11, Math.max(f14, f16), this.f5543g);
        }

        private void g(Canvas canvas) {
            float[] fArr = this.f5537a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f5543g);
        }

        private void h(Canvas canvas, float f11, float f12) {
            float[] fArr = this.f5537a;
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr[fArr.length - 2];
            float f16 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f13 - f15, f14 - f16);
            float f17 = f15 - f13;
            float f18 = f16 - f14;
            float f19 = (((f11 - f13) * f17) + ((f12 - f14) * f18)) / (fHypot * fHypot);
            float f21 = f13 + (f17 * f19);
            float f22 = f14 + (f19 * f18);
            Path path = new Path();
            path.moveTo(f11, f12);
            path.lineTo(f21, f22);
            float fHypot2 = (float) Math.hypot(f21 - f11, f22 - f12);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            l(str, this.f5544h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f5554r.width() / 2), -20.0f, this.f5544h);
            canvas.drawLine(f11, f12, f21, f22, this.f5543g);
        }

        private void i(Canvas canvas, float f11, float f12, int i11, int i12) {
            String str = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (p.this.getWidth() - i11))) + 0.5d)) / 100.0f);
            l(str, this.f5544h);
            canvas.drawText(str, ((f11 / 2.0f) - (this.f5554r.width() / 2)) + 0.0f, f12 - 20.0f, this.f5544h);
            canvas.drawLine(f11, f12, Math.min(0.0f, 1.0f), f12, this.f5543g);
            String str2 = "" + (((int) (((double) (((f12 - (i12 / 2)) * 100.0f) / (p.this.getHeight() - i12))) + 0.5d)) / 100.0f);
            l(str2, this.f5544h);
            canvas.drawText(str2, 5.0f + f11, 0.0f - ((f12 / 2.0f) - (this.f5554r.height() / 2)), this.f5544h);
            canvas.drawLine(f11, f12, f11, Math.max(0.0f, 1.0f), this.f5543g);
        }

        private void j(Canvas canvas, m mVar) {
            this.f5540d.reset();
            for (int i11 = 0; i11 <= 50; i11++) {
                mVar.e(i11 / 50, this.f5546j, 0);
                Path path = this.f5540d;
                float[] fArr = this.f5546j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f5540d;
                float[] fArr2 = this.f5546j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f5540d;
                float[] fArr3 = this.f5546j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f5540d;
                float[] fArr4 = this.f5546j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f5540d.close();
            }
            this.f5541e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f5540d, this.f5541e);
            canvas.translate(-2.0f, -2.0f);
            this.f5541e.setColor(-65536);
            canvas.drawPath(this.f5540d, this.f5541e);
        }

        private void k(Canvas canvas, int i11, int i12, m mVar) {
            int width;
            int height;
            View view = mVar.f5449b;
            if (view != null) {
                width = view.getWidth();
                height = mVar.f5449b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i13 = 1; i13 < i12 - 1; i13++) {
                if (i11 != 4 || this.f5538b[i13 - 1] != 0) {
                    float[] fArr = this.f5539c;
                    int i14 = i13 * 2;
                    float f11 = fArr[i14];
                    float f12 = fArr[i14 + 1];
                    this.f5540d.reset();
                    this.f5540d.moveTo(f11, f12 + 10.0f);
                    this.f5540d.lineTo(f11 + 10.0f, f12);
                    this.f5540d.lineTo(f11, f12 - 10.0f);
                    this.f5540d.lineTo(f11 - 10.0f, f12);
                    this.f5540d.close();
                    int i15 = i13 - 1;
                    mVar.q(i15);
                    if (i11 == 4) {
                        int i16 = this.f5538b[i15];
                        if (i16 == 1) {
                            h(canvas, f11 - 0.0f, f12 - 0.0f);
                        } else if (i16 == 0) {
                            f(canvas, f11 - 0.0f, f12 - 0.0f);
                        } else if (i16 == 2) {
                            i(canvas, f11 - 0.0f, f12 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.f5540d, this.f5545i);
                    }
                    if (i11 == 2) {
                        h(canvas, f11 - 0.0f, f12 - 0.0f);
                    }
                    if (i11 == 3) {
                        f(canvas, f11 - 0.0f, f12 - 0.0f);
                    }
                    if (i11 == 6) {
                        i(canvas, f11 - 0.0f, f12 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f5540d, this.f5545i);
                }
            }
            float[] fArr2 = this.f5537a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f5542f);
                float[] fArr3 = this.f5537a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f5542f);
            }
        }

        public void a(Canvas canvas, HashMap<View, m> map, int i11, int i12) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!p.this.isInEditMode() && (i12 & 1) == 2) {
                String str = p.this.getContext().getResources().getResourceName(p.this.f5492g) + ":" + p.this.getProgress();
                canvas.drawText(str, 10.0f, p.this.getHeight() - 30, this.f5544h);
                canvas.drawText(str, 11.0f, p.this.getHeight() - 29, this.f5541e);
            }
            for (m mVar : map.values()) {
                int iM = mVar.m();
                if (i12 > 0 && iM == 0) {
                    iM = 1;
                }
                if (iM != 0) {
                    this.f5553q = mVar.c(this.f5539c, this.f5538b);
                    if (iM >= 1) {
                        int i13 = i11 / 16;
                        float[] fArr = this.f5537a;
                        if (fArr == null || fArr.length != i13 * 2) {
                            this.f5537a = new float[i13 * 2];
                            this.f5540d = new Path();
                        }
                        int i14 = this.f5556t;
                        canvas.translate(i14, i14);
                        this.f5541e.setColor(1996488704);
                        this.f5545i.setColor(1996488704);
                        this.f5542f.setColor(1996488704);
                        this.f5543g.setColor(1996488704);
                        mVar.d(this.f5537a, i13);
                        b(canvas, iM, this.f5553q, mVar);
                        this.f5541e.setColor(-21965);
                        this.f5542f.setColor(-2067046);
                        this.f5545i.setColor(-2067046);
                        this.f5543g.setColor(-13391360);
                        int i15 = this.f5556t;
                        canvas.translate(-i15, -i15);
                        b(canvas, iM, this.f5553q, mVar);
                        if (iM == 5) {
                            j(canvas, mVar);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void b(Canvas canvas, int i11, int i12, m mVar) {
            if (i11 == 4) {
                d(canvas);
            }
            if (i11 == 2) {
                g(canvas);
            }
            if (i11 == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i11, i12, mVar);
        }

        void l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f5554r);
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        w6.f f5558a = new w6.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        w6.f f5559b = new w6.f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.constraintlayout.widget.d f5560c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.widget.d f5561d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5562e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5563f;

        f() {
        }

        private void b(int i11, int i12) {
            int optimizationLevel = p.this.getOptimizationLevel();
            p pVar = p.this;
            if (pVar.f5490f == pVar.getStartState()) {
                p pVar2 = p.this;
                w6.f fVar = this.f5559b;
                androidx.constraintlayout.widget.d dVar = this.f5561d;
                pVar2.resolveSystem(fVar, optimizationLevel, (dVar == null || dVar.f5821e == 0) ? i11 : i12, (dVar == null || dVar.f5821e == 0) ? i12 : i11);
                androidx.constraintlayout.widget.d dVar2 = this.f5560c;
                if (dVar2 != null) {
                    p pVar3 = p.this;
                    w6.f fVar2 = this.f5558a;
                    int i13 = dVar2.f5821e;
                    int i14 = i13 == 0 ? i11 : i12;
                    if (i13 == 0) {
                        i11 = i12;
                    }
                    pVar3.resolveSystem(fVar2, optimizationLevel, i14, i11);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.d dVar3 = this.f5560c;
            if (dVar3 != null) {
                p pVar4 = p.this;
                w6.f fVar3 = this.f5558a;
                int i15 = dVar3.f5821e;
                pVar4.resolveSystem(fVar3, optimizationLevel, i15 == 0 ? i11 : i12, i15 == 0 ? i12 : i11);
            }
            p pVar5 = p.this;
            w6.f fVar4 = this.f5559b;
            androidx.constraintlayout.widget.d dVar4 = this.f5561d;
            int i16 = (dVar4 == null || dVar4.f5821e == 0) ? i11 : i12;
            if (dVar4 == null || dVar4.f5821e == 0) {
                i11 = i12;
            }
            pVar5.resolveSystem(fVar4, optimizationLevel, i16, i11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void j(w6.f fVar, androidx.constraintlayout.widget.d dVar) {
            SparseArray<w6.e> sparseArray = new SparseArray<>();
            e.a aVar = new e.a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, fVar);
            sparseArray.put(p.this.getId(), fVar);
            if (dVar != null && dVar.f5821e != 0) {
                p pVar = p.this;
                pVar.resolveSystem(this.f5559b, pVar.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(p.this.getHeight(), WXVideoFileObject.FILE_SIZE_LIMIT), View.MeasureSpec.makeMeasureSpec(p.this.getWidth(), WXVideoFileObject.FILE_SIZE_LIMIT));
            }
            for (w6.e eVar : fVar.z1()) {
                eVar.G0(true);
                sparseArray.put(((View) eVar.u()).getId(), eVar);
            }
            for (w6.e eVar2 : fVar.z1()) {
                View view = (View) eVar2.u();
                dVar.l(view.getId(), aVar);
                eVar2.r1(dVar.B(view.getId()));
                eVar2.S0(dVar.w(view.getId()));
                if (view instanceof androidx.constraintlayout.widget.b) {
                    dVar.j((androidx.constraintlayout.widget.b) view, eVar2, aVar, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).w();
                    }
                }
                aVar.resolveLayoutDirection(p.this.getLayoutDirection());
                p.this.applyConstraintsFromLayoutParams(false, view, eVar2, aVar, sparseArray);
                if (dVar.A(view.getId()) == 1) {
                    eVar2.q1(view.getVisibility());
                } else {
                    eVar2.q1(dVar.z(view.getId()));
                }
            }
            for (w6.e eVar3 : fVar.z1()) {
                if (eVar3 instanceof w6.m) {
                    androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) eVar3.u();
                    w6.i iVar = (w6.i) eVar3;
                    bVar.v(fVar, iVar, sparseArray);
                    ((w6.m) iVar).B1();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0133 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                Method dump skipped, instruction units count: 341
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.p.f.a():void");
        }

        void c(w6.f fVar, w6.f fVar2) {
            ArrayList<w6.e> arrayListZ1 = fVar.z1();
            HashMap<w6.e, w6.e> map = new HashMap<>();
            map.put(fVar, fVar2);
            fVar2.z1().clear();
            fVar2.n(fVar, map);
            for (w6.e eVar : arrayListZ1) {
                w6.e aVar = eVar instanceof w6.a ? new w6.a() : eVar instanceof w6.h ? new w6.h() : eVar instanceof w6.g ? new w6.g() : eVar instanceof w6.l ? new w6.l() : eVar instanceof w6.i ? new w6.j() : new w6.e();
                fVar2.c(aVar);
                map.put(eVar, aVar);
            }
            for (w6.e eVar2 : arrayListZ1) {
                map.get(eVar2).n(eVar2, map);
            }
        }

        w6.e d(w6.f fVar, View view) {
            if (fVar.u() == view) {
                return fVar;
            }
            ArrayList<w6.e> arrayListZ1 = fVar.z1();
            int size = arrayListZ1.size();
            for (int i11 = 0; i11 < size; i11++) {
                w6.e eVar = arrayListZ1.get(i11);
                if (eVar.u() == view) {
                    return eVar;
                }
            }
            return null;
        }

        void e(w6.f fVar, androidx.constraintlayout.widget.d dVar, androidx.constraintlayout.widget.d dVar2) {
            this.f5560c = dVar;
            this.f5561d = dVar2;
            this.f5558a = new w6.f();
            this.f5559b = new w6.f();
            this.f5558a.e2(((ConstraintLayout) p.this).mLayoutWidget.R1());
            this.f5559b.e2(((ConstraintLayout) p.this).mLayoutWidget.R1());
            this.f5558a.C1();
            this.f5559b.C1();
            c(((ConstraintLayout) p.this).mLayoutWidget, this.f5558a);
            c(((ConstraintLayout) p.this).mLayoutWidget, this.f5559b);
            if (p.this.f5508o > 0.5d) {
                if (dVar != null) {
                    j(this.f5558a, dVar);
                }
                j(this.f5559b, dVar2);
            } else {
                j(this.f5559b, dVar2);
                if (dVar != null) {
                    j(this.f5558a, dVar);
                }
            }
            this.f5558a.h2(p.this.isRtl());
            this.f5558a.j2();
            this.f5559b.h2(p.this.isRtl());
            this.f5559b.j2();
            ViewGroup.LayoutParams layoutParams = p.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    w6.f fVar2 = this.f5558a;
                    e.b bVar = e.b.WRAP_CONTENT;
                    fVar2.W0(bVar);
                    this.f5559b.W0(bVar);
                }
                if (layoutParams.height == -2) {
                    w6.f fVar3 = this.f5558a;
                    e.b bVar2 = e.b.WRAP_CONTENT;
                    fVar3.n1(bVar2);
                    this.f5559b.n1(bVar2);
                }
            }
        }

        public boolean f(int i11, int i12) {
            return (i11 == this.f5562e && i12 == this.f5563f) ? false : true;
        }

        public void g(int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            p pVar = p.this;
            pVar.f5513q2 = mode;
            pVar.f5515r2 = mode2;
            b(i11, i12);
            if (!(p.this.getParent() instanceof p) || mode != 1073741824 || mode2 != 1073741824) {
                b(i11, i12);
                p.this.f5505m2 = this.f5558a.a0();
                p.this.f5507n2 = this.f5558a.z();
                p.this.f5509o2 = this.f5559b.a0();
                p.this.f5511p2 = this.f5559b.z();
                p pVar2 = p.this;
                pVar2.f5503l2 = (pVar2.f5505m2 == pVar2.f5509o2 && pVar2.f5507n2 == pVar2.f5511p2) ? false : true;
            }
            p pVar3 = p.this;
            int i13 = pVar3.f5505m2;
            int i14 = pVar3.f5507n2;
            int i15 = pVar3.f5513q2;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                i13 = (int) (i13 + (pVar3.f5517s2 * (pVar3.f5509o2 - i13)));
            }
            int i16 = i13;
            int i17 = pVar3.f5515r2;
            if (i17 == Integer.MIN_VALUE || i17 == 0) {
                i14 = (int) (i14 + (pVar3.f5517s2 * (pVar3.f5511p2 - i14)));
            }
            p.this.resolveMeasuredDimension(i11, i12, i16, i14, this.f5558a.Z1() || this.f5559b.Z1(), this.f5558a.X1() || this.f5559b.X1());
        }

        public void h() {
            g(p.this.f5494h, p.this.f5496i);
            p.this.e0();
        }

        public void i(int i11, int i12) {
            this.f5562e = i11;
            this.f5563f = i12;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    protected interface g {
        void b();

        void c(MotionEvent motionEvent);

        float d();

        float e();

        void f(int i11);
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    private static class h implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static h f5565b = new h();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        VelocityTracker f5566a;

        private h() {
        }

        public static h a() {
            f5565b.f5566a = VelocityTracker.obtain();
            return f5565b;
        }

        @Override // androidx.constraintlayout.motion.widget.p.g
        public void b() {
            VelocityTracker velocityTracker = this.f5566a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f5566a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.p.g
        public void c(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f5566a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.p.g
        public float d() {
            VelocityTracker velocityTracker = this.f5566a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.p.g
        public float e() {
            VelocityTracker velocityTracker = this.f5566a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.p.g
        public void f(int i11) {
            VelocityTracker velocityTracker = this.f5566a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i11);
            }
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f5567a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f5568b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5569c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5570d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final String f5571e = "motion.progress";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f5572f = "motion.velocity";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f5573g = "motion.StartState";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final String f5574h = "motion.EndState";

        i() {
        }

        void a() {
            int i11 = this.f5569c;
            if (i11 != -1 || this.f5570d != -1) {
                if (i11 == -1) {
                    p.this.k0(this.f5570d);
                } else {
                    int i12 = this.f5570d;
                    if (i12 == -1) {
                        p.this.setState(i11, -1, -1);
                    } else {
                        p.this.setTransition(i11, i12);
                    }
                }
                p.this.setState(k.SETUP);
            }
            if (Float.isNaN(this.f5568b)) {
                if (Float.isNaN(this.f5567a)) {
                    return;
                }
                p.this.setProgress(this.f5567a);
            } else {
                p.this.setProgress(this.f5567a, this.f5568b);
                this.f5567a = Float.NaN;
                this.f5568b = Float.NaN;
                this.f5569c = -1;
                this.f5570d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f5567a);
            bundle.putFloat("motion.velocity", this.f5568b);
            bundle.putInt("motion.StartState", this.f5569c);
            bundle.putInt("motion.EndState", this.f5570d);
            return bundle;
        }

        public void c() {
            this.f5570d = p.this.f5492g;
            this.f5569c = p.this.f5488e;
            this.f5568b = p.this.getVelocity();
            this.f5567a = p.this.getProgress();
        }

        public void d(int i11) {
            this.f5570d = i11;
        }

        public void e(float f11) {
            this.f5567a = f11;
        }

        public void f(int i11) {
            this.f5569c = i11;
        }

        public void g(Bundle bundle) {
            this.f5567a = bundle.getFloat("motion.progress");
            this.f5568b = bundle.getFloat("motion.velocity");
            this.f5569c = bundle.getInt("motion.StartState");
            this.f5570d = bundle.getInt("motion.EndState");
        }

        public void h(float f11) {
            this.f5568b = f11;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    public interface j {
        void a(p pVar, int i11, int i12, float f11);

        void b(p pVar, int i11);

        void c(p pVar, int i11, int i12);

        void d(p pVar, int i11, boolean z11, float f11);
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    enum k {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public p(@NonNull Context context) {
        super(context);
        this.f5483c = null;
        this.f5485d = 0.0f;
        this.f5488e = -1;
        this.f5490f = -1;
        this.f5492g = -1;
        this.f5494h = 0;
        this.f5496i = 0;
        this.f5498j = true;
        this.f5500k = new HashMap<>();
        this.f5502l = 0L;
        this.f5504m = 1.0f;
        this.f5506n = 0.0f;
        this.f5508o = 0.0f;
        this.f5512q = 0.0f;
        this.f5522x = false;
        this.f5525y = false;
        this.D = 0;
        this.F = false;
        this.H = new y6.b();
        this.L = new d();
        this.N = true;
        this.f5526y1 = false;
        this.f5480a2 = false;
        this.f5482b2 = null;
        this.f5484c2 = null;
        this.f5487d2 = null;
        this.f5489e2 = null;
        this.f5491f2 = 0;
        this.f5493g2 = -1L;
        this.f5495h2 = 0.0f;
        this.f5497i2 = 0;
        this.f5499j2 = 0.0f;
        this.f5501k2 = false;
        this.f5503l2 = false;
        this.f5518t2 = new r6.d();
        this.f5519u2 = false;
        this.f5521w2 = null;
        this.f5524x2 = null;
        this.f5527y2 = 0;
        this.f5528z2 = false;
        this.A2 = 0;
        this.B2 = new HashMap<>();
        this.F2 = new Rect();
        this.G2 = false;
        this.H2 = k.UNDEFINED;
        this.I2 = new f();
        this.J2 = false;
        this.K2 = new RectF();
        this.L2 = null;
        this.M2 = null;
        this.N2 = new ArrayList<>();
        Y(null);
    }

    private boolean H(View view, MotionEvent motionEvent, float f11, float f12) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f11, f12);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f11, -f12);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f11, f12);
        if (this.M2 == null) {
            this.M2 = new Matrix();
        }
        matrix.invert(this.M2);
        motionEventObtain.transform(this.M2);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    private void I() {
        r rVar = this.f5479a;
        if (rVar == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int iE = rVar.E();
        r rVar2 = this.f5479a;
        J(iE, rVar2.k(rVar2.E()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (r.b bVar : this.f5479a.n()) {
            if (bVar == this.f5479a.f5598c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            K(bVar);
            int iA = bVar.A();
            int iY = bVar.y();
            String strC = androidx.constraintlayout.motion.widget.a.c(getContext(), iA);
            String strC2 = androidx.constraintlayout.motion.widget.a.c(getContext(), iY);
            if (sparseIntArray.get(iA) == iY) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strC + "->" + strC2);
            }
            if (sparseIntArray2.get(iY) == iA) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strC + "->" + strC2);
            }
            sparseIntArray.put(iA, iY);
            sparseIntArray2.put(iY, iA);
            if (this.f5479a.k(iA) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + strC);
            }
            if (this.f5479a.k(iY) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + strC);
            }
        }
    }

    private void J(int i11, androidx.constraintlayout.widget.d dVar) {
        String strC = androidx.constraintlayout.motion.widget.a.c(getContext(), i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            int id2 = childAt.getId();
            if (id2 == -1) {
                Log.w("MotionLayout", "CHECK: " + strC + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (dVar.v(id2) == null) {
                Log.w("MotionLayout", "CHECK: " + strC + " NO CONSTRAINTS for " + androidx.constraintlayout.motion.widget.a.d(childAt));
            }
        }
        int[] iArrX = dVar.x();
        for (int i13 = 0; i13 < iArrX.length; i13++) {
            int i14 = iArrX[i13];
            String strC2 = androidx.constraintlayout.motion.widget.a.c(getContext(), i14);
            if (findViewById(iArrX[i13]) == null) {
                Log.w("MotionLayout", "CHECK: " + strC + " NO View matches id " + strC2);
            }
            if (dVar.w(i14) == -1) {
                Log.w("MotionLayout", "CHECK: " + strC + "(" + strC2 + ") no LAYOUT_HEIGHT");
            }
            if (dVar.B(i14) == -1) {
                Log.w("MotionLayout", "CHECK: " + strC + "(" + strC2 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    private void K(r.b bVar) {
        if (bVar.A() == bVar.y()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    private void L() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            m mVar = this.f5500k.get(childAt);
            if (mVar != null) {
                mVar.B(childAt);
            }
        }
    }

    private void O() {
        boolean z11;
        float fSignum = Math.signum(this.f5512q - this.f5508o);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f5481b;
        float interpolation = this.f5508o + (!(interpolator instanceof y6.b) ? (((nanoTime - this.f5510p) * fSignum) * 1.0E-9f) / this.f5504m : 0.0f);
        if (this.f5514r) {
            interpolation = this.f5512q;
        }
        if ((fSignum <= 0.0f || interpolation < this.f5512q) && (fSignum > 0.0f || interpolation > this.f5512q)) {
            z11 = false;
        } else {
            interpolation = this.f5512q;
            z11 = true;
        }
        if (interpolator != null && !z11) {
            interpolation = this.F ? interpolator.getInterpolation((nanoTime - this.f5502l) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f5512q) || (fSignum <= 0.0f && interpolation <= this.f5512q)) {
            interpolation = this.f5512q;
        }
        this.f5517s2 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f5483c;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f11 = interpolation;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            m mVar = this.f5500k.get(childAt);
            if (mVar != null) {
                mVar.u(childAt, f11, nanoTime2, this.f5518t2);
            }
        }
        if (this.f5503l2) {
            requestLayout();
        }
    }

    private void P() {
        CopyOnWriteArrayList<j> copyOnWriteArrayList;
        if ((this.A == null && ((copyOnWriteArrayList = this.f5489e2) == null || copyOnWriteArrayList.isEmpty())) || this.f5499j2 == this.f5506n) {
            return;
        }
        if (this.f5497i2 != -1) {
            R();
            this.f5501k2 = true;
        }
        this.f5497i2 = -1;
        float f11 = this.f5506n;
        this.f5499j2 = f11;
        j jVar = this.A;
        if (jVar != null) {
            jVar.a(this, this.f5488e, this.f5492g, f11);
        }
        CopyOnWriteArrayList<j> copyOnWriteArrayList2 = this.f5489e2;
        if (copyOnWriteArrayList2 != null) {
            Iterator<j> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.f5488e, this.f5492g, this.f5506n);
            }
        }
        this.f5501k2 = true;
    }

    private void R() {
        j jVar = this.A;
        if (jVar != null) {
            jVar.c(this, this.f5488e, this.f5492g);
        }
        CopyOnWriteArrayList<j> copyOnWriteArrayList = this.f5489e2;
        if (copyOnWriteArrayList != null) {
            Iterator<j> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().c(this, this.f5488e, this.f5492g);
            }
        }
    }

    private boolean X(float f11, float f12, View view, MotionEvent motionEvent) {
        boolean z11;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (X((r3.getLeft() + f11) - view.getScrollX(), (r3.getTop() + f12) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        } else {
            z11 = false;
        }
        if (!z11) {
            this.K2.set(f11, f12, (view.getRight() + f11) - view.getLeft(), (view.getBottom() + f12) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.K2.contains(motionEvent.getX(), motionEvent.getY())) && H(view, motionEvent, -f11, -f12)) {
                return true;
            }
        }
        return z11;
    }

    private void Y(AttributeSet attributeSet) {
        r rVar;
        O2 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.f6077m8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z11 = true;
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == androidx.constraintlayout.widget.j.f6110p8) {
                    this.f5479a = new r(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == androidx.constraintlayout.widget.j.f6099o8) {
                    this.f5490f = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == androidx.constraintlayout.widget.j.f6132r8) {
                    this.f5512q = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f5522x = true;
                } else if (index == androidx.constraintlayout.widget.j.f6088n8) {
                    z11 = typedArrayObtainStyledAttributes.getBoolean(index, z11);
                } else if (index == androidx.constraintlayout.widget.j.f6143s8) {
                    if (this.D == 0) {
                        this.D = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == androidx.constraintlayout.widget.j.f6121q8) {
                    this.D = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f5479a == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z11) {
                this.f5479a = null;
            }
        }
        if (this.D != 0) {
            I();
        }
        if (this.f5490f != -1 || (rVar = this.f5479a) == null) {
            return;
        }
        this.f5490f = rVar.E();
        this.f5488e = this.f5479a.E();
        this.f5492g = this.f5479a.p();
    }

    private void c0() {
        CopyOnWriteArrayList<j> copyOnWriteArrayList;
        if (this.A == null && ((copyOnWriteArrayList = this.f5489e2) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f5501k2 = false;
        for (Integer num : this.N2) {
            j jVar = this.A;
            if (jVar != null) {
                jVar.b(this, num.intValue());
            }
            CopyOnWriteArrayList<j> copyOnWriteArrayList2 = this.f5489e2;
            if (copyOnWriteArrayList2 != null) {
                Iterator<j> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().b(this, num.intValue());
                }
            }
        }
        this.N2.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        int childCount = getChildCount();
        this.I2.a();
        this.f5522x = true;
        SparseArray sparseArray = new SparseArray();
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            sparseArray.put(childAt.getId(), this.f5500k.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int i13 = this.f5479a.i();
        if (i13 != -1) {
            for (int i14 = 0; i14 < childCount; i14++) {
                m mVar = this.f5500k.get(getChildAt(i14));
                if (mVar != null) {
                    mVar.A(i13);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f5500k.size()];
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            m mVar2 = this.f5500k.get(getChildAt(i16));
            if (mVar2.h() != -1) {
                sparseBooleanArray.put(mVar2.h(), true);
                iArr[i15] = mVar2.h();
                i15++;
            }
        }
        if (this.f5487d2 != null) {
            for (int i17 = 0; i17 < i15; i17++) {
                m mVar3 = this.f5500k.get(findViewById(iArr[i17]));
                if (mVar3 != null) {
                    this.f5479a.s(mVar3);
                }
            }
            Iterator<n> it = this.f5487d2.iterator();
            while (it.hasNext()) {
                it.next().D(this, this.f5500k);
            }
            for (int i18 = 0; i18 < i15; i18++) {
                m mVar4 = this.f5500k.get(findViewById(iArr[i18]));
                if (mVar4 != null) {
                    mVar4.F(width, height, this.f5504m, getNanoTime());
                }
            }
        } else {
            for (int i19 = 0; i19 < i15; i19++) {
                m mVar5 = this.f5500k.get(findViewById(iArr[i19]));
                if (mVar5 != null) {
                    this.f5479a.s(mVar5);
                    mVar5.F(width, height, this.f5504m, getNanoTime());
                }
            }
        }
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt2 = getChildAt(i21);
            m mVar6 = this.f5500k.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && mVar6 != null) {
                this.f5479a.s(mVar6);
                mVar6.F(width, height, this.f5504m, getNanoTime());
            }
        }
        float fD = this.f5479a.D();
        if (fD != 0.0f) {
            boolean z11 = ((double) fD) < 0.0d;
            float fAbs = Math.abs(fD);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i22 = 0; i22 < childCount; i22++) {
                m mVar7 = this.f5500k.get(getChildAt(i22));
                if (!Float.isNaN(mVar7.f5460m)) {
                    for (int i23 = 0; i23 < childCount; i23++) {
                        m mVar8 = this.f5500k.get(getChildAt(i23));
                        if (!Float.isNaN(mVar8.f5460m)) {
                            fMin = Math.min(fMin, mVar8.f5460m);
                            fMax = Math.max(fMax, mVar8.f5460m);
                        }
                    }
                    while (i11 < childCount) {
                        m mVar9 = this.f5500k.get(getChildAt(i11));
                        if (!Float.isNaN(mVar9.f5460m)) {
                            mVar9.f5462o = 1.0f / (1.0f - fAbs);
                            if (z11) {
                                mVar9.f5461n = fAbs - (((fMax - mVar9.f5460m) / (fMax - fMin)) * fAbs);
                            } else {
                                mVar9.f5461n = fAbs - (((mVar9.f5460m - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i11++;
                    }
                    return;
                }
                float fN = mVar7.n();
                float fO = mVar7.o();
                float f11 = z11 ? fO - fN : fO + fN;
                fMin2 = Math.min(fMin2, f11);
                fMax2 = Math.max(fMax2, f11);
            }
            while (i11 < childCount) {
                m mVar10 = this.f5500k.get(getChildAt(i11));
                float fN2 = mVar10.n();
                float fO2 = mVar10.o();
                float f12 = z11 ? fO2 - fN2 : fO2 + fN2;
                mVar10.f5462o = 1.0f / (1.0f - fAbs);
                mVar10.f5461n = fAbs - (((f12 - fMin2) * fAbs) / (fMax2 - fMin2));
                i11++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect f0(w6.e eVar) {
        this.F2.top = eVar.c0();
        this.F2.left = eVar.b0();
        Rect rect = this.F2;
        int iA0 = eVar.a0();
        Rect rect2 = this.F2;
        rect.right = iA0 + rect2.left;
        int iZ = eVar.z();
        Rect rect3 = this.F2;
        rect2.bottom = iZ + rect3.top;
        return rect3;
    }

    private static boolean q0(float f11, float f12, float f13) {
        if (f11 > 0.0f) {
            float f14 = f11 / f13;
            return f12 + ((f11 * f14) - (((f13 * f14) * f14) / 2.0f)) > 1.0f;
        }
        float f15 = (-f11) / f13;
        return f12 + ((f11 * f15) + (((f13 * f15) * f15) / 2.0f)) < 0.0f;
    }

    void G(float f11) {
        if (this.f5479a == null) {
            return;
        }
        float f12 = this.f5508o;
        float f13 = this.f5506n;
        if (f12 != f13 && this.f5514r) {
            this.f5508o = f13;
        }
        float f14 = this.f5508o;
        if (f14 == f11) {
            return;
        }
        this.F = false;
        this.f5512q = f11;
        this.f5504m = r0.o() / 1000.0f;
        setProgress(this.f5512q);
        this.f5481b = null;
        this.f5483c = this.f5479a.r();
        this.f5514r = false;
        this.f5502l = getNanoTime();
        this.f5522x = true;
        this.f5506n = f14;
        this.f5508o = f14;
        invalidate();
    }

    void M(boolean z11) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            m mVar = this.f5500k.get(getChildAt(i11));
            if (mVar != null) {
                mVar.f(z11);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ae, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void N(boolean r21) {
        /*
            Method dump skipped, instruction units count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.p.N(boolean):void");
    }

    protected void Q() {
        int iIntValue;
        CopyOnWriteArrayList<j> copyOnWriteArrayList;
        if ((this.A != null || ((copyOnWriteArrayList = this.f5489e2) != null && !copyOnWriteArrayList.isEmpty())) && this.f5497i2 == -1) {
            this.f5497i2 = this.f5490f;
            if (this.N2.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.N2;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i11 = this.f5490f;
            if (iIntValue != i11 && i11 != -1) {
                this.N2.add(Integer.valueOf(i11));
            }
        }
        c0();
        Runnable runnable = this.f5521w2;
        if (runnable != null) {
            runnable.run();
            this.f5521w2 = null;
        }
        int[] iArr = this.f5524x2;
        if (iArr == null || this.f5527y2 <= 0) {
            return;
        }
        k0(iArr[0]);
        int[] iArr2 = this.f5524x2;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f5527y2--;
    }

    public void S(int i11, boolean z11, float f11) {
        j jVar = this.A;
        if (jVar != null) {
            jVar.d(this, i11, z11, f11);
        }
        CopyOnWriteArrayList<j> copyOnWriteArrayList = this.f5489e2;
        if (copyOnWriteArrayList != null) {
            Iterator<j> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().d(this, i11, z11, f11);
            }
        }
    }

    void T(int i11, float f11, float f12, float f13, float[] fArr) {
        String resourceName;
        HashMap<View, m> map = this.f5500k;
        View viewById = getViewById(i11);
        m mVar = map.get(viewById);
        if (mVar != null) {
            mVar.l(f11, f12, f13, fArr);
            float y11 = viewById.getY();
            this.B = f11;
            this.C = y11;
            return;
        }
        if (viewById == null) {
            resourceName = "" + i11;
        } else {
            resourceName = viewById.getContext().getResources().getResourceName(i11);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    public androidx.constraintlayout.widget.d U(int i11) {
        r rVar = this.f5479a;
        if (rVar == null) {
            return null;
        }
        return rVar.k(i11);
    }

    m V(int i11) {
        return this.f5500k.get(findViewById(i11));
    }

    public r.b W(int i11) {
        return this.f5479a.F(i11);
    }

    public boolean Z() {
        return this.f5498j;
    }

    protected g a0() {
        return h.a();
    }

    void b0() {
        r rVar = this.f5479a;
        if (rVar == null) {
            return;
        }
        if (rVar.g(this, this.f5490f)) {
            requestLayout();
            return;
        }
        int i11 = this.f5490f;
        if (i11 != -1) {
            this.f5479a.f(this, i11);
        }
        if (this.f5479a.a0()) {
            this.f5479a.Y();
        }
    }

    public void d0() {
        this.I2.h();
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        v vVar;
        ArrayList<n> arrayList = this.f5487d2;
        if (arrayList != null) {
            Iterator<n> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().C(canvas);
            }
        }
        N(false);
        r rVar = this.f5479a;
        if (rVar != null && (vVar = rVar.f5613r) != null) {
            vVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.f5479a == null) {
            return;
        }
        if ((this.D & 1) == 1 && !isInEditMode()) {
            this.f5491f2++;
            long nanoTime = getNanoTime();
            long j11 = this.f5493g2;
            if (j11 != -1) {
                if (nanoTime - j11 > 200000000) {
                    this.f5495h2 = ((int) ((this.f5491f2 / (r5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f5491f2 = 0;
                    this.f5493g2 = nanoTime;
                }
            } else {
                this.f5493g2 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            String str = this.f5495h2 + " fps " + androidx.constraintlayout.motion.widget.a.e(this, this.f5488e) + " -> ";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(androidx.constraintlayout.motion.widget.a.e(this, this.f5492g));
            sb2.append(" (progress: ");
            sb2.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb2.append(" ) state=");
            int i11 = this.f5490f;
            sb2.append(i11 == -1 ? "undefined" : androidx.constraintlayout.motion.widget.a.e(this, i11));
            String string = sb2.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.D > 1) {
            if (this.E == null) {
                this.E = new e();
            }
            this.E.a(canvas, this.f5500k, this.f5479a.o(), this.D);
        }
        ArrayList<n> arrayList2 = this.f5487d2;
        if (arrayList2 != null) {
            Iterator<n> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().B(canvas);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g0(int r10, float r11, float r12) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.p.g0(int, float, float):void");
    }

    public int[] getConstraintSetIds() {
        r rVar = this.f5479a;
        if (rVar == null) {
            return null;
        }
        return rVar.m();
    }

    public int getCurrentState() {
        return this.f5490f;
    }

    public ArrayList<r.b> getDefinedTransitions() {
        r rVar = this.f5479a;
        if (rVar == null) {
            return null;
        }
        return rVar.n();
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.M == null) {
            this.M = new androidx.constraintlayout.motion.widget.b(this);
        }
        return this.M;
    }

    public int getEndState() {
        return this.f5492g;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f5508o;
    }

    public r getScene() {
        return this.f5479a;
    }

    public int getStartState() {
        return this.f5488e;
    }

    public float getTargetPosition() {
        return this.f5512q;
    }

    public Bundle getTransitionState() {
        if (this.f5520v2 == null) {
            this.f5520v2 = new i();
        }
        this.f5520v2.c();
        return this.f5520v2.b();
    }

    public long getTransitionTimeMs() {
        if (this.f5479a != null) {
            this.f5504m = r0.o() / 1000.0f;
        }
        return (long) (this.f5504m * 1000.0f);
    }

    public float getVelocity() {
        return this.f5485d;
    }

    @Override // androidx.core.view.y
    public void h(@NonNull View view, @NonNull View view2, int i11, int i12) {
        this.Y1 = getNanoTime();
        this.Z1 = 0.0f;
        this.W1 = 0.0f;
        this.X1 = 0.0f;
    }

    public void h0() {
        G(1.0f);
        this.f5521w2 = null;
    }

    @Override // androidx.core.view.y
    public void i(@NonNull View view, int i11) {
        r rVar = this.f5479a;
        if (rVar != null) {
            float f11 = this.Z1;
            if (f11 == 0.0f) {
                return;
            }
            rVar.P(this.W1 / f11, this.X1 / f11);
        }
    }

    public void i0(Runnable runnable) {
        G(1.0f);
        this.f5521w2 = runnable;
    }

    @Override // androidx.core.view.y
    public void j(@NonNull View view, int i11, int i12, @NonNull int[] iArr, int i13) {
        r.b bVar;
        s sVarB;
        int iQ;
        r rVar = this.f5479a;
        if (rVar == null || (bVar = rVar.f5598c) == null || !bVar.C()) {
            return;
        }
        int i14 = -1;
        if (!bVar.C() || (sVarB = bVar.B()) == null || (iQ = sVarB.q()) == -1 || view.getId() == iQ) {
            if (rVar.v()) {
                s sVarB2 = bVar.B();
                if (sVarB2 != null && (sVarB2.e() & 4) != 0) {
                    i14 = i12;
                }
                float f11 = this.f5506n;
                if ((f11 == 1.0f || f11 == 0.0f) && view.canScrollVertically(i14)) {
                    return;
                }
            }
            if (bVar.B() != null && (bVar.B().e() & 1) != 0) {
                float fW = rVar.w(i11, i12);
                float f12 = this.f5508o;
                if ((f12 <= 0.0f && fW < 0.0f) || (f12 >= 1.0f && fW > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new b(view));
                    return;
                }
            }
            float f13 = this.f5506n;
            long nanoTime = getNanoTime();
            float f14 = i11;
            this.W1 = f14;
            float f15 = i12;
            this.X1 = f15;
            this.Z1 = (float) ((nanoTime - this.Y1) * 1.0E-9d);
            this.Y1 = nanoTime;
            rVar.O(f14, f15);
            if (f13 != this.f5506n) {
                iArr[0] = i11;
                iArr[1] = i12;
            }
            N(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f5526y1 = true;
        }
    }

    public void j0() {
        G(0.0f);
    }

    @Override // androidx.core.view.z
    public void k(@NonNull View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        if (this.f5526y1 || i11 != 0 || i12 != 0) {
            iArr[0] = iArr[0] + i13;
            iArr[1] = iArr[1] + i14;
        }
        this.f5526y1 = false;
    }

    public void k0(int i11) {
        if (isAttachedToWindow()) {
            l0(i11, -1, -1);
            return;
        }
        if (this.f5520v2 == null) {
            this.f5520v2 = new i();
        }
        this.f5520v2.d(i11);
    }

    public void l0(int i11, int i12, int i13) {
        m0(i11, i12, i13, -1);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i11) {
        r.b bVar;
        if (i11 == 0) {
            this.f5479a = null;
            return;
        }
        try {
            r rVar = new r(getContext(), this, i11);
            this.f5479a = rVar;
            if (this.f5490f == -1) {
                this.f5490f = rVar.E();
                this.f5488e = this.f5479a.E();
                this.f5492g = this.f5479a.p();
            }
            if (!isAttachedToWindow()) {
                this.f5479a = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.E2 = display == null ? 0 : display.getRotation();
                r rVar2 = this.f5479a;
                if (rVar2 != null) {
                    androidx.constraintlayout.widget.d dVarK = rVar2.k(this.f5490f);
                    this.f5479a.S(this);
                    ArrayList<n> arrayList = this.f5487d2;
                    if (arrayList != null) {
                        Iterator<n> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().A(this);
                        }
                    }
                    if (dVarK != null) {
                        dVarK.i(this);
                    }
                    this.f5488e = this.f5490f;
                }
                b0();
                i iVar = this.f5520v2;
                if (iVar != null) {
                    if (this.G2) {
                        post(new a());
                        return;
                    } else {
                        iVar.a();
                        return;
                    }
                }
                r rVar3 = this.f5479a;
                if (rVar3 == null || (bVar = rVar3.f5598c) == null || bVar.x() != 4) {
                    return;
                }
                h0();
                setState(k.SETUP);
                setState(k.MOVING);
            } catch (Exception e11) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e11);
            }
        } catch (Exception e12) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e12);
        }
    }

    public void m0(int i11, int i12, int i13, int i14) {
        androidx.constraintlayout.widget.l lVar;
        int iA;
        r rVar = this.f5479a;
        if (rVar != null && (lVar = rVar.f5597b) != null && (iA = lVar.a(this.f5490f, i11, i12, i13)) != -1) {
            i11 = iA;
        }
        int i15 = this.f5490f;
        if (i15 == i11) {
            return;
        }
        if (this.f5488e == i11) {
            G(0.0f);
            if (i14 > 0) {
                this.f5504m = i14 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f5492g == i11) {
            G(1.0f);
            if (i14 > 0) {
                this.f5504m = i14 / 1000.0f;
                return;
            }
            return;
        }
        this.f5492g = i11;
        if (i15 != -1) {
            setTransition(i15, i11);
            G(1.0f);
            this.f5508o = 0.0f;
            h0();
            if (i14 > 0) {
                this.f5504m = i14 / 1000.0f;
                return;
            }
            return;
        }
        this.F = false;
        this.f5512q = 1.0f;
        this.f5506n = 0.0f;
        this.f5508o = 0.0f;
        this.f5510p = getNanoTime();
        this.f5502l = getNanoTime();
        this.f5514r = false;
        this.f5481b = null;
        if (i14 == -1) {
            this.f5504m = this.f5479a.o() / 1000.0f;
        }
        this.f5488e = -1;
        this.f5479a.W(-1, this.f5492g);
        SparseArray sparseArray = new SparseArray();
        if (i14 == 0) {
            this.f5504m = this.f5479a.o() / 1000.0f;
        } else if (i14 > 0) {
            this.f5504m = i14 / 1000.0f;
        }
        int childCount = getChildCount();
        this.f5500k.clear();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            this.f5500k.put(childAt, new m(childAt));
            sparseArray.put(childAt.getId(), this.f5500k.get(childAt));
        }
        this.f5522x = true;
        this.I2.e(this.mLayoutWidget, null, this.f5479a.k(i11));
        d0();
        this.I2.a();
        L();
        int width = getWidth();
        int height = getHeight();
        if (this.f5487d2 != null) {
            for (int i17 = 0; i17 < childCount; i17++) {
                m mVar = this.f5500k.get(getChildAt(i17));
                if (mVar != null) {
                    this.f5479a.s(mVar);
                }
            }
            Iterator<n> it = this.f5487d2.iterator();
            while (it.hasNext()) {
                it.next().D(this, this.f5500k);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                m mVar2 = this.f5500k.get(getChildAt(i18));
                if (mVar2 != null) {
                    mVar2.F(width, height, this.f5504m, getNanoTime());
                }
            }
        } else {
            for (int i19 = 0; i19 < childCount; i19++) {
                m mVar3 = this.f5500k.get(getChildAt(i19));
                if (mVar3 != null) {
                    this.f5479a.s(mVar3);
                    mVar3.F(width, height, this.f5504m, getNanoTime());
                }
            }
        }
        float fD = this.f5479a.D();
        if (fD != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i21 = 0; i21 < childCount; i21++) {
                m mVar4 = this.f5500k.get(getChildAt(i21));
                float fO = mVar4.o() + mVar4.n();
                fMin = Math.min(fMin, fO);
                fMax = Math.max(fMax, fO);
            }
            for (int i22 = 0; i22 < childCount; i22++) {
                m mVar5 = this.f5500k.get(getChildAt(i22));
                float fN = mVar5.n();
                float fO2 = mVar5.o();
                mVar5.f5462o = 1.0f / (1.0f - fD);
                mVar5.f5461n = fD - ((((fN + fO2) - fMin) * fD) / (fMax - fMin));
            }
        }
        this.f5506n = 0.0f;
        this.f5508o = 0.0f;
        this.f5522x = true;
        invalidate();
    }

    @Override // androidx.core.view.y
    public boolean n(@NonNull View view, @NonNull View view2, int i11, int i12) {
        r.b bVar;
        r rVar = this.f5479a;
        return (rVar == null || (bVar = rVar.f5598c) == null || bVar.B() == null || (this.f5479a.f5598c.B().e() & 2) != 0) ? false : true;
    }

    public void n0() {
        this.I2.e(this.mLayoutWidget, this.f5479a.k(this.f5488e), this.f5479a.k(this.f5492g));
        d0();
    }

    public void o0(int i11, androidx.constraintlayout.widget.d dVar) {
        r rVar = this.f5479a;
        if (rVar != null) {
            rVar.T(i11, dVar);
        }
        n0();
        if (this.f5490f == i11) {
            dVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        r.b bVar;
        int i11;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.E2 = display.getRotation();
        }
        r rVar = this.f5479a;
        if (rVar != null && (i11 = this.f5490f) != -1) {
            androidx.constraintlayout.widget.d dVarK = rVar.k(i11);
            this.f5479a.S(this);
            ArrayList<n> arrayList = this.f5487d2;
            if (arrayList != null) {
                Iterator<n> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().A(this);
                }
            }
            if (dVarK != null) {
                dVarK.i(this);
            }
            this.f5488e = this.f5490f;
        }
        b0();
        i iVar = this.f5520v2;
        if (iVar != null) {
            if (this.G2) {
                post(new c());
                return;
            } else {
                iVar.a();
                return;
            }
        }
        r rVar2 = this.f5479a;
        if (rVar2 == null || (bVar = rVar2.f5598c) == null || bVar.x() != 4) {
            return;
        }
        h0();
        setState(k.SETUP);
        setState(k.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s sVarB;
        int iQ;
        RectF rectFP;
        r rVar = this.f5479a;
        if (rVar != null && this.f5498j) {
            v vVar = rVar.f5613r;
            if (vVar != null) {
                vVar.g(motionEvent);
            }
            r.b bVar = this.f5479a.f5598c;
            if (bVar != null && bVar.C() && (sVarB = bVar.B()) != null && ((motionEvent.getAction() != 0 || (rectFP = sVarB.p(this, new RectF())) == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) && (iQ = sVarB.q()) != -1)) {
                View view = this.L2;
                if (view == null || view.getId() != iQ) {
                    this.L2 = findViewById(iQ);
                }
                if (this.L2 != null) {
                    this.K2.set(r0.getLeft(), this.L2.getTop(), this.L2.getRight(), this.L2.getBottom());
                    if (this.K2.contains(motionEvent.getX(), motionEvent.getY()) && !X(this.L2.getLeft(), this.L2.getTop(), this.L2, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) throws Throwable {
        p pVar;
        this.f5519u2 = true;
        try {
            if (this.f5479a == null) {
                super.onLayout(z11, i11, i12, i13, i14);
                this.f5519u2 = false;
                return;
            }
            pVar = this;
            int i15 = i13 - i11;
            int i16 = i14 - i12;
            try {
                if (pVar.f5516s1 != i15 || pVar.f5523x1 != i16) {
                    d0();
                    N(true);
                }
                pVar.f5516s1 = i15;
                pVar.f5523x1 = i16;
                pVar.Q = i15;
                pVar.f5486d1 = i16;
                pVar.f5519u2 = false;
                return;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            pVar = this;
        }
        Throwable th4 = th;
        pVar.f5519u2 = false;
        throw th4;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.f5479a == null) {
            super.onMeasure(i11, i12);
            return;
        }
        boolean z11 = false;
        boolean z12 = (this.f5494h == i11 && this.f5496i == i12) ? false : true;
        if (this.J2) {
            this.J2 = false;
            b0();
            c0();
            z12 = true;
        }
        if (this.mDirtyHierarchy) {
            z12 = true;
        }
        this.f5494h = i11;
        this.f5496i = i12;
        int iE = this.f5479a.E();
        int iP = this.f5479a.p();
        if ((z12 || this.I2.f(iE, iP)) && this.f5488e != -1) {
            super.onMeasure(i11, i12);
            this.I2.e(this.mLayoutWidget, this.f5479a.k(iE), this.f5479a.k(iP));
            this.I2.h();
            this.I2.i(iE, iP);
        } else {
            if (z12) {
                super.onMeasure(i11, i12);
            }
            z11 = true;
        }
        if (this.f5503l2 || z11) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iA0 = this.mLayoutWidget.a0() + getPaddingLeft() + getPaddingRight();
            int iZ = this.mLayoutWidget.z() + paddingTop;
            int i13 = this.f5513q2;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                iA0 = (int) (this.f5505m2 + (this.f5517s2 * (this.f5509o2 - r8)));
                requestLayout();
            }
            int i14 = this.f5515r2;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                iZ = (int) (this.f5507n2 + (this.f5517s2 * (this.f5511p2 - r8)));
                requestLayout();
            }
            setMeasuredDimension(iA0, iZ);
        }
        O();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View view, float f11, float f12, boolean z11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View view, float f11, float f12) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i11) {
        r rVar = this.f5479a;
        if (rVar != null) {
            rVar.V(isRtl());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        r rVar = this.f5479a;
        if (rVar == null || !this.f5498j || !rVar.a0()) {
            return super.onTouchEvent(motionEvent);
        }
        r.b bVar = this.f5479a.f5598c;
        if (bVar != null && !bVar.C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f5479a.Q(motionEvent, getCurrentState(), this);
        if (this.f5479a.f5598c.D(4)) {
            return this.f5479a.f5598c.B().r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof n) {
            n nVar = (n) view;
            if (this.f5489e2 == null) {
                this.f5489e2 = new CopyOnWriteArrayList<>();
            }
            this.f5489e2.add(nVar);
            if (nVar.z()) {
                if (this.f5482b2 == null) {
                    this.f5482b2 = new ArrayList<>();
                }
                this.f5482b2.add(nVar);
            }
            if (nVar.y()) {
                if (this.f5484c2 == null) {
                    this.f5484c2 = new ArrayList<>();
                }
                this.f5484c2.add(nVar);
            }
            if (nVar.x()) {
                if (this.f5487d2 == null) {
                    this.f5487d2 = new ArrayList<>();
                }
                this.f5487d2.add(nVar);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<n> arrayList = this.f5482b2;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<n> arrayList2 = this.f5484c2;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public void p0(int i11, View... viewArr) {
        r rVar = this.f5479a;
        if (rVar != null) {
            rVar.b0(i11, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void parseLayoutDescription(int i11) {
        this.mConstraintLayoutSpec = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        r rVar;
        r.b bVar;
        if (!this.f5503l2 && this.f5490f == -1 && (rVar = this.f5479a) != null && (bVar = rVar.f5598c) != null) {
            int iZ = bVar.z();
            if (iZ == 0) {
                return;
            }
            if (iZ == 2) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    this.f5500k.get(getChildAt(i11)).w();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i11) {
        this.D = i11;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z11) {
        this.G2 = z11;
    }

    public void setInteractionEnabled(boolean z11) {
        this.f5498j = z11;
    }

    public void setInterpolatedProgress(float f11) {
        if (this.f5479a != null) {
            setState(k.MOVING);
            Interpolator interpolatorR = this.f5479a.r();
            if (interpolatorR != null) {
                setProgress(interpolatorR.getInterpolation(f11));
                return;
            }
        }
        setProgress(f11);
    }

    public void setOnHide(float f11) {
        ArrayList<n> arrayList = this.f5484c2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f5484c2.get(i11).setProgress(f11);
            }
        }
    }

    public void setOnShow(float f11) {
        ArrayList<n> arrayList = this.f5482b2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f5482b2.get(i11).setProgress(f11);
            }
        }
    }

    public void setProgress(float f11, float f12) {
        if (!isAttachedToWindow()) {
            if (this.f5520v2 == null) {
                this.f5520v2 = new i();
            }
            this.f5520v2.e(f11);
            this.f5520v2.h(f12);
            return;
        }
        setProgress(f11);
        setState(k.MOVING);
        this.f5485d = f12;
        if (f12 != 0.0f) {
            G(f12 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f11 == 0.0f || f11 == 1.0f) {
                return;
            }
            G(f11 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void setScene(r rVar) {
        this.f5479a = rVar;
        rVar.V(isRtl());
        d0();
    }

    void setStartState(int i11) {
        if (isAttachedToWindow()) {
            this.f5490f = i11;
            return;
        }
        if (this.f5520v2 == null) {
            this.f5520v2 = new i();
        }
        this.f5520v2.f(i11);
        this.f5520v2.d(i11);
    }

    void setState(k kVar) {
        k kVar2 = k.FINISHED;
        if (kVar == kVar2 && this.f5490f == -1) {
            return;
        }
        k kVar3 = this.H2;
        this.H2 = kVar;
        k kVar4 = k.MOVING;
        if (kVar3 == kVar4 && kVar == kVar4) {
            P();
        }
        int iOrdinal = kVar3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && kVar == kVar2) {
                Q();
                return;
            }
            return;
        }
        if (kVar == kVar4) {
            P();
        }
        if (kVar == kVar2) {
            Q();
        }
    }

    public void setTransition(int i11, int i12) {
        if (!isAttachedToWindow()) {
            if (this.f5520v2 == null) {
                this.f5520v2 = new i();
            }
            this.f5520v2.f(i11);
            this.f5520v2.d(i12);
            return;
        }
        r rVar = this.f5479a;
        if (rVar != null) {
            this.f5488e = i11;
            this.f5492g = i12;
            rVar.W(i11, i12);
            this.I2.e(this.mLayoutWidget, this.f5479a.k(i11), this.f5479a.k(i12));
            d0();
            this.f5508o = 0.0f;
            j0();
        }
    }

    public void setTransitionDuration(int i11) {
        r rVar = this.f5479a;
        if (rVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            rVar.U(i11);
        }
    }

    public void setTransitionListener(j jVar) {
        this.A = jVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f5520v2 == null) {
            this.f5520v2 = new i();
        }
        this.f5520v2.g(bundle);
        if (isAttachedToWindow()) {
            this.f5520v2.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.a.c(context, this.f5488e) + "->" + androidx.constraintlayout.motion.widget.a.c(context, this.f5492g) + " (pos:" + this.f5508o + " Dpos/Dt:" + this.f5485d;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i11, int i12, int i13) {
        setState(k.SETUP);
        this.f5490f = i11;
        this.f5488e = -1;
        this.f5492g = -1;
        androidx.constraintlayout.widget.c cVar = this.mConstraintLayoutSpec;
        if (cVar != null) {
            cVar.d(i11, i12, i13);
            return;
        }
        r rVar = this.f5479a;
        if (rVar != null) {
            rVar.k(i11).i(this);
        }
    }

    public void setProgress(float f11) {
        if (f11 < 0.0f || f11 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f5520v2 == null) {
                this.f5520v2 = new i();
            }
            this.f5520v2.e(f11);
            return;
        }
        if (f11 <= 0.0f) {
            if (this.f5508o == 1.0f && this.f5490f == this.f5492g) {
                setState(k.MOVING);
            }
            this.f5490f = this.f5488e;
            if (this.f5508o == 0.0f) {
                setState(k.FINISHED);
            }
        } else if (f11 >= 1.0f) {
            if (this.f5508o == 0.0f && this.f5490f == this.f5488e) {
                setState(k.MOVING);
            }
            this.f5490f = this.f5492g;
            if (this.f5508o == 1.0f) {
                setState(k.FINISHED);
            }
        } else {
            this.f5490f = -1;
            setState(k.MOVING);
        }
        if (this.f5479a == null) {
            return;
        }
        this.f5514r = true;
        this.f5512q = f11;
        this.f5506n = f11;
        this.f5510p = -1L;
        this.f5502l = -1L;
        this.f5481b = null;
        this.f5522x = true;
        invalidate();
    }

    public void setTransition(int i11) {
        float f11;
        if (this.f5479a != null) {
            r.b bVarW = W(i11);
            this.f5488e = bVarW.A();
            this.f5492g = bVarW.y();
            if (!isAttachedToWindow()) {
                if (this.f5520v2 == null) {
                    this.f5520v2 = new i();
                }
                this.f5520v2.f(this.f5488e);
                this.f5520v2.d(this.f5492g);
                return;
            }
            int i12 = this.f5490f;
            if (i12 == this.f5488e) {
                f11 = 0.0f;
            } else {
                f11 = i12 == this.f5492g ? 1.0f : Float.NaN;
            }
            this.f5479a.X(bVarW);
            this.I2.e(this.mLayoutWidget, this.f5479a.k(this.f5488e), this.f5479a.k(this.f5492g));
            d0();
            if (this.f5508o != f11) {
                if (f11 == 0.0f) {
                    M(true);
                    this.f5479a.k(this.f5488e).i(this);
                } else if (f11 == 1.0f) {
                    M(false);
                    this.f5479a.k(this.f5492g).i(this);
                }
            }
            this.f5508o = Float.isNaN(f11) ? 0.0f : f11;
            if (Float.isNaN(f11)) {
                Log.v("MotionLayout", androidx.constraintlayout.motion.widget.a.b() + " transitionToStart ");
                j0();
                return;
            }
            setProgress(f11);
        }
    }

    protected void setTransition(r.b bVar) {
        this.f5479a.X(bVar);
        setState(k.SETUP);
        if (this.f5490f == this.f5479a.p()) {
            this.f5508o = 1.0f;
            this.f5506n = 1.0f;
            this.f5512q = 1.0f;
        } else {
            this.f5508o = 0.0f;
            this.f5506n = 0.0f;
            this.f5512q = 0.0f;
        }
        this.f5510p = bVar.D(1) ? -1L : getNanoTime();
        int iE = this.f5479a.E();
        int iP = this.f5479a.p();
        if (iE == this.f5488e && iP == this.f5492g) {
            return;
        }
        this.f5488e = iE;
        this.f5492g = iP;
        this.f5479a.W(iE, iP);
        this.I2.e(this.mLayoutWidget, this.f5479a.k(this.f5488e), this.f5479a.k(this.f5492g));
        this.I2.i(this.f5488e, this.f5492g);
        this.I2.h();
        d0();
    }

    public p(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5483c = null;
        this.f5485d = 0.0f;
        this.f5488e = -1;
        this.f5490f = -1;
        this.f5492g = -1;
        this.f5494h = 0;
        this.f5496i = 0;
        this.f5498j = true;
        this.f5500k = new HashMap<>();
        this.f5502l = 0L;
        this.f5504m = 1.0f;
        this.f5506n = 0.0f;
        this.f5508o = 0.0f;
        this.f5512q = 0.0f;
        this.f5522x = false;
        this.f5525y = false;
        this.D = 0;
        this.F = false;
        this.H = new y6.b();
        this.L = new d();
        this.N = true;
        this.f5526y1 = false;
        this.f5480a2 = false;
        this.f5482b2 = null;
        this.f5484c2 = null;
        this.f5487d2 = null;
        this.f5489e2 = null;
        this.f5491f2 = 0;
        this.f5493g2 = -1L;
        this.f5495h2 = 0.0f;
        this.f5497i2 = 0;
        this.f5499j2 = 0.0f;
        this.f5501k2 = false;
        this.f5503l2 = false;
        this.f5518t2 = new r6.d();
        this.f5519u2 = false;
        this.f5521w2 = null;
        this.f5524x2 = null;
        this.f5527y2 = 0;
        this.f5528z2 = false;
        this.A2 = 0;
        this.B2 = new HashMap<>();
        this.F2 = new Rect();
        this.G2 = false;
        this.H2 = k.UNDEFINED;
        this.I2 = new f();
        this.J2 = false;
        this.K2 = new RectF();
        this.L2 = null;
        this.M2 = null;
        this.N2 = new ArrayList<>();
        Y(attributeSet);
    }

    public p(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5483c = null;
        this.f5485d = 0.0f;
        this.f5488e = -1;
        this.f5490f = -1;
        this.f5492g = -1;
        this.f5494h = 0;
        this.f5496i = 0;
        this.f5498j = true;
        this.f5500k = new HashMap<>();
        this.f5502l = 0L;
        this.f5504m = 1.0f;
        this.f5506n = 0.0f;
        this.f5508o = 0.0f;
        this.f5512q = 0.0f;
        this.f5522x = false;
        this.f5525y = false;
        this.D = 0;
        this.F = false;
        this.H = new y6.b();
        this.L = new d();
        this.N = true;
        this.f5526y1 = false;
        this.f5480a2 = false;
        this.f5482b2 = null;
        this.f5484c2 = null;
        this.f5487d2 = null;
        this.f5489e2 = null;
        this.f5491f2 = 0;
        this.f5493g2 = -1L;
        this.f5495h2 = 0.0f;
        this.f5497i2 = 0;
        this.f5499j2 = 0.0f;
        this.f5501k2 = false;
        this.f5503l2 = false;
        this.f5518t2 = new r6.d();
        this.f5519u2 = false;
        this.f5521w2 = null;
        this.f5524x2 = null;
        this.f5527y2 = 0;
        this.f5528z2 = false;
        this.A2 = 0;
        this.B2 = new HashMap<>();
        this.F2 = new Rect();
        this.G2 = false;
        this.H2 = k.UNDEFINED;
        this.I2 = new f();
        this.J2 = false;
        this.K2 = new RectF();
        this.L2 = null;
        this.M2 = null;
        this.N2 = new ArrayList<>();
        Y(attributeSet);
    }

    @Override // androidx.core.view.y
    public void m(@NonNull View view, int i11, int i12, int i13, int i14, int i15) {
    }
}
