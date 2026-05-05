package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.r;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: ViewTransition.java */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5669a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f5673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g f5674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    d.a f5675g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f5679k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Context f5683o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5670b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5671c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5672d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5676h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5677i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5680l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f5681m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f5682n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f5684p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f5685q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5686r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5687s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5688t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5689u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f5690v = -1;

    /* JADX INFO: compiled from: ViewTransition.java */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r6.c f5691a;

        a(r6.c cVar) {
            this.f5691a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            return (float) this.f5691a.a(f11);
        }
    }

    /* JADX INFO: compiled from: ViewTransition.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f5695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        m f5696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5698f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        v f5700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Interpolator f5701i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f5703k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f5704l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f5705m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f5707o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        r6.d f5699g = new r6.d();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f5702j = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Rect f5706n = new Rect();

        b(v vVar, m mVar, int i11, int i12, int i13, Interpolator interpolator, int i14, int i15) {
            this.f5707o = false;
            this.f5700h = vVar;
            this.f5696d = mVar;
            this.f5697e = i11;
            this.f5698f = i12;
            long jNanoTime = System.nanoTime();
            this.f5695c = jNanoTime;
            this.f5705m = jNanoTime;
            this.f5700h.b(this);
            this.f5701i = interpolator;
            this.f5693a = i14;
            this.f5694b = i15;
            if (i13 == 3) {
                this.f5707o = true;
            }
            this.f5704l = i11 == 0 ? Float.MAX_VALUE : 1.0f / i11;
            a();
        }

        void a() {
            if (this.f5702j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long jNanoTime = System.nanoTime();
            long j11 = jNanoTime - this.f5705m;
            this.f5705m = jNanoTime;
            float f11 = this.f5703k + (((float) (j11 * 1.0E-6d)) * this.f5704l);
            this.f5703k = f11;
            if (f11 >= 1.0f) {
                this.f5703k = 1.0f;
            }
            Interpolator interpolator = this.f5701i;
            float interpolation = interpolator == null ? this.f5703k : interpolator.getInterpolation(this.f5703k);
            m mVar = this.f5696d;
            boolean zU = mVar.u(mVar.f5449b, interpolation, jNanoTime, this.f5699g);
            if (this.f5703k >= 1.0f) {
                if (this.f5693a != -1) {
                    this.f5696d.s().setTag(this.f5693a, Long.valueOf(System.nanoTime()));
                }
                if (this.f5694b != -1) {
                    this.f5696d.s().setTag(this.f5694b, null);
                }
                if (!this.f5707o) {
                    this.f5700h.f(this);
                }
            }
            if (this.f5703k < 1.0f || zU) {
                this.f5700h.d();
            }
        }

        void c() {
            long jNanoTime = System.nanoTime();
            long j11 = jNanoTime - this.f5705m;
            this.f5705m = jNanoTime;
            float f11 = this.f5703k - (((float) (j11 * 1.0E-6d)) * this.f5704l);
            this.f5703k = f11;
            if (f11 < 0.0f) {
                this.f5703k = 0.0f;
            }
            Interpolator interpolator = this.f5701i;
            float interpolation = interpolator == null ? this.f5703k : interpolator.getInterpolation(this.f5703k);
            m mVar = this.f5696d;
            boolean zU = mVar.u(mVar.f5449b, interpolation, jNanoTime, this.f5699g);
            if (this.f5703k <= 0.0f) {
                if (this.f5693a != -1) {
                    this.f5696d.s().setTag(this.f5693a, Long.valueOf(System.nanoTime()));
                }
                if (this.f5694b != -1) {
                    this.f5696d.s().setTag(this.f5694b, null);
                }
                this.f5700h.f(this);
            }
            if (this.f5703k > 0.0f || zU) {
                this.f5700h.d();
            }
        }

        public void d(int i11, float f11, float f12) {
            if (i11 == 1) {
                if (this.f5702j) {
                    return;
                }
                e(true);
            } else {
                if (i11 != 2) {
                    return;
                }
                this.f5696d.s().getHitRect(this.f5706n);
                if (this.f5706n.contains((int) f11, (int) f12) || this.f5702j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z11) {
            int i11;
            this.f5702j = z11;
            if (z11 && (i11 = this.f5698f) != -1) {
                this.f5704l = i11 == 0 ? Float.MAX_VALUE : 1.0f / i11;
            }
            this.f5700h.d();
            this.f5705m = System.nanoTime();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[Catch: IOException -> 0x0045, XmlPullParserException -> 0x0048, TryCatch #2 {IOException -> 0x0045, XmlPullParserException -> 0x0048, blocks: (B:3:0x002a, B:37:0x00cc, B:11:0x0039, B:18:0x004b, B:19:0x0053, B:36:0x0099, B:21:0x0057, B:26:0x0068, B:24:0x0060, B:27:0x0070, B:29:0x0076, B:30:0x007a, B:32:0x0082, B:33:0x008a, B:35:0x0092), top: B:42:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    u(android.content.Context r6, org.xmlpull.v1.XmlPullParser r7) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.u.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public static /* synthetic */ void a(u uVar, View[] viewArr) {
        if (uVar.f5684p != -1) {
            for (View view : viewArr) {
                view.setTag(uVar.f5684p, Long.valueOf(System.nanoTime()));
            }
        }
        if (uVar.f5685q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(uVar.f5685q, null);
            }
        }
    }

    private void k(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.j.K9);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == androidx.constraintlayout.widget.j.L9) {
                this.f5669a = typedArrayObtainStyledAttributes.getResourceId(index, this.f5669a);
            } else if (index == androidx.constraintlayout.widget.j.T9) {
                if (p.O2) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f5678j);
                    this.f5678j = resourceId;
                    if (resourceId == -1) {
                        this.f5679k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f5679k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f5678j = typedArrayObtainStyledAttributes.getResourceId(index, this.f5678j);
                }
            } else if (index == androidx.constraintlayout.widget.j.U9) {
                this.f5670b = typedArrayObtainStyledAttributes.getInt(index, this.f5670b);
            } else if (index == androidx.constraintlayout.widget.j.X9) {
                this.f5671c = typedArrayObtainStyledAttributes.getBoolean(index, this.f5671c);
            } else if (index == androidx.constraintlayout.widget.j.V9) {
                this.f5672d = typedArrayObtainStyledAttributes.getInt(index, this.f5672d);
            } else if (index == androidx.constraintlayout.widget.j.P9) {
                this.f5676h = typedArrayObtainStyledAttributes.getInt(index, this.f5676h);
            } else if (index == androidx.constraintlayout.widget.j.Y9) {
                this.f5677i = typedArrayObtainStyledAttributes.getInt(index, this.f5677i);
            } else if (index == androidx.constraintlayout.widget.j.Z9) {
                this.f5673e = typedArrayObtainStyledAttributes.getInt(index, this.f5673e);
            } else if (index == androidx.constraintlayout.widget.j.S9) {
                int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i12 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f5682n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f5680l = -2;
                    }
                } else if (i12 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f5681m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f5680l = -1;
                    } else {
                        this.f5682n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f5680l = -2;
                    }
                } else {
                    this.f5680l = typedArrayObtainStyledAttributes.getInteger(index, this.f5680l);
                }
            } else if (index == androidx.constraintlayout.widget.j.W9) {
                this.f5684p = typedArrayObtainStyledAttributes.getResourceId(index, this.f5684p);
            } else if (index == androidx.constraintlayout.widget.j.O9) {
                this.f5685q = typedArrayObtainStyledAttributes.getResourceId(index, this.f5685q);
            } else if (index == androidx.constraintlayout.widget.j.R9) {
                this.f5686r = typedArrayObtainStyledAttributes.getResourceId(index, this.f5686r);
            } else if (index == androidx.constraintlayout.widget.j.Q9) {
                this.f5687s = typedArrayObtainStyledAttributes.getResourceId(index, this.f5687s);
            } else if (index == androidx.constraintlayout.widget.j.N9) {
                this.f5689u = typedArrayObtainStyledAttributes.getResourceId(index, this.f5689u);
            } else if (index == androidx.constraintlayout.widget.j.M9) {
                this.f5688t = typedArrayObtainStyledAttributes.getInteger(index, this.f5688t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void m(r.b bVar, View view) {
        int i11 = this.f5676h;
        if (i11 != -1) {
            bVar.E(i11);
        }
        bVar.G(this.f5672d);
        bVar.F(this.f5680l, this.f5681m, this.f5682n);
        int id2 = view.getId();
        g gVar = this.f5674f;
        if (gVar != null) {
            ArrayList<d> arrayListD = gVar.d(-1);
            g gVar2 = new g();
            Iterator<d> it = arrayListD.iterator();
            while (it.hasNext()) {
                gVar2.c(it.next().clone().h(id2));
            }
            bVar.t(gVar2);
        }
    }

    void b(v vVar, p pVar, View view) {
        m mVar = new m(view);
        mVar.y(view);
        this.f5674f.a(mVar);
        mVar.F(pVar.getWidth(), pVar.getHeight(), this.f5676h, System.nanoTime());
        new b(vVar, mVar, this.f5676h, this.f5677i, this.f5670b, f(pVar.getContext()), this.f5684p, this.f5685q);
    }

    void c(v vVar, p pVar, int i11, androidx.constraintlayout.widget.d dVar, final View... viewArr) {
        if (this.f5671c) {
            return;
        }
        int i12 = this.f5673e;
        if (i12 == 2) {
            b(vVar, pVar, viewArr[0]);
            return;
        }
        if (i12 == 1) {
            for (int i13 : pVar.getConstraintSetIds()) {
                if (i13 != i11) {
                    androidx.constraintlayout.widget.d dVarU = pVar.U(i13);
                    for (View view : viewArr) {
                        d.a aVarV = dVarU.v(view.getId());
                        d.a aVar = this.f5675g;
                        if (aVar != null) {
                            aVar.d(aVarV);
                            aVarV.f5831g.putAll(this.f5675g.f5831g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.d dVar2 = new androidx.constraintlayout.widget.d();
        dVar2.p(dVar);
        for (View view2 : viewArr) {
            d.a aVarV2 = dVar2.v(view2.getId());
            d.a aVar2 = this.f5675g;
            if (aVar2 != null) {
                aVar2.d(aVarV2);
                aVarV2.f5831g.putAll(this.f5675g.f5831g);
            }
        }
        pVar.o0(i11, dVar2);
        int i14 = androidx.constraintlayout.widget.i.f5933b;
        pVar.o0(i14, dVar);
        pVar.setState(i14, -1, -1);
        r.b bVar = new r.b(-1, pVar.f5479a, i14, i11);
        for (View view3 : viewArr) {
            m(bVar, view3);
        }
        pVar.setTransition(bVar);
        pVar.i0(new Runnable() { // from class: androidx.constraintlayout.motion.widget.t
            @Override // java.lang.Runnable
            public final void run() {
                u.a(this.f5667a, viewArr);
            }
        });
    }

    boolean d(View view) {
        int i11 = this.f5686r;
        boolean z11 = i11 == -1 || view.getTag(i11) != null;
        int i12 = this.f5687s;
        return z11 && (i12 == -1 || view.getTag(i12) == null);
    }

    int e() {
        return this.f5669a;
    }

    Interpolator f(Context context) {
        int i11 = this.f5680l;
        if (i11 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f5682n);
        }
        if (i11 == -1) {
            return new a(r6.c.c(this.f5681m));
        }
        if (i11 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i11 == 1) {
            return new AccelerateInterpolator();
        }
        if (i11 == 2) {
            return new DecelerateInterpolator();
        }
        if (i11 == 4) {
            return new BounceInterpolator();
        }
        if (i11 == 5) {
            return new OvershootInterpolator();
        }
        if (i11 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int g() {
        return this.f5688t;
    }

    public int h() {
        return this.f5689u;
    }

    public int i() {
        return this.f5670b;
    }

    boolean j(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f5678j == -1 && this.f5679k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f5678j) {
            return true;
        }
        return this.f5679k != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).f5728c0) != null && str.matches(this.f5679k);
    }

    boolean l(int i11) {
        int i12 = this.f5670b;
        return i12 == 1 ? i11 == 0 : i12 == 2 ? i11 == 1 : i12 == 3 && i11 == 0;
    }

    public String toString() {
        return "ViewTransition(" + androidx.constraintlayout.motion.widget.a.c(this.f5683o, this.f5669a) + ")";
    }
}
