package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f5814i = {0, 4, 8};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SparseIntArray f5815j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static SparseIntArray f5816k = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5819c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f5820d = new String[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5821e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.a> f5822f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5823g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashMap<Integer, a> f5824h = new HashMap<>();

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f5826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0065d f5827c = new C0065d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f5828d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f5829e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f5830f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f5831g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0064a f5832h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintSet.java */
        static class C0064a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f5833a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f5834b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f5835c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f5836d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f5837e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f5838f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f5839g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f5840h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f5841i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f5842j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f5843k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f5844l = 0;

            C0064a() {
            }

            void a(int i11, float f11) {
                int i12 = this.f5838f;
                int[] iArr = this.f5836d;
                if (i12 >= iArr.length) {
                    this.f5836d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f5837e;
                    this.f5837e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f5836d;
                int i13 = this.f5838f;
                iArr2[i13] = i11;
                float[] fArr2 = this.f5837e;
                this.f5838f = i13 + 1;
                fArr2[i13] = f11;
            }

            void b(int i11, int i12) {
                int i13 = this.f5835c;
                int[] iArr = this.f5833a;
                if (i13 >= iArr.length) {
                    this.f5833a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f5834b;
                    this.f5834b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f5833a;
                int i14 = this.f5835c;
                iArr3[i14] = i11;
                int[] iArr4 = this.f5834b;
                this.f5835c = i14 + 1;
                iArr4[i14] = i12;
            }

            void c(int i11, String str) {
                int i12 = this.f5841i;
                int[] iArr = this.f5839g;
                if (i12 >= iArr.length) {
                    this.f5839g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f5840h;
                    this.f5840h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f5839g;
                int i13 = this.f5841i;
                iArr2[i13] = i11;
                String[] strArr2 = this.f5840h;
                this.f5841i = i13 + 1;
                strArr2[i13] = str;
            }

            void d(int i11, boolean z11) {
                int i12 = this.f5844l;
                int[] iArr = this.f5842j;
                if (i12 >= iArr.length) {
                    this.f5842j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f5843k;
                    this.f5843k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f5842j;
                int i13 = this.f5844l;
                iArr2[i13] = i11;
                boolean[] zArr2 = this.f5843k;
                this.f5844l = i13 + 1;
                zArr2[i13] = z11;
            }

            void e(a aVar) {
                for (int i11 = 0; i11 < this.f5835c; i11++) {
                    d.N(aVar, this.f5833a[i11], this.f5834b[i11]);
                }
                for (int i12 = 0; i12 < this.f5838f; i12++) {
                    d.M(aVar, this.f5836d[i12], this.f5837e[i12]);
                }
                for (int i13 = 0; i13 < this.f5841i; i13++) {
                    d.O(aVar, this.f5839g[i13], this.f5840h[i13]);
                }
                for (int i14 = 0; i14 < this.f5844l; i14++) {
                    d.P(aVar, this.f5842j[i14], this.f5843k[i14]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i11, ConstraintLayout.b bVar) {
            this.f5825a = i11;
            b bVar2 = this.f5829e;
            bVar2.f5864j = bVar.f5731e;
            bVar2.f5866k = bVar.f5733f;
            bVar2.f5868l = bVar.f5735g;
            bVar2.f5870m = bVar.f5737h;
            bVar2.f5872n = bVar.f5739i;
            bVar2.f5874o = bVar.f5741j;
            bVar2.f5876p = bVar.f5743k;
            bVar2.f5878q = bVar.f5745l;
            bVar2.f5880r = bVar.f5747m;
            bVar2.f5881s = bVar.f5749n;
            bVar2.f5882t = bVar.f5751o;
            bVar2.f5883u = bVar.f5759s;
            bVar2.f5884v = bVar.f5761t;
            bVar2.f5885w = bVar.f5763u;
            bVar2.f5886x = bVar.f5765v;
            bVar2.f5887y = bVar.G;
            bVar2.f5888z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f5753p;
            bVar2.C = bVar.f5755q;
            bVar2.D = bVar.f5757r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f5860h = bVar.f5727c;
            bVar2.f5856f = bVar.f5723a;
            bVar2.f5858g = bVar.f5725b;
            bVar2.f5852d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f5854e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f5873n0 = bVar.f5724a0;
            bVar2.f5875o0 = bVar.f5726b0;
            bVar2.Z = bVar.P;
            bVar2.f5847a0 = bVar.Q;
            bVar2.f5849b0 = bVar.T;
            bVar2.f5851c0 = bVar.U;
            bVar2.f5853d0 = bVar.R;
            bVar2.f5855e0 = bVar.S;
            bVar2.f5857f0 = bVar.V;
            bVar2.f5859g0 = bVar.W;
            bVar2.f5871m0 = bVar.f5728c0;
            bVar2.P = bVar.f5769x;
            bVar2.R = bVar.f5771z;
            bVar2.O = bVar.f5767w;
            bVar2.Q = bVar.f5770y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f5879q0 = bVar.f5730d0;
            bVar2.L = bVar.getMarginEnd();
            this.f5829e.M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i11, e.a aVar) {
            g(i11, aVar);
            this.f5827c.f5907d = aVar.f5925x0;
            e eVar = this.f5830f;
            eVar.f5911b = aVar.A0;
            eVar.f5912c = aVar.B0;
            eVar.f5913d = aVar.C0;
            eVar.f5914e = aVar.D0;
            eVar.f5915f = aVar.E0;
            eVar.f5916g = aVar.F0;
            eVar.f5917h = aVar.G0;
            eVar.f5919j = aVar.H0;
            eVar.f5920k = aVar.I0;
            eVar.f5921l = aVar.J0;
            eVar.f5923n = aVar.f5927z0;
            eVar.f5922m = aVar.f5926y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(androidx.constraintlayout.widget.b bVar, int i11, e.a aVar) {
            h(i11, aVar);
            if (bVar instanceof Barrier) {
                b bVar2 = this.f5829e;
                bVar2.f5865j0 = 1;
                Barrier barrier = (Barrier) bVar;
                bVar2.f5861h0 = barrier.getType();
                this.f5829e.f5867k0 = barrier.getReferencedIds();
                this.f5829e.f5863i0 = barrier.getMargin();
            }
        }

        public void d(a aVar) {
            C0064a c0064a = this.f5832h;
            if (c0064a != null) {
                c0064a.e(aVar);
            }
        }

        public void e(ConstraintLayout.b bVar) {
            b bVar2 = this.f5829e;
            bVar.f5731e = bVar2.f5864j;
            bVar.f5733f = bVar2.f5866k;
            bVar.f5735g = bVar2.f5868l;
            bVar.f5737h = bVar2.f5870m;
            bVar.f5739i = bVar2.f5872n;
            bVar.f5741j = bVar2.f5874o;
            bVar.f5743k = bVar2.f5876p;
            bVar.f5745l = bVar2.f5878q;
            bVar.f5747m = bVar2.f5880r;
            bVar.f5749n = bVar2.f5881s;
            bVar.f5751o = bVar2.f5882t;
            bVar.f5759s = bVar2.f5883u;
            bVar.f5761t = bVar2.f5884v;
            bVar.f5763u = bVar2.f5885w;
            bVar.f5765v = bVar2.f5886x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f5769x = bVar2.P;
            bVar.f5771z = bVar2.R;
            bVar.G = bVar2.f5887y;
            bVar.H = bVar2.f5888z;
            bVar.f5753p = bVar2.B;
            bVar.f5755q = bVar2.C;
            bVar.f5757r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f5724a0 = bVar2.f5873n0;
            bVar.f5726b0 = bVar2.f5875o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f5847a0;
            bVar.T = bVar2.f5849b0;
            bVar.U = bVar2.f5851c0;
            bVar.R = bVar2.f5853d0;
            bVar.S = bVar2.f5855e0;
            bVar.V = bVar2.f5857f0;
            bVar.W = bVar2.f5859g0;
            bVar.Z = bVar2.G;
            bVar.f5727c = bVar2.f5860h;
            bVar.f5723a = bVar2.f5856f;
            bVar.f5725b = bVar2.f5858g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f5852d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f5854e;
            String str = bVar2.f5871m0;
            if (str != null) {
                bVar.f5728c0 = str;
            }
            bVar.f5730d0 = bVar2.f5879q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f5829e.L);
            bVar.b();
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f5829e.a(this.f5829e);
            aVar.f5828d.a(this.f5828d);
            aVar.f5827c.a(this.f5827c);
            aVar.f5830f.a(this.f5830f);
            aVar.f5825a = this.f5825a;
            aVar.f5832h = this.f5832h;
            return aVar;
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f5845r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5852d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5854e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f5867k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f5869l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f5871m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5846a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5848b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5850c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5856f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5858g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f5860h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f5862i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f5864j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f5866k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f5868l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f5870m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f5872n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f5874o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f5876p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f5878q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f5880r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f5881s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f5882t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f5883u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f5884v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f5885w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f5886x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f5887y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f5888z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f5847a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f5849b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f5851c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f5853d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f5855e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f5857f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f5859g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f5861h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f5863i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f5865j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f5873n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f5875o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f5877p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f5879q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5845r0 = sparseIntArray;
            sparseIntArray.append(j.f6175v7, 24);
            f5845r0.append(j.f6186w7, 25);
            f5845r0.append(j.f6208y7, 28);
            f5845r0.append(j.f6219z7, 29);
            f5845r0.append(j.E7, 35);
            f5845r0.append(j.D7, 34);
            f5845r0.append(j.f5988e7, 4);
            f5845r0.append(j.f5977d7, 3);
            f5845r0.append(j.f5954b7, 1);
            f5845r0.append(j.M7, 6);
            f5845r0.append(j.N7, 7);
            f5845r0.append(j.f6065l7, 17);
            f5845r0.append(j.f6076m7, 18);
            f5845r0.append(j.f6087n7, 19);
            SparseIntArray sparseIntArray2 = f5845r0;
            int i11 = j.X6;
            sparseIntArray2.append(i11, 90);
            f5845r0.append(j.J6, 26);
            f5845r0.append(j.A7, 31);
            f5845r0.append(j.B7, 32);
            f5845r0.append(j.f6054k7, 10);
            f5845r0.append(j.f6043j7, 9);
            f5845r0.append(j.Q7, 13);
            f5845r0.append(j.T7, 16);
            f5845r0.append(j.R7, 14);
            f5845r0.append(j.O7, 11);
            f5845r0.append(j.S7, 15);
            f5845r0.append(j.P7, 12);
            f5845r0.append(j.H7, 38);
            f5845r0.append(j.f6153t7, 37);
            f5845r0.append(j.f6142s7, 39);
            f5845r0.append(j.G7, 40);
            f5845r0.append(j.f6131r7, 20);
            f5845r0.append(j.F7, 36);
            f5845r0.append(j.f6032i7, 5);
            f5845r0.append(j.f6164u7, 91);
            f5845r0.append(j.C7, 91);
            f5845r0.append(j.f6197x7, 91);
            f5845r0.append(j.f5966c7, 91);
            f5845r0.append(j.f5942a7, 91);
            f5845r0.append(j.M6, 23);
            f5845r0.append(j.O6, 27);
            f5845r0.append(j.Q6, 30);
            f5845r0.append(j.R6, 8);
            f5845r0.append(j.N6, 33);
            f5845r0.append(j.P6, 2);
            f5845r0.append(j.K6, 22);
            f5845r0.append(j.L6, 21);
            SparseIntArray sparseIntArray3 = f5845r0;
            int i12 = j.I7;
            sparseIntArray3.append(i12, 41);
            SparseIntArray sparseIntArray4 = f5845r0;
            int i13 = j.f6098o7;
            sparseIntArray4.append(i13, 42);
            f5845r0.append(j.Z6, 87);
            f5845r0.append(j.Y6, 88);
            f5845r0.append(j.U7, 76);
            f5845r0.append(j.f5999f7, 61);
            f5845r0.append(j.f6021h7, 62);
            f5845r0.append(j.f6010g7, 63);
            f5845r0.append(j.L7, 69);
            f5845r0.append(j.f6120q7, 70);
            f5845r0.append(j.V6, 71);
            f5845r0.append(j.T6, 72);
            f5845r0.append(j.U6, 73);
            f5845r0.append(j.W6, 74);
            f5845r0.append(j.S6, 75);
            SparseIntArray sparseIntArray5 = f5845r0;
            int i14 = j.J7;
            sparseIntArray5.append(i14, 84);
            f5845r0.append(j.K7, 86);
            f5845r0.append(i14, 83);
            f5845r0.append(j.f6109p7, 85);
            f5845r0.append(i12, 87);
            f5845r0.append(i13, 88);
            f5845r0.append(j.f6137s2, 89);
            f5845r0.append(i11, 90);
        }

        public void a(b bVar) {
            this.f5846a = bVar.f5846a;
            this.f5852d = bVar.f5852d;
            this.f5848b = bVar.f5848b;
            this.f5854e = bVar.f5854e;
            this.f5856f = bVar.f5856f;
            this.f5858g = bVar.f5858g;
            this.f5860h = bVar.f5860h;
            this.f5862i = bVar.f5862i;
            this.f5864j = bVar.f5864j;
            this.f5866k = bVar.f5866k;
            this.f5868l = bVar.f5868l;
            this.f5870m = bVar.f5870m;
            this.f5872n = bVar.f5872n;
            this.f5874o = bVar.f5874o;
            this.f5876p = bVar.f5876p;
            this.f5878q = bVar.f5878q;
            this.f5880r = bVar.f5880r;
            this.f5881s = bVar.f5881s;
            this.f5882t = bVar.f5882t;
            this.f5883u = bVar.f5883u;
            this.f5884v = bVar.f5884v;
            this.f5885w = bVar.f5885w;
            this.f5886x = bVar.f5886x;
            this.f5887y = bVar.f5887y;
            this.f5888z = bVar.f5888z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f5847a0 = bVar.f5847a0;
            this.f5849b0 = bVar.f5849b0;
            this.f5851c0 = bVar.f5851c0;
            this.f5853d0 = bVar.f5853d0;
            this.f5855e0 = bVar.f5855e0;
            this.f5857f0 = bVar.f5857f0;
            this.f5859g0 = bVar.f5859g0;
            this.f5861h0 = bVar.f5861h0;
            this.f5863i0 = bVar.f5863i0;
            this.f5865j0 = bVar.f5865j0;
            this.f5871m0 = bVar.f5871m0;
            int[] iArr = bVar.f5867k0;
            if (iArr == null || bVar.f5869l0 != null) {
                this.f5867k0 = null;
            } else {
                this.f5867k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f5869l0 = bVar.f5869l0;
            this.f5873n0 = bVar.f5873n0;
            this.f5875o0 = bVar.f5875o0;
            this.f5877p0 = bVar.f5877p0;
            this.f5879q0 = bVar.f5879q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.I6);
            this.f5848b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = f5845r0.get(index);
                switch (i12) {
                    case 1:
                        this.f5880r = d.E(typedArrayObtainStyledAttributes, index, this.f5880r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f5878q = d.E(typedArrayObtainStyledAttributes, index, this.f5878q);
                        break;
                    case 4:
                        this.f5876p = d.E(typedArrayObtainStyledAttributes, index, this.f5876p);
                        break;
                    case 5:
                        this.A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.f5886x = d.E(typedArrayObtainStyledAttributes, index, this.f5886x);
                        break;
                    case 10:
                        this.f5885w = d.E(typedArrayObtainStyledAttributes, index, this.f5885w);
                        break;
                    case 11:
                        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f5856f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5856f);
                        break;
                    case 18:
                        this.f5858g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5858g);
                        break;
                    case 19:
                        this.f5860h = typedArrayObtainStyledAttributes.getFloat(index, this.f5860h);
                        break;
                    case 20:
                        this.f5887y = typedArrayObtainStyledAttributes.getFloat(index, this.f5887y);
                        break;
                    case 21:
                        this.f5854e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f5854e);
                        break;
                    case 22:
                        this.f5852d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f5852d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f5864j = d.E(typedArrayObtainStyledAttributes, index, this.f5864j);
                        break;
                    case 25:
                        this.f5866k = d.E(typedArrayObtainStyledAttributes, index, this.f5866k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f5868l = d.E(typedArrayObtainStyledAttributes, index, this.f5868l);
                        break;
                    case 29:
                        this.f5870m = d.E(typedArrayObtainStyledAttributes, index, this.f5870m);
                        break;
                    case 30:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f5883u = d.E(typedArrayObtainStyledAttributes, index, this.f5883u);
                        break;
                    case 32:
                        this.f5884v = d.E(typedArrayObtainStyledAttributes, index, this.f5884v);
                        break;
                    case 33:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f5874o = d.E(typedArrayObtainStyledAttributes, index, this.f5874o);
                        break;
                    case 35:
                        this.f5872n = d.E(typedArrayObtainStyledAttributes, index, this.f5872n);
                        break;
                    case 36:
                        this.f5888z = typedArrayObtainStyledAttributes.getFloat(index, this.f5888z);
                        break;
                    case 37:
                        this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        d.F(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                        d.F(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i12) {
                            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                                this.B = d.E(typedArrayObtainStyledAttributes, index, this.B);
                                break;
                            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i12) {
                                    case R.styleable.AppCompatTheme_editTextColor /* 69 */:
                                        this.f5857f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f5859g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case R.styleable.AppCompatTheme_imageButtonStyle /* 72 */:
                                        this.f5861h0 = typedArrayObtainStyledAttributes.getInt(index, this.f5861h0);
                                        break;
                                    case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 73 */:
                                        this.f5863i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5863i0);
                                        break;
                                    case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 74 */:
                                        this.f5869l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                                        this.f5877p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f5877p0);
                                        break;
                                    case 76:
                                        this.f5879q0 = typedArrayObtainStyledAttributes.getInt(index, this.f5879q0);
                                        break;
                                    case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                                        this.f5881s = d.E(typedArrayObtainStyledAttributes, index, this.f5881s);
                                        break;
                                    case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                                        this.f5882t = d.E(typedArrayObtainStyledAttributes, index, this.f5882t);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                                        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemHeightLarge /* 80 */:
                                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                                        this.f5847a0 = typedArrayObtainStyledAttributes.getInt(index, this.f5847a0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                                        this.f5851c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5851c0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                                        this.f5849b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5849b0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                                        this.f5855e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5855e0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                                        this.f5853d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5853d0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                                        this.f5873n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f5873n0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                                        this.f5875o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f5875o0);
                                        break;
                                    case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                                        this.f5871m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                                        this.f5862i = typedArrayObtainStyledAttributes.getBoolean(index, this.f5862i);
                                        break;
                                    case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5845r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f5845r0.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class c {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f5889o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5890a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5891b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5892c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f5893d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5894e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5895f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f5896g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f5897h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f5898i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f5899j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f5900k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f5901l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f5902m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f5903n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5889o = sparseIntArray;
            sparseIntArray.append(j.f5943a8, 1);
            f5889o.append(j.f5967c8, 2);
            f5889o.append(j.f6011g8, 3);
            f5889o.append(j.Z7, 4);
            f5889o.append(j.Y7, 5);
            f5889o.append(j.X7, 6);
            f5889o.append(j.f5955b8, 7);
            f5889o.append(j.f6000f8, 8);
            f5889o.append(j.f5989e8, 9);
            f5889o.append(j.f5978d8, 10);
        }

        public void a(c cVar) {
            this.f5890a = cVar.f5890a;
            this.f5891b = cVar.f5891b;
            this.f5893d = cVar.f5893d;
            this.f5894e = cVar.f5894e;
            this.f5895f = cVar.f5895f;
            this.f5898i = cVar.f5898i;
            this.f5896g = cVar.f5896g;
            this.f5897h = cVar.f5897h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.W7);
            this.f5890a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                switch (f5889o.get(index)) {
                    case 1:
                        this.f5898i = typedArrayObtainStyledAttributes.getFloat(index, this.f5898i);
                        break;
                    case 2:
                        this.f5894e = typedArrayObtainStyledAttributes.getInt(index, this.f5894e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f5893d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f5893d = r6.c.f64612c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f5895f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f5891b = d.E(typedArrayObtainStyledAttributes, index, this.f5891b);
                        break;
                    case 6:
                        this.f5892c = typedArrayObtainStyledAttributes.getInteger(index, this.f5892c);
                        break;
                    case 7:
                        this.f5896g = typedArrayObtainStyledAttributes.getFloat(index, this.f5896g);
                        break;
                    case 8:
                        this.f5900k = typedArrayObtainStyledAttributes.getInteger(index, this.f5900k);
                        break;
                    case 9:
                        this.f5899j = typedArrayObtainStyledAttributes.getFloat(index, this.f5899j);
                        break;
                    case 10:
                        int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i12 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f5903n = resourceId;
                            if (resourceId != -1) {
                                this.f5902m = -2;
                            }
                        } else if (i12 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f5901l = string;
                            if (string.indexOf("/") > 0) {
                                this.f5903n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f5902m = -2;
                            } else {
                                this.f5902m = -1;
                            }
                        } else {
                            this.f5902m = typedArrayObtainStyledAttributes.getInteger(index, this.f5903n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class C0065d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5904a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5905b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5906c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f5907d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f5908e = Float.NaN;

        public void a(C0065d c0065d) {
            this.f5904a = c0065d.f5904a;
            this.f5905b = c0065d.f5905b;
            this.f5907d = c0065d.f5907d;
            this.f5908e = c0065d.f5908e;
            this.f5906c = c0065d.f5906c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.U8);
            this.f5904a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.W8) {
                    this.f5907d = typedArrayObtainStyledAttributes.getFloat(index, this.f5907d);
                } else if (index == j.V8) {
                    this.f5905b = typedArrayObtainStyledAttributes.getInt(index, this.f5905b);
                    this.f5905b = d.f5814i[this.f5905b];
                } else if (index == j.Y8) {
                    this.f5906c = typedArrayObtainStyledAttributes.getInt(index, this.f5906c);
                } else if (index == j.X8) {
                    this.f5908e = typedArrayObtainStyledAttributes.getFloat(index, this.f5908e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f5909o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5910a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f5911b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5912c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f5913d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f5914e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f5915f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f5916g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f5917h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f5918i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f5919j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f5920k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f5921l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f5922m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f5923n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5909o = sparseIntArray;
            sparseIntArray.append(j.f6078m9, 1);
            f5909o.append(j.f6089n9, 2);
            f5909o.append(j.f6100o9, 3);
            f5909o.append(j.f6056k9, 4);
            f5909o.append(j.f6067l9, 5);
            f5909o.append(j.f6012g9, 6);
            f5909o.append(j.f6023h9, 7);
            f5909o.append(j.f6034i9, 8);
            f5909o.append(j.f6045j9, 9);
            f5909o.append(j.f6111p9, 10);
            f5909o.append(j.f6122q9, 11);
            f5909o.append(j.f6133r9, 12);
        }

        public void a(e eVar) {
            this.f5910a = eVar.f5910a;
            this.f5911b = eVar.f5911b;
            this.f5912c = eVar.f5912c;
            this.f5913d = eVar.f5913d;
            this.f5914e = eVar.f5914e;
            this.f5915f = eVar.f5915f;
            this.f5916g = eVar.f5916g;
            this.f5917h = eVar.f5917h;
            this.f5918i = eVar.f5918i;
            this.f5919j = eVar.f5919j;
            this.f5920k = eVar.f5920k;
            this.f5921l = eVar.f5921l;
            this.f5922m = eVar.f5922m;
            this.f5923n = eVar.f5923n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f6001f9);
            this.f5910a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                switch (f5909o.get(index)) {
                    case 1:
                        this.f5911b = typedArrayObtainStyledAttributes.getFloat(index, this.f5911b);
                        break;
                    case 2:
                        this.f5912c = typedArrayObtainStyledAttributes.getFloat(index, this.f5912c);
                        break;
                    case 3:
                        this.f5913d = typedArrayObtainStyledAttributes.getFloat(index, this.f5913d);
                        break;
                    case 4:
                        this.f5914e = typedArrayObtainStyledAttributes.getFloat(index, this.f5914e);
                        break;
                    case 5:
                        this.f5915f = typedArrayObtainStyledAttributes.getFloat(index, this.f5915f);
                        break;
                    case 6:
                        this.f5916g = typedArrayObtainStyledAttributes.getDimension(index, this.f5916g);
                        break;
                    case 7:
                        this.f5917h = typedArrayObtainStyledAttributes.getDimension(index, this.f5917h);
                        break;
                    case 8:
                        this.f5919j = typedArrayObtainStyledAttributes.getDimension(index, this.f5919j);
                        break;
                    case 9:
                        this.f5920k = typedArrayObtainStyledAttributes.getDimension(index, this.f5920k);
                        break;
                    case 10:
                        this.f5921l = typedArrayObtainStyledAttributes.getDimension(index, this.f5921l);
                        break;
                    case 11:
                        this.f5922m = true;
                        this.f5923n = typedArrayObtainStyledAttributes.getDimension(index, this.f5923n);
                        break;
                    case 12:
                        this.f5918i = d.E(typedArrayObtainStyledAttributes, index, this.f5918i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f5815j.append(j.f6025i0, 25);
        f5815j.append(j.f6036j0, 26);
        f5815j.append(j.f6058l0, 29);
        f5815j.append(j.f6069m0, 30);
        f5815j.append(j.f6135s0, 36);
        f5815j.append(j.f6124r0, 35);
        f5815j.append(j.P, 4);
        f5815j.append(j.O, 3);
        f5815j.append(j.K, 1);
        f5815j.append(j.M, 91);
        f5815j.append(j.L, 92);
        f5815j.append(j.B0, 6);
        f5815j.append(j.C0, 7);
        f5815j.append(j.W, 17);
        f5815j.append(j.X, 18);
        f5815j.append(j.Y, 19);
        f5815j.append(j.G, 99);
        f5815j.append(j.f5958c, 27);
        f5815j.append(j.f6080n0, 32);
        f5815j.append(j.f6091o0, 33);
        f5815j.append(j.V, 10);
        f5815j.append(j.U, 9);
        f5815j.append(j.F0, 13);
        f5815j.append(j.I0, 16);
        f5815j.append(j.G0, 14);
        f5815j.append(j.D0, 11);
        f5815j.append(j.H0, 15);
        f5815j.append(j.E0, 12);
        f5815j.append(j.f6168v0, 40);
        f5815j.append(j.f6003g0, 39);
        f5815j.append(j.f5992f0, 41);
        f5815j.append(j.f6157u0, 42);
        f5815j.append(j.f5981e0, 20);
        f5815j.append(j.f6146t0, 37);
        f5815j.append(j.T, 5);
        f5815j.append(j.f6014h0, 87);
        f5815j.append(j.f6113q0, 87);
        f5815j.append(j.f6047k0, 87);
        f5815j.append(j.N, 87);
        f5815j.append(j.J, 87);
        f5815j.append(j.f6013h, 24);
        f5815j.append(j.f6035j, 28);
        f5815j.append(j.f6167v, 31);
        f5815j.append(j.f6178w, 8);
        f5815j.append(j.f6024i, 34);
        f5815j.append(j.f6046k, 2);
        f5815j.append(j.f5991f, 23);
        f5815j.append(j.f6002g, 21);
        f5815j.append(j.f6179w0, 95);
        f5815j.append(j.Z, 96);
        f5815j.append(j.f5980e, 22);
        f5815j.append(j.f6057l, 43);
        f5815j.append(j.f6200y, 44);
        f5815j.append(j.f6145t, 45);
        f5815j.append(j.f6156u, 46);
        f5815j.append(j.f6134s, 60);
        f5815j.append(j.f6112q, 47);
        f5815j.append(j.f6123r, 48);
        f5815j.append(j.f6068m, 49);
        f5815j.append(j.f6079n, 50);
        f5815j.append(j.f6090o, 51);
        f5815j.append(j.f6101p, 52);
        f5815j.append(j.f6189x, 53);
        f5815j.append(j.f6190x0, 54);
        f5815j.append(j.f5935a0, 55);
        f5815j.append(j.f6201y0, 56);
        f5815j.append(j.f5947b0, 57);
        f5815j.append(j.f6212z0, 58);
        f5815j.append(j.f5959c0, 59);
        f5815j.append(j.Q, 61);
        f5815j.append(j.S, 62);
        f5815j.append(j.R, 63);
        f5815j.append(j.f6211z, 64);
        f5815j.append(j.S0, 65);
        f5815j.append(j.F, 66);
        f5815j.append(j.T0, 67);
        f5815j.append(j.L0, 79);
        f5815j.append(j.f5969d, 38);
        f5815j.append(j.K0, 68);
        f5815j.append(j.A0, 69);
        f5815j.append(j.f5970d0, 70);
        f5815j.append(j.J0, 97);
        f5815j.append(j.D, 71);
        f5815j.append(j.B, 72);
        f5815j.append(j.C, 73);
        f5815j.append(j.E, 74);
        f5815j.append(j.A, 75);
        f5815j.append(j.M0, 76);
        f5815j.append(j.f6102p0, 77);
        f5815j.append(j.U0, 78);
        f5815j.append(j.I, 80);
        f5815j.append(j.H, 81);
        f5815j.append(j.N0, 82);
        f5815j.append(j.R0, 83);
        f5815j.append(j.Q0, 84);
        f5815j.append(j.P0, 85);
        f5815j.append(j.O0, 86);
        SparseIntArray sparseIntArray = f5816k;
        int i11 = j.f5939a4;
        sparseIntArray.append(i11, 6);
        f5816k.append(i11, 7);
        f5816k.append(j.V2, 27);
        f5816k.append(j.f5974d4, 13);
        f5816k.append(j.f6007g4, 16);
        f5816k.append(j.f5985e4, 14);
        f5816k.append(j.f5951b4, 11);
        f5816k.append(j.f5996f4, 15);
        f5816k.append(j.f5963c4, 12);
        f5816k.append(j.U3, 40);
        f5816k.append(j.N3, 39);
        f5816k.append(j.M3, 41);
        f5816k.append(j.T3, 42);
        f5816k.append(j.L3, 20);
        f5816k.append(j.S3, 37);
        f5816k.append(j.F3, 5);
        f5816k.append(j.O3, 87);
        f5816k.append(j.R3, 87);
        f5816k.append(j.P3, 87);
        f5816k.append(j.C3, 87);
        f5816k.append(j.B3, 87);
        f5816k.append(j.f5938a3, 24);
        f5816k.append(j.f5962c3, 28);
        f5816k.append(j.f6094o3, 31);
        f5816k.append(j.f6105p3, 8);
        f5816k.append(j.f5950b3, 34);
        f5816k.append(j.f5973d3, 2);
        f5816k.append(j.Y2, 23);
        f5816k.append(j.Z2, 21);
        f5816k.append(j.V3, 95);
        f5816k.append(j.G3, 96);
        f5816k.append(j.X2, 22);
        f5816k.append(j.f5984e3, 43);
        f5816k.append(j.f6127r3, 44);
        f5816k.append(j.f6072m3, 45);
        f5816k.append(j.f6083n3, 46);
        f5816k.append(j.f6061l3, 60);
        f5816k.append(j.f6039j3, 47);
        f5816k.append(j.f6050k3, 48);
        f5816k.append(j.f5995f3, 49);
        f5816k.append(j.f6006g3, 50);
        f5816k.append(j.f6017h3, 51);
        f5816k.append(j.f6028i3, 52);
        f5816k.append(j.f6116q3, 53);
        f5816k.append(j.W3, 54);
        f5816k.append(j.H3, 55);
        f5816k.append(j.X3, 56);
        f5816k.append(j.I3, 57);
        f5816k.append(j.Y3, 58);
        f5816k.append(j.J3, 59);
        f5816k.append(j.E3, 62);
        f5816k.append(j.D3, 63);
        f5816k.append(j.f6138s3, 64);
        f5816k.append(j.f6128r4, 65);
        f5816k.append(j.f6204y3, 66);
        f5816k.append(j.f6139s4, 67);
        f5816k.append(j.f6040j4, 79);
        f5816k.append(j.W2, 38);
        f5816k.append(j.f6051k4, 98);
        f5816k.append(j.f6029i4, 68);
        f5816k.append(j.Z3, 69);
        f5816k.append(j.K3, 70);
        f5816k.append(j.f6182w3, 71);
        f5816k.append(j.f6160u3, 72);
        f5816k.append(j.f6171v3, 73);
        f5816k.append(j.f6193x3, 74);
        f5816k.append(j.f6149t3, 75);
        f5816k.append(j.f6062l4, 76);
        f5816k.append(j.Q3, 77);
        f5816k.append(j.f6150t4, 78);
        f5816k.append(j.A3, 80);
        f5816k.append(j.f6215z3, 81);
        f5816k.append(j.f6073m4, 82);
        f5816k.append(j.f6117q4, 83);
        f5816k.append(j.f6106p4, 84);
        f5816k.append(j.f6095o4, 85);
        f5816k.append(j.f6084n4, 86);
        f5816k.append(j.f6018h4, 97);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int E(TypedArray typedArray, int i11, int i12) {
        int resourceId = typedArray.getResourceId(i11, i12);
        return resourceId == -1 ? typedArray.getInt(i11, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void F(java.lang.Object r4, android.content.res.TypedArray r5, int r6, int r7) {
        /*
            if (r4 != 0) goto L4
            goto L71
        L4:
            android.util.TypedValue r0 = r5.peekValue(r6)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L72
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L2b
            int r5 = r5.getInt(r6, r2)
            r6 = -4
            r0 = -2
            if (r5 == r6) goto L27
            r6 = -3
            if (r5 == r6) goto L21
            if (r5 == r0) goto L23
            r6 = -1
            if (r5 == r6) goto L23
        L21:
            r5 = r2
            goto L30
        L23:
            r3 = r2
            r2 = r5
            r5 = r3
            goto L30
        L27:
            r2 = 1
            r5 = r2
            r2 = r0
            goto L30
        L2b:
            int r5 = r5.getDimensionPixelSize(r6, r2)
            goto L23
        L30:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r6 == 0) goto L42
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            if (r7 != 0) goto L3d
            r4.width = r2
            r4.f5724a0 = r5
            return
        L3d:
            r4.height = r2
            r4.f5726b0 = r5
            return
        L42:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.d.b
            if (r6 == 0) goto L54
            androidx.constraintlayout.widget.d$b r4 = (androidx.constraintlayout.widget.d.b) r4
            if (r7 != 0) goto L4f
            r4.f5852d = r2
            r4.f5873n0 = r5
            return
        L4f:
            r4.f5854e = r2
            r4.f5875o0 = r5
            return
        L54:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.d.a.C0064a
            if (r6 == 0) goto L71
            androidx.constraintlayout.widget.d$a$a r4 = (androidx.constraintlayout.widget.d.a.C0064a) r4
            if (r7 != 0) goto L67
            r6 = 23
            r4.b(r6, r2)
            r6 = 80
            r4.d(r6, r5)
            return
        L67:
            r6 = 21
            r4.b(r6, r2)
            r6 = 81
            r4.d(r6, r5)
        L71:
            return
        L72:
            java.lang.String r5 = r5.getString(r6)
            G(r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.d.F(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    static void G(Object obj, String str, int i11) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                    if (i11 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                    }
                    H(bVar, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0064a) {
                        ((a.C0064a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f11 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                        if (i11 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                            bVar2.L = f11;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                            bVar2.M = f11;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar3 = (b) obj;
                        if (i11 == 0) {
                            bVar3.f5852d = 0;
                            bVar3.W = f11;
                            return;
                        } else {
                            bVar3.f5854e = 0;
                            bVar3.V = f11;
                            return;
                        }
                    }
                    if (obj instanceof a.C0064a) {
                        a.C0064a c0064a = (a.C0064a) obj;
                        if (i11 == 0) {
                            c0064a.b(23, 0);
                            c0064a.a(39, f11);
                            return;
                        } else {
                            c0064a.b(21, 0);
                            c0064a.a(40, f11);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                        if (i11 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                            bVar4.V = fMax;
                            bVar4.P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                            bVar4.W = fMax;
                            bVar4.Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar5 = (b) obj;
                        if (i11 == 0) {
                            bVar5.f5852d = 0;
                            bVar5.f5857f0 = fMax;
                            bVar5.Z = 2;
                            return;
                        } else {
                            bVar5.f5854e = 0;
                            bVar5.f5859g0 = fMax;
                            bVar5.f5847a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0064a) {
                        a.C0064a c0064a2 = (a.C0064a) obj;
                        if (i11 == 0) {
                            c0064a2.b(23, 0);
                            c0064a2.b(54, 2);
                        } else {
                            c0064a2.b(21, 0);
                            c0064a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    static void H(ConstraintLayout.b bVar, String str) {
        float fAbs = Float.NaN;
        int i11 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i12 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i11 = 0;
                } else if (strSubstring.equalsIgnoreCase(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n)) {
                    i11 = 1;
                }
                i12 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i12);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i12, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f11 = Float.parseFloat(strSubstring3);
                        float f12 = Float.parseFloat(strSubstring4);
                        if (f11 > 0.0f && f12 > 0.0f) {
                            fAbs = i11 == 1 ? Math.abs(f12 / f11) : Math.abs(f11 / f12);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.I = str;
        bVar.J = fAbs;
        bVar.K = i11;
    }

    private void I(a aVar, TypedArray typedArray, boolean z11) {
        if (z11) {
            J(aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArray.getIndex(i11);
            if (index != j.f5969d && j.f6167v != index && j.f6178w != index) {
                aVar.f5828d.f5890a = true;
                aVar.f5829e.f5848b = true;
                aVar.f5827c.f5904a = true;
                aVar.f5830f.f5910a = true;
            }
            switch (f5815j.get(index)) {
                case 1:
                    b bVar = aVar.f5829e;
                    bVar.f5880r = E(typedArray, index, bVar.f5880r);
                    break;
                case 2:
                    b bVar2 = aVar.f5829e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f5829e;
                    bVar3.f5878q = E(typedArray, index, bVar3.f5878q);
                    break;
                case 4:
                    b bVar4 = aVar.f5829e;
                    bVar4.f5876p = E(typedArray, index, bVar4.f5876p);
                    break;
                case 5:
                    aVar.f5829e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f5829e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f5829e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f5829e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case 9:
                    b bVar8 = aVar.f5829e;
                    bVar8.f5886x = E(typedArray, index, bVar8.f5886x);
                    break;
                case 10:
                    b bVar9 = aVar.f5829e;
                    bVar9.f5885w = E(typedArray, index, bVar9.f5885w);
                    break;
                case 11:
                    b bVar10 = aVar.f5829e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f5829e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f5829e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f5829e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f5829e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f5829e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f5829e;
                    bVar16.f5856f = typedArray.getDimensionPixelOffset(index, bVar16.f5856f);
                    break;
                case 18:
                    b bVar17 = aVar.f5829e;
                    bVar17.f5858g = typedArray.getDimensionPixelOffset(index, bVar17.f5858g);
                    break;
                case 19:
                    b bVar18 = aVar.f5829e;
                    bVar18.f5860h = typedArray.getFloat(index, bVar18.f5860h);
                    break;
                case 20:
                    b bVar19 = aVar.f5829e;
                    bVar19.f5887y = typedArray.getFloat(index, bVar19.f5887y);
                    break;
                case 21:
                    b bVar20 = aVar.f5829e;
                    bVar20.f5854e = typedArray.getLayoutDimension(index, bVar20.f5854e);
                    break;
                case 22:
                    C0065d c0065d = aVar.f5827c;
                    c0065d.f5905b = typedArray.getInt(index, c0065d.f5905b);
                    C0065d c0065d2 = aVar.f5827c;
                    c0065d2.f5905b = f5814i[c0065d2.f5905b];
                    break;
                case 23:
                    b bVar21 = aVar.f5829e;
                    bVar21.f5852d = typedArray.getLayoutDimension(index, bVar21.f5852d);
                    break;
                case 24:
                    b bVar22 = aVar.f5829e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case 25:
                    b bVar23 = aVar.f5829e;
                    bVar23.f5864j = E(typedArray, index, bVar23.f5864j);
                    break;
                case 26:
                    b bVar24 = aVar.f5829e;
                    bVar24.f5866k = E(typedArray, index, bVar24.f5866k);
                    break;
                case 27:
                    b bVar25 = aVar.f5829e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f5829e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f5829e;
                    bVar27.f5868l = E(typedArray, index, bVar27.f5868l);
                    break;
                case 30:
                    b bVar28 = aVar.f5829e;
                    bVar28.f5870m = E(typedArray, index, bVar28.f5870m);
                    break;
                case 31:
                    b bVar29 = aVar.f5829e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f5829e;
                    bVar30.f5883u = E(typedArray, index, bVar30.f5883u);
                    break;
                case 33:
                    b bVar31 = aVar.f5829e;
                    bVar31.f5884v = E(typedArray, index, bVar31.f5884v);
                    break;
                case 34:
                    b bVar32 = aVar.f5829e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f5829e;
                    bVar33.f5874o = E(typedArray, index, bVar33.f5874o);
                    break;
                case 36:
                    b bVar34 = aVar.f5829e;
                    bVar34.f5872n = E(typedArray, index, bVar34.f5872n);
                    break;
                case 37:
                    b bVar35 = aVar.f5829e;
                    bVar35.f5888z = typedArray.getFloat(index, bVar35.f5888z);
                    break;
                case 38:
                    aVar.f5825a = typedArray.getResourceId(index, aVar.f5825a);
                    break;
                case 39:
                    b bVar36 = aVar.f5829e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f5829e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f5829e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    b bVar39 = aVar.f5829e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                    C0065d c0065d3 = aVar.f5827c;
                    c0065d3.f5907d = typedArray.getFloat(index, c0065d3.f5907d);
                    break;
                case 44:
                    e eVar = aVar.f5830f;
                    eVar.f5922m = true;
                    eVar.f5923n = typedArray.getDimension(index, eVar.f5923n);
                    break;
                case 45:
                    e eVar2 = aVar.f5830f;
                    eVar2.f5912c = typedArray.getFloat(index, eVar2.f5912c);
                    break;
                case 46:
                    e eVar3 = aVar.f5830f;
                    eVar3.f5913d = typedArray.getFloat(index, eVar3.f5913d);
                    break;
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    e eVar4 = aVar.f5830f;
                    eVar4.f5914e = typedArray.getFloat(index, eVar4.f5914e);
                    break;
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    e eVar5 = aVar.f5830f;
                    eVar5.f5915f = typedArray.getFloat(index, eVar5.f5915f);
                    break;
                case 49:
                    e eVar6 = aVar.f5830f;
                    eVar6.f5916g = typedArray.getDimension(index, eVar6.f5916g);
                    break;
                case 50:
                    e eVar7 = aVar.f5830f;
                    eVar7.f5917h = typedArray.getDimension(index, eVar7.f5917h);
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    e eVar8 = aVar.f5830f;
                    eVar8.f5919j = typedArray.getDimension(index, eVar8.f5919j);
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    e eVar9 = aVar.f5830f;
                    eVar9.f5920k = typedArray.getDimension(index, eVar9.f5920k);
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    e eVar10 = aVar.f5830f;
                    eVar10.f5921l = typedArray.getDimension(index, eVar10.f5921l);
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    b bVar40 = aVar.f5829e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    b bVar41 = aVar.f5829e;
                    bVar41.f5847a0 = typedArray.getInt(index, bVar41.f5847a0);
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    b bVar42 = aVar.f5829e;
                    bVar42.f5849b0 = typedArray.getDimensionPixelSize(index, bVar42.f5849b0);
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    b bVar43 = aVar.f5829e;
                    bVar43.f5851c0 = typedArray.getDimensionPixelSize(index, bVar43.f5851c0);
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    b bVar44 = aVar.f5829e;
                    bVar44.f5853d0 = typedArray.getDimensionPixelSize(index, bVar44.f5853d0);
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    b bVar45 = aVar.f5829e;
                    bVar45.f5855e0 = typedArray.getDimensionPixelSize(index, bVar45.f5855e0);
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    e eVar11 = aVar.f5830f;
                    eVar11.f5911b = typedArray.getFloat(index, eVar11.f5911b);
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    b bVar46 = aVar.f5829e;
                    bVar46.B = E(typedArray, index, bVar46.B);
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    b bVar47 = aVar.f5829e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    b bVar48 = aVar.f5829e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    c cVar = aVar.f5828d;
                    cVar.f5891b = E(typedArray, index, cVar.f5891b);
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f5828d.f5893d = typedArray.getString(index);
                    } else {
                        aVar.f5828d.f5893d = r6.c.f64612c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    aVar.f5828d.f5895f = typedArray.getInt(index, 0);
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    c cVar2 = aVar.f5828d;
                    cVar2.f5898i = typedArray.getFloat(index, cVar2.f5898i);
                    break;
                case 68:
                    C0065d c0065d4 = aVar.f5827c;
                    c0065d4.f5908e = typedArray.getFloat(index, c0065d4.f5908e);
                    break;
                case R.styleable.AppCompatTheme_editTextColor /* 69 */:
                    aVar.f5829e.f5857f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f5829e.f5859g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case R.styleable.AppCompatTheme_imageButtonStyle /* 72 */:
                    b bVar49 = aVar.f5829e;
                    bVar49.f5861h0 = typedArray.getInt(index, bVar49.f5861h0);
                    break;
                case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 73 */:
                    b bVar50 = aVar.f5829e;
                    bVar50.f5863i0 = typedArray.getDimensionPixelSize(index, bVar50.f5863i0);
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 74 */:
                    aVar.f5829e.f5869l0 = typedArray.getString(index);
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                    b bVar51 = aVar.f5829e;
                    bVar51.f5877p0 = typedArray.getBoolean(index, bVar51.f5877p0);
                    break;
                case 76:
                    c cVar3 = aVar.f5828d;
                    cVar3.f5894e = typedArray.getInt(index, cVar3.f5894e);
                    break;
                case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                    aVar.f5829e.f5871m0 = typedArray.getString(index);
                    break;
                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                    C0065d c0065d5 = aVar.f5827c;
                    c0065d5.f5906c = typedArray.getInt(index, c0065d5.f5906c);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                    c cVar4 = aVar.f5828d;
                    cVar4.f5896g = typedArray.getFloat(index, cVar4.f5896g);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightLarge /* 80 */:
                    b bVar52 = aVar.f5829e;
                    bVar52.f5873n0 = typedArray.getBoolean(index, bVar52.f5873n0);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                    b bVar53 = aVar.f5829e;
                    bVar53.f5875o0 = typedArray.getBoolean(index, bVar53.f5875o0);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                    c cVar5 = aVar.f5828d;
                    cVar5.f5892c = typedArray.getInteger(index, cVar5.f5892c);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                    e eVar12 = aVar.f5830f;
                    eVar12.f5918i = E(typedArray, index, eVar12.f5918i);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                    c cVar6 = aVar.f5828d;
                    cVar6.f5900k = typedArray.getInteger(index, cVar6.f5900k);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                    c cVar7 = aVar.f5828d;
                    cVar7.f5899j = typedArray.getFloat(index, cVar7.f5899j);
                    break;
                case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                    int i12 = typedArray.peekValue(index).type;
                    if (i12 == 1) {
                        aVar.f5828d.f5903n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f5828d;
                        if (cVar8.f5903n != -1) {
                            cVar8.f5902m = -2;
                        }
                    } else if (i12 == 3) {
                        aVar.f5828d.f5901l = typedArray.getString(index);
                        if (aVar.f5828d.f5901l.indexOf("/") > 0) {
                            aVar.f5828d.f5903n = typedArray.getResourceId(index, -1);
                            aVar.f5828d.f5902m = -2;
                        } else {
                            aVar.f5828d.f5902m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f5828d;
                        cVar9.f5902m = typedArray.getInteger(index, cVar9.f5903n);
                    }
                    break;
                case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5815j.get(index));
                    break;
                case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f5815j.get(index));
                    break;
                case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                    b bVar54 = aVar.f5829e;
                    bVar54.f5881s = E(typedArray, index, bVar54.f5881s);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                    b bVar55 = aVar.f5829e;
                    bVar55.f5882t = E(typedArray, index, bVar55.f5882t);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                    b bVar56 = aVar.f5829e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                    b bVar57 = aVar.f5829e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                    F(aVar.f5829e, typedArray, index, 0);
                    break;
                case R.styleable.AppCompatTheme_seekBarStyle /* 96 */:
                    F(aVar.f5829e, typedArray, index, 1);
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                    b bVar58 = aVar.f5829e;
                    bVar58.f5879q0 = typedArray.getInt(index, bVar58.f5879q0);
                    break;
            }
        }
        b bVar59 = aVar.f5829e;
        if (bVar59.f5869l0 != null) {
            bVar59.f5867k0 = null;
        }
    }

    private static void J(a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0064a c0064a = new a.C0064a();
        aVar.f5832h = c0064a;
        aVar.f5828d.f5890a = false;
        aVar.f5829e.f5848b = false;
        aVar.f5827c.f5904a = false;
        aVar.f5830f.f5910a = false;
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArray.getIndex(i11);
            switch (f5816k.get(index)) {
                case 2:
                    c0064a.b(2, typedArray.getDimensionPixelSize(index, aVar.f5829e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f5815j.get(index));
                    break;
                case 5:
                    c0064a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0064a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f5829e.E));
                    break;
                case 7:
                    c0064a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f5829e.F));
                    break;
                case 8:
                    c0064a.b(8, typedArray.getDimensionPixelSize(index, aVar.f5829e.L));
                    break;
                case 11:
                    c0064a.b(11, typedArray.getDimensionPixelSize(index, aVar.f5829e.R));
                    break;
                case 12:
                    c0064a.b(12, typedArray.getDimensionPixelSize(index, aVar.f5829e.S));
                    break;
                case 13:
                    c0064a.b(13, typedArray.getDimensionPixelSize(index, aVar.f5829e.O));
                    break;
                case 14:
                    c0064a.b(14, typedArray.getDimensionPixelSize(index, aVar.f5829e.Q));
                    break;
                case 15:
                    c0064a.b(15, typedArray.getDimensionPixelSize(index, aVar.f5829e.T));
                    break;
                case 16:
                    c0064a.b(16, typedArray.getDimensionPixelSize(index, aVar.f5829e.P));
                    break;
                case 17:
                    c0064a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f5829e.f5856f));
                    break;
                case 18:
                    c0064a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f5829e.f5858g));
                    break;
                case 19:
                    c0064a.a(19, typedArray.getFloat(index, aVar.f5829e.f5860h));
                    break;
                case 20:
                    c0064a.a(20, typedArray.getFloat(index, aVar.f5829e.f5887y));
                    break;
                case 21:
                    c0064a.b(21, typedArray.getLayoutDimension(index, aVar.f5829e.f5854e));
                    break;
                case 22:
                    c0064a.b(22, f5814i[typedArray.getInt(index, aVar.f5827c.f5905b)]);
                    break;
                case 23:
                    c0064a.b(23, typedArray.getLayoutDimension(index, aVar.f5829e.f5852d));
                    break;
                case 24:
                    c0064a.b(24, typedArray.getDimensionPixelSize(index, aVar.f5829e.H));
                    break;
                case 27:
                    c0064a.b(27, typedArray.getInt(index, aVar.f5829e.G));
                    break;
                case 28:
                    c0064a.b(28, typedArray.getDimensionPixelSize(index, aVar.f5829e.I));
                    break;
                case 31:
                    c0064a.b(31, typedArray.getDimensionPixelSize(index, aVar.f5829e.M));
                    break;
                case 34:
                    c0064a.b(34, typedArray.getDimensionPixelSize(index, aVar.f5829e.J));
                    break;
                case 37:
                    c0064a.a(37, typedArray.getFloat(index, aVar.f5829e.f5888z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f5825a);
                    aVar.f5825a = resourceId;
                    c0064a.b(38, resourceId);
                    break;
                case 39:
                    c0064a.a(39, typedArray.getFloat(index, aVar.f5829e.W));
                    break;
                case 40:
                    c0064a.a(40, typedArray.getFloat(index, aVar.f5829e.V));
                    break;
                case 41:
                    c0064a.b(41, typedArray.getInt(index, aVar.f5829e.X));
                    break;
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    c0064a.b(42, typedArray.getInt(index, aVar.f5829e.Y));
                    break;
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                    c0064a.a(43, typedArray.getFloat(index, aVar.f5827c.f5907d));
                    break;
                case 44:
                    c0064a.d(44, true);
                    c0064a.a(44, typedArray.getDimension(index, aVar.f5830f.f5923n));
                    break;
                case 45:
                    c0064a.a(45, typedArray.getFloat(index, aVar.f5830f.f5912c));
                    break;
                case 46:
                    c0064a.a(46, typedArray.getFloat(index, aVar.f5830f.f5913d));
                    break;
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    c0064a.a(47, typedArray.getFloat(index, aVar.f5830f.f5914e));
                    break;
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    c0064a.a(48, typedArray.getFloat(index, aVar.f5830f.f5915f));
                    break;
                case 49:
                    c0064a.a(49, typedArray.getDimension(index, aVar.f5830f.f5916g));
                    break;
                case 50:
                    c0064a.a(50, typedArray.getDimension(index, aVar.f5830f.f5917h));
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    c0064a.a(51, typedArray.getDimension(index, aVar.f5830f.f5919j));
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    c0064a.a(52, typedArray.getDimension(index, aVar.f5830f.f5920k));
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    c0064a.a(53, typedArray.getDimension(index, aVar.f5830f.f5921l));
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    c0064a.b(54, typedArray.getInt(index, aVar.f5829e.Z));
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    c0064a.b(55, typedArray.getInt(index, aVar.f5829e.f5847a0));
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    c0064a.b(56, typedArray.getDimensionPixelSize(index, aVar.f5829e.f5849b0));
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    c0064a.b(57, typedArray.getDimensionPixelSize(index, aVar.f5829e.f5851c0));
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    c0064a.b(58, typedArray.getDimensionPixelSize(index, aVar.f5829e.f5853d0));
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    c0064a.b(59, typedArray.getDimensionPixelSize(index, aVar.f5829e.f5855e0));
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    c0064a.a(60, typedArray.getFloat(index, aVar.f5830f.f5911b));
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    c0064a.b(62, typedArray.getDimensionPixelSize(index, aVar.f5829e.C));
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    c0064a.a(63, typedArray.getFloat(index, aVar.f5829e.D));
                    break;
                case 64:
                    c0064a.b(64, E(typedArray, index, aVar.f5828d.f5891b));
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        c0064a.c(65, typedArray.getString(index));
                    } else {
                        c0064a.c(65, r6.c.f64612c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    c0064a.b(66, typedArray.getInt(index, 0));
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    c0064a.a(67, typedArray.getFloat(index, aVar.f5828d.f5898i));
                    break;
                case 68:
                    c0064a.a(68, typedArray.getFloat(index, aVar.f5827c.f5908e));
                    break;
                case R.styleable.AppCompatTheme_editTextColor /* 69 */:
                    c0064a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0064a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case R.styleable.AppCompatTheme_imageButtonStyle /* 72 */:
                    c0064a.b(72, typedArray.getInt(index, aVar.f5829e.f5861h0));
                    break;
                case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 73 */:
                    c0064a.b(73, typedArray.getDimensionPixelSize(index, aVar.f5829e.f5863i0));
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 74 */:
                    c0064a.c(74, typedArray.getString(index));
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                    c0064a.d(75, typedArray.getBoolean(index, aVar.f5829e.f5877p0));
                    break;
                case 76:
                    c0064a.b(76, typedArray.getInt(index, aVar.f5828d.f5894e));
                    break;
                case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                    c0064a.c(77, typedArray.getString(index));
                    break;
                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                    c0064a.b(78, typedArray.getInt(index, aVar.f5827c.f5906c));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                    c0064a.a(79, typedArray.getFloat(index, aVar.f5828d.f5896g));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightLarge /* 80 */:
                    c0064a.d(80, typedArray.getBoolean(index, aVar.f5829e.f5873n0));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                    c0064a.d(81, typedArray.getBoolean(index, aVar.f5829e.f5875o0));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                    c0064a.b(82, typedArray.getInteger(index, aVar.f5828d.f5892c));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                    c0064a.b(83, E(typedArray, index, aVar.f5830f.f5918i));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                    c0064a.b(84, typedArray.getInteger(index, aVar.f5828d.f5900k));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                    c0064a.a(85, typedArray.getFloat(index, aVar.f5828d.f5899j));
                    break;
                case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                    int i12 = typedArray.peekValue(index).type;
                    if (i12 == 1) {
                        aVar.f5828d.f5903n = typedArray.getResourceId(index, -1);
                        c0064a.b(89, aVar.f5828d.f5903n);
                        c cVar = aVar.f5828d;
                        if (cVar.f5903n != -1) {
                            cVar.f5902m = -2;
                            c0064a.b(88, -2);
                        }
                    } else if (i12 == 3) {
                        aVar.f5828d.f5901l = typedArray.getString(index);
                        c0064a.c(90, aVar.f5828d.f5901l);
                        if (aVar.f5828d.f5901l.indexOf("/") > 0) {
                            aVar.f5828d.f5903n = typedArray.getResourceId(index, -1);
                            c0064a.b(89, aVar.f5828d.f5903n);
                            aVar.f5828d.f5902m = -2;
                            c0064a.b(88, -2);
                        } else {
                            aVar.f5828d.f5902m = -1;
                            c0064a.b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f5828d;
                        cVar2.f5902m = typedArray.getInteger(index, cVar2.f5903n);
                        c0064a.b(88, aVar.f5828d.f5902m);
                    }
                    break;
                case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5815j.get(index));
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                    c0064a.b(93, typedArray.getDimensionPixelSize(index, aVar.f5829e.N));
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                    c0064a.b(94, typedArray.getDimensionPixelSize(index, aVar.f5829e.U));
                    break;
                case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                    F(c0064a, typedArray, index, 0);
                    break;
                case R.styleable.AppCompatTheme_seekBarStyle /* 96 */:
                    F(c0064a, typedArray, index, 1);
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                    c0064a.b(97, typedArray.getInt(index, aVar.f5829e.f5879q0));
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackgroundBorderless /* 98 */:
                    if (p.O2) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f5825a);
                        aVar.f5825a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f5826b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f5826b = typedArray.getString(index);
                    } else {
                        aVar.f5825a = typedArray.getResourceId(index, aVar.f5825a);
                    }
                    break;
                case R.styleable.AppCompatTheme_spinnerDropDownItemStyle /* 99 */:
                    c0064a.d(99, typedArray.getBoolean(index, aVar.f5829e.f5862i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M(a aVar, int i11, float f11) {
        if (i11 == 19) {
            aVar.f5829e.f5860h = f11;
            return;
        }
        if (i11 == 20) {
            aVar.f5829e.f5887y = f11;
            return;
        }
        if (i11 == 37) {
            aVar.f5829e.f5888z = f11;
            return;
        }
        if (i11 == 60) {
            aVar.f5830f.f5911b = f11;
            return;
        }
        if (i11 == 63) {
            aVar.f5829e.D = f11;
            return;
        }
        if (i11 == 79) {
            aVar.f5828d.f5896g = f11;
            return;
        }
        if (i11 == 85) {
            aVar.f5828d.f5899j = f11;
            return;
        }
        if (i11 != 87) {
            if (i11 == 39) {
                aVar.f5829e.W = f11;
                return;
            }
            if (i11 == 40) {
                aVar.f5829e.V = f11;
                return;
            }
            switch (i11) {
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                    aVar.f5827c.f5907d = f11;
                    break;
                case 44:
                    e eVar = aVar.f5830f;
                    eVar.f5923n = f11;
                    eVar.f5922m = true;
                    break;
                case 45:
                    aVar.f5830f.f5912c = f11;
                    break;
                case 46:
                    aVar.f5830f.f5913d = f11;
                    break;
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    aVar.f5830f.f5914e = f11;
                    break;
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    aVar.f5830f.f5915f = f11;
                    break;
                case 49:
                    aVar.f5830f.f5916g = f11;
                    break;
                case 50:
                    aVar.f5830f.f5917h = f11;
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    aVar.f5830f.f5919j = f11;
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    aVar.f5830f.f5920k = f11;
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    aVar.f5830f.f5921l = f11;
                    break;
                default:
                    switch (i11) {
                        case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                            aVar.f5828d.f5898i = f11;
                            break;
                        case 68:
                            aVar.f5827c.f5908e = f11;
                            break;
                        case R.styleable.AppCompatTheme_editTextColor /* 69 */:
                            aVar.f5829e.f5857f0 = f11;
                            break;
                        case 70:
                            aVar.f5829e.f5859g0 = f11;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void N(a aVar, int i11, int i12) {
        if (i11 == 6) {
            aVar.f5829e.E = i12;
            return;
        }
        if (i11 == 7) {
            aVar.f5829e.F = i12;
            return;
        }
        if (i11 == 8) {
            aVar.f5829e.L = i12;
            return;
        }
        if (i11 == 27) {
            aVar.f5829e.G = i12;
            return;
        }
        if (i11 == 28) {
            aVar.f5829e.I = i12;
            return;
        }
        if (i11 == 41) {
            aVar.f5829e.X = i12;
            return;
        }
        if (i11 == 42) {
            aVar.f5829e.Y = i12;
            return;
        }
        if (i11 == 61) {
            aVar.f5829e.B = i12;
            return;
        }
        if (i11 == 62) {
            aVar.f5829e.C = i12;
            return;
        }
        if (i11 == 72) {
            aVar.f5829e.f5861h0 = i12;
            return;
        }
        if (i11 == 73) {
            aVar.f5829e.f5863i0 = i12;
            return;
        }
        switch (i11) {
            case 2:
                aVar.f5829e.K = i12;
                break;
            case 11:
                aVar.f5829e.R = i12;
                break;
            case 12:
                aVar.f5829e.S = i12;
                break;
            case 13:
                aVar.f5829e.O = i12;
                break;
            case 14:
                aVar.f5829e.Q = i12;
                break;
            case 15:
                aVar.f5829e.T = i12;
                break;
            case 16:
                aVar.f5829e.P = i12;
                break;
            case 17:
                aVar.f5829e.f5856f = i12;
                break;
            case 18:
                aVar.f5829e.f5858g = i12;
                break;
            case 31:
                aVar.f5829e.M = i12;
                break;
            case 34:
                aVar.f5829e.J = i12;
                break;
            case 38:
                aVar.f5825a = i12;
                break;
            case 64:
                aVar.f5828d.f5891b = i12;
                break;
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                aVar.f5828d.f5895f = i12;
                break;
            case 76:
                aVar.f5828d.f5894e = i12;
                break;
            case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                aVar.f5827c.f5906c = i12;
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                aVar.f5829e.N = i12;
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                aVar.f5829e.U = i12;
                break;
            case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                aVar.f5829e.f5879q0 = i12;
                break;
            default:
                switch (i11) {
                    case 21:
                        aVar.f5829e.f5854e = i12;
                        break;
                    case 22:
                        aVar.f5827c.f5905b = i12;
                        break;
                    case 23:
                        aVar.f5829e.f5852d = i12;
                        break;
                    case 24:
                        aVar.f5829e.H = i12;
                        break;
                    default:
                        switch (i11) {
                            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                                aVar.f5829e.Z = i12;
                                break;
                            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                                aVar.f5829e.f5847a0 = i12;
                                break;
                            case R.styleable.AppCompatTheme_colorError /* 56 */:
                                aVar.f5829e.f5849b0 = i12;
                                break;
                            case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                                aVar.f5829e.f5851c0 = i12;
                                break;
                            case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                                aVar.f5829e.f5853d0 = i12;
                                break;
                            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                                aVar.f5829e.f5855e0 = i12;
                                break;
                            default:
                                switch (i11) {
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                                        aVar.f5828d.f5892c = i12;
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                                        aVar.f5830f.f5918i = i12;
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                                        aVar.f5828d.f5900k = i12;
                                        break;
                                    default:
                                        switch (i11) {
                                            case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                                                break;
                                            case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                                                aVar.f5828d.f5902m = i12;
                                                break;
                                            case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                                                aVar.f5828d.f5903n = i12;
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O(a aVar, int i11, String str) {
        if (i11 == 5) {
            aVar.f5829e.A = str;
            return;
        }
        if (i11 == 65) {
            aVar.f5828d.f5893d = str;
            return;
        }
        if (i11 == 74) {
            b bVar = aVar.f5829e;
            bVar.f5869l0 = str;
            bVar.f5867k0 = null;
        } else if (i11 == 77) {
            aVar.f5829e.f5871m0 = str;
        } else if (i11 != 87) {
            if (i11 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f5828d.f5901l = str;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P(a aVar, int i11, boolean z11) {
        if (i11 == 44) {
            aVar.f5830f.f5922m = z11;
            return;
        }
        if (i11 == 75) {
            aVar.f5829e.f5877p0 = z11;
            return;
        }
        if (i11 != 87) {
            if (i11 == 80) {
                aVar.f5829e.f5873n0 = z11;
            } else if (i11 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f5829e.f5875o0 = z11;
            }
        }
    }

    public static a m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, j.U2);
        J(aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private int[] s(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < strArrSplit.length) {
            String strTrim = strArrSplit[i11].trim();
            try {
                iIntValue = i.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i12] = iIntValue;
            i11++;
            i12++;
        }
        return i12 != strArrSplit.length ? Arrays.copyOf(iArr, i12) : iArr;
    }

    private a t(Context context, AttributeSet attributeSet, boolean z11) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z11 ? j.U2 : j.f5946b);
        I(aVar, typedArrayObtainStyledAttributes, z11);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a u(int i11) {
        if (!this.f5824h.containsKey(Integer.valueOf(i11))) {
            this.f5824h.put(Integer.valueOf(i11), new a());
        }
        return this.f5824h.get(Integer.valueOf(i11));
    }

    public int A(int i11) {
        return u(i11).f5827c.f5906c;
    }

    public int B(int i11) {
        return u(i11).f5829e.f5852d;
    }

    public void C(Context context, int i11) {
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a aVarT = t(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarT.f5829e.f5846a = true;
                    }
                    this.f5824h.put(Integer.valueOf(aVarT.f5825a), aVarT);
                }
            }
        } catch (IOException e11) {
            Log.e("ConstraintSet", "Error parsing resource: " + i11, e11);
        } catch (XmlPullParserException e12) {
            Log.e("ConstraintSet", "Error parsing resource: " + i11, e12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x01ae, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void D(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.d.D(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public void K(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f5823g && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f5824h.containsKey(Integer.valueOf(id2))) {
                this.f5824h.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f5824h.get(Integer.valueOf(id2));
            if (aVar != null) {
                if (!aVar.f5829e.f5848b) {
                    aVar.g(id2, bVar);
                    if (childAt instanceof androidx.constraintlayout.widget.b) {
                        aVar.f5829e.f5867k0 = ((androidx.constraintlayout.widget.b) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f5829e.f5877p0 = barrier.getAllowsGoneWidget();
                            aVar.f5829e.f5861h0 = barrier.getType();
                            aVar.f5829e.f5863i0 = barrier.getMargin();
                        }
                    }
                    aVar.f5829e.f5848b = true;
                }
                C0065d c0065d = aVar.f5827c;
                if (!c0065d.f5904a) {
                    c0065d.f5905b = childAt.getVisibility();
                    aVar.f5827c.f5907d = childAt.getAlpha();
                    aVar.f5827c.f5904a = true;
                }
                e eVar = aVar.f5830f;
                if (!eVar.f5910a) {
                    eVar.f5910a = true;
                    eVar.f5911b = childAt.getRotation();
                    aVar.f5830f.f5912c = childAt.getRotationX();
                    aVar.f5830f.f5913d = childAt.getRotationY();
                    aVar.f5830f.f5914e = childAt.getScaleX();
                    aVar.f5830f.f5915f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f5830f;
                        eVar2.f5916g = pivotX;
                        eVar2.f5917h = pivotY;
                    }
                    aVar.f5830f.f5919j = childAt.getTranslationX();
                    aVar.f5830f.f5920k = childAt.getTranslationY();
                    aVar.f5830f.f5921l = childAt.getTranslationZ();
                    e eVar3 = aVar.f5830f;
                    if (eVar3.f5922m) {
                        eVar3.f5923n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void L(d dVar) {
        for (Integer num : dVar.f5824h.keySet()) {
            num.intValue();
            a aVar = dVar.f5824h.get(num);
            if (!this.f5824h.containsKey(num)) {
                this.f5824h.put(num, new a());
            }
            a aVar2 = this.f5824h.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.f5829e;
                if (!bVar.f5848b) {
                    bVar.a(aVar.f5829e);
                }
                C0065d c0065d = aVar2.f5827c;
                if (!c0065d.f5904a) {
                    c0065d.a(aVar.f5827c);
                }
                e eVar = aVar2.f5830f;
                if (!eVar.f5910a) {
                    eVar.a(aVar.f5830f);
                }
                c cVar = aVar2.f5828d;
                if (!cVar.f5890a) {
                    cVar.a(aVar.f5828d);
                }
                for (String str : aVar.f5831g.keySet()) {
                    if (!aVar2.f5831g.containsKey(str)) {
                        aVar2.f5831g.put(str, aVar.f5831g.get(str));
                    }
                }
            }
        }
    }

    public void Q(boolean z11) {
        this.f5823g = z11;
    }

    public void R(String str) {
        this.f5820d = str.split(",");
        int i11 = 0;
        while (true) {
            String[] strArr = this.f5820d;
            if (i11 >= strArr.length) {
                return;
            }
            strArr[i11] = strArr[i11].trim();
            i11++;
        }
    }

    public void S(boolean z11) {
        this.f5817a = z11;
    }

    public void g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            int id2 = childAt.getId();
            if (!this.f5824h.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.d(childAt));
            } else {
                if (this.f5823g && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f5824h.containsKey(Integer.valueOf(id2)) && (aVar = this.f5824h.get(Integer.valueOf(id2))) != null) {
                    androidx.constraintlayout.widget.a.j(childAt, aVar.f5831g);
                }
            }
        }
    }

    public void h(d dVar) {
        for (a aVar : dVar.f5824h.values()) {
            if (aVar.f5832h != null) {
                if (aVar.f5826b == null) {
                    aVar.f5832h.e(v(aVar.f5825a));
                } else {
                    Iterator<Integer> it = this.f5824h.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarV = v(it.next().intValue());
                        String str = aVarV.f5829e.f5871m0;
                        if (str != null && aVar.f5826b.matches(str)) {
                            aVar.f5832h.e(aVarV);
                            aVarV.f5831g.putAll((HashMap) aVar.f5831g.clone());
                        }
                    }
                }
            }
        }
    }

    public void i(ConstraintLayout constraintLayout) {
        k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void j(androidx.constraintlayout.widget.b bVar, w6.e eVar, ConstraintLayout.b bVar2, SparseArray<w6.e> sparseArray) {
        a aVar;
        int id2 = bVar.getId();
        if (this.f5824h.containsKey(Integer.valueOf(id2)) && (aVar = this.f5824h.get(Integer.valueOf(id2))) != null && (eVar instanceof w6.j)) {
            bVar.p(aVar, (w6.j) eVar, bVar2, sparseArray);
        }
    }

    void k(ConstraintLayout constraintLayout, boolean z11) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f5824h.keySet());
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            int id2 = childAt.getId();
            if (!this.f5824h.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.d(childAt));
            } else {
                if (this.f5823g && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (this.f5824h.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = this.f5824h.get(Integer.valueOf(id2));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f5829e.f5865j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id2);
                                barrier.setType(aVar.f5829e.f5861h0);
                                barrier.setMargin(aVar.f5829e.f5863i0);
                                barrier.setAllowsGoneWidget(aVar.f5829e.f5877p0);
                                b bVar = aVar.f5829e;
                                int[] iArr = bVar.f5867k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f5869l0;
                                    if (str != null) {
                                        bVar.f5867k0 = s(barrier, str);
                                        barrier.setReferencedIds(aVar.f5829e.f5867k0);
                                    }
                                }
                            }
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                            bVar2.b();
                            aVar.e(bVar2);
                            if (z11) {
                                androidx.constraintlayout.widget.a.j(childAt, aVar.f5831g);
                            }
                            childAt.setLayoutParams(bVar2);
                            C0065d c0065d = aVar.f5827c;
                            if (c0065d.f5906c == 0) {
                                childAt.setVisibility(c0065d.f5905b);
                            }
                            childAt.setAlpha(aVar.f5827c.f5907d);
                            childAt.setRotation(aVar.f5830f.f5911b);
                            childAt.setRotationX(aVar.f5830f.f5912c);
                            childAt.setRotationY(aVar.f5830f.f5913d);
                            childAt.setScaleX(aVar.f5830f.f5914e);
                            childAt.setScaleY(aVar.f5830f.f5915f);
                            e eVar = aVar.f5830f;
                            if (eVar.f5918i != -1) {
                                if (((View) childAt.getParent()).findViewById(aVar.f5830f.f5918i) != null) {
                                    float top = (r4.getTop() + r4.getBottom()) / 2.0f;
                                    float left = (r4.getLeft() + r4.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(left - childAt.getLeft());
                                        childAt.setPivotY(top - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f5916g)) {
                                    childAt.setPivotX(aVar.f5830f.f5916g);
                                }
                                if (!Float.isNaN(aVar.f5830f.f5917h)) {
                                    childAt.setPivotY(aVar.f5830f.f5917h);
                                }
                            }
                            childAt.setTranslationX(aVar.f5830f.f5919j);
                            childAt.setTranslationY(aVar.f5830f.f5920k);
                            childAt.setTranslationZ(aVar.f5830f.f5921l);
                            e eVar2 = aVar.f5830f;
                            if (eVar2.f5922m) {
                                childAt.setElevation(eVar2.f5923n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f5824h.get(num);
            if (aVar2 != null) {
                if (aVar2.f5829e.f5865j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f5829e;
                    int[] iArr2 = bVar3.f5867k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f5869l0;
                        if (str2 != null) {
                            bVar3.f5867k0 = s(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f5829e.f5867k0);
                        }
                    }
                    barrier2.setType(aVar2.f5829e.f5861h0);
                    barrier2.setMargin(aVar2.f5829e.f5863i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.w();
                    aVar2.e(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.f5829e.f5846a) {
                    View gVar = new g(constraintLayout.getContext());
                    gVar.setId(num.intValue());
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.e(bVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(gVar, bVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = constraintLayout.getChildAt(i12);
            if (childAt2 instanceof androidx.constraintlayout.widget.b) {
                ((androidx.constraintlayout.widget.b) childAt2).j(constraintLayout);
            }
        }
    }

    public void l(int i11, ConstraintLayout.b bVar) {
        a aVar;
        if (!this.f5824h.containsKey(Integer.valueOf(i11)) || (aVar = this.f5824h.get(Integer.valueOf(i11))) == null) {
            return;
        }
        aVar.e(bVar);
    }

    public void n(Context context, int i11) {
        o((ConstraintLayout) LayoutInflater.from(context).inflate(i11, (ViewGroup) null));
    }

    public void o(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f5824h.clear();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f5823g && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f5824h.containsKey(Integer.valueOf(id2))) {
                this.f5824h.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f5824h.get(Integer.valueOf(id2));
            if (aVar != null) {
                aVar.f5831g = androidx.constraintlayout.widget.a.b(this.f5822f, childAt);
                aVar.g(id2, bVar);
                aVar.f5827c.f5905b = childAt.getVisibility();
                aVar.f5827c.f5907d = childAt.getAlpha();
                aVar.f5830f.f5911b = childAt.getRotation();
                aVar.f5830f.f5912c = childAt.getRotationX();
                aVar.f5830f.f5913d = childAt.getRotationY();
                aVar.f5830f.f5914e = childAt.getScaleX();
                aVar.f5830f.f5915f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f5830f;
                    eVar.f5916g = pivotX;
                    eVar.f5917h = pivotY;
                }
                aVar.f5830f.f5919j = childAt.getTranslationX();
                aVar.f5830f.f5920k = childAt.getTranslationY();
                aVar.f5830f.f5921l = childAt.getTranslationZ();
                e eVar2 = aVar.f5830f;
                if (eVar2.f5922m) {
                    eVar2.f5923n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f5829e.f5877p0 = barrier.getAllowsGoneWidget();
                    aVar.f5829e.f5867k0 = barrier.getReferencedIds();
                    aVar.f5829e.f5861h0 = barrier.getType();
                    aVar.f5829e.f5863i0 = barrier.getMargin();
                }
            }
        }
    }

    public void p(d dVar) {
        this.f5824h.clear();
        for (Integer num : dVar.f5824h.keySet()) {
            a aVar = dVar.f5824h.get(num);
            if (aVar != null) {
                this.f5824h.put(num, aVar.clone());
            }
        }
    }

    public void q(androidx.constraintlayout.widget.e eVar) {
        int childCount = eVar.getChildCount();
        this.f5824h.clear();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = eVar.getChildAt(i11);
            e.a aVar = (e.a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f5823g && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f5824h.containsKey(Integer.valueOf(id2))) {
                this.f5824h.put(Integer.valueOf(id2), new a());
            }
            a aVar2 = this.f5824h.get(Integer.valueOf(id2));
            if (aVar2 != null) {
                if (childAt instanceof androidx.constraintlayout.widget.b) {
                    aVar2.i((androidx.constraintlayout.widget.b) childAt, id2, aVar);
                }
                aVar2.h(id2, aVar);
            }
        }
    }

    public void r(int i11, int i12, int i13, float f11) {
        b bVar = u(i11).f5829e;
        bVar.B = i12;
        bVar.C = i13;
        bVar.D = f11;
    }

    public a v(int i11) {
        if (this.f5824h.containsKey(Integer.valueOf(i11))) {
            return this.f5824h.get(Integer.valueOf(i11));
        }
        return null;
    }

    public int w(int i11) {
        return u(i11).f5829e.f5854e;
    }

    public int[] x() {
        Integer[] numArr = (Integer[]) this.f5824h.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = numArr[i11].intValue();
        }
        return iArr;
    }

    public a y(int i11) {
        return u(i11);
    }

    public int z(int i11) {
        return u(i11).f5827c.f5905b;
    }
}
