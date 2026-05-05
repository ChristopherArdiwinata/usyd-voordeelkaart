package r6;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: KeyCycleOscillator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r6.b f64621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f64622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f64623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64624d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f64625e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f64626f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<c> f64627g = new ArrayList<>();

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f64645a, cVar2.f64645a);
        }
    }

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f64630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f64631c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f64632d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f64633e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float[] f64634f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double[] f64635g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f64636h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f64637i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float[] f64638j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float[] f64639k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f64640l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        r6.b f64641m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double[] f64642n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double[] f64643o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f64644p;

        b(int i11, String str, int i12, int i13) {
            h hVar = new h();
            this.f64630b = hVar;
            this.f64631c = 0;
            this.f64632d = 1;
            this.f64633e = 2;
            this.f64640l = i11;
            this.f64629a = i12;
            hVar.e(i11, str);
            this.f64634f = new float[i13];
            this.f64635g = new double[i13];
            this.f64636h = new float[i13];
            this.f64637i = new float[i13];
            this.f64638j = new float[i13];
            this.f64639k = new float[i13];
        }

        public double a(float f11) {
            r6.b bVar = this.f64641m;
            if (bVar != null) {
                bVar.d(f11, this.f64642n);
            } else {
                double[] dArr = this.f64642n;
                dArr[0] = this.f64637i[0];
                dArr[1] = this.f64638j[0];
                dArr[2] = this.f64634f[0];
            }
            double[] dArr2 = this.f64642n;
            return dArr2[0] + (this.f64630b.c(f11, dArr2[1]) * this.f64642n[2]);
        }

        public void b(int i11, int i12, float f11, float f12, float f13, float f14) {
            this.f64635g[i11] = ((double) i12) / 100.0d;
            this.f64636h[i11] = f11;
            this.f64637i[i11] = f12;
            this.f64638j[i11] = f13;
            this.f64634f[i11] = f14;
        }

        public void c(float f11) {
            this.f64644p = f11;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f64635g.length, 3);
            float[] fArr = this.f64634f;
            this.f64642n = new double[fArr.length + 2];
            this.f64643o = new double[fArr.length + 2];
            if (this.f64635g[0] > 0.0d) {
                this.f64630b.a(0.0d, this.f64636h[0]);
            }
            double[] dArr2 = this.f64635g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f64630b.a(1.0d, this.f64636h[length]);
            }
            for (int i11 = 0; i11 < dArr.length; i11++) {
                double[] dArr3 = dArr[i11];
                dArr3[0] = this.f64637i[i11];
                dArr3[1] = this.f64638j[i11];
                dArr3[2] = this.f64634f[i11];
                this.f64630b.a(this.f64635g[i11], this.f64636h[i11]);
            }
            this.f64630b.d();
            double[] dArr4 = this.f64635g;
            if (dArr4.length > 1) {
                this.f64641m = r6.b.a(0, dArr4, dArr);
            } else {
                this.f64641m = null;
            }
        }
    }

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f64646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f64647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f64648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f64649e;

        c(int i11, float f11, float f12, float f13, float f14) {
            this.f64645a = i11;
            this.f64646b = f14;
            this.f64647c = f12;
            this.f64648d = f11;
            this.f64649e = f13;
        }
    }

    public float a(float f11) {
        return (float) this.f64622b.a(f11);
    }

    public void c(int i11, int i12, String str, int i13, float f11, float f12, float f13, float f14) {
        this.f64627g.add(new c(i11, f11, f12, f13, f14));
        if (i13 != -1) {
            this.f64626f = i13;
        }
        this.f64624d = i12;
        this.f64625e = str;
    }

    public void d(int i11, int i12, String str, int i13, float f11, float f12, float f13, float f14, Object obj) {
        this.f64627g.add(new c(i11, f11, f12, f13, f14));
        if (i13 != -1) {
            this.f64626f = i13;
        }
        this.f64624d = i12;
        b(obj);
        this.f64625e = str;
    }

    public void e(String str) {
        this.f64623c = str;
    }

    public void f(float f11) {
        int size = this.f64627g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f64627g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f64622b = new b(this.f64624d, this.f64625e, this.f64626f, size);
        int i11 = 0;
        for (c cVar : this.f64627g) {
            float f12 = cVar.f64648d;
            dArr[i11] = ((double) f12) * 0.01d;
            double[] dArr3 = dArr2[i11];
            float f13 = cVar.f64646b;
            dArr3[0] = f13;
            float f14 = cVar.f64647c;
            dArr3[1] = f14;
            float f15 = cVar.f64649e;
            dArr3[2] = f15;
            this.f64622b.b(i11, cVar.f64645a, f12, f14, f15, f13);
            i11++;
        }
        this.f64622b.c(f11);
        this.f64621a = r6.b.a(0, dArr, dArr2);
    }

    public boolean g() {
        return this.f64626f == 1;
    }

    public String toString() {
        String str = this.f64623c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<c> it = this.f64627g.iterator();
        while (it.hasNext()) {
            str = str + "[" + it.next().f64645a + " , " + decimalFormat.format(r3.f64646b) + "] ";
        }
        return str;
    }

    protected void b(Object obj) {
    }
}
