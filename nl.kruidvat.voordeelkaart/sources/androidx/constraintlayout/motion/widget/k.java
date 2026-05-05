package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: KeyTrigger.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends d {
    private boolean A;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f5407g = 0.1f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f5408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f5409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f5410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    RectF f5411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    RectF f5412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    HashMap<String, Method> f5413m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f5414n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f5415o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f5416p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f5417q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f5418r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5419s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5420t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f5421u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5422v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f5423w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f5424x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f5425y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f5426z;

    /* JADX INFO: compiled from: KeyTrigger.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f5427a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5427a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.j.f6174v6, 8);
            f5427a.append(androidx.constraintlayout.widget.j.f6218z6, 4);
            f5427a.append(androidx.constraintlayout.widget.j.A6, 1);
            f5427a.append(androidx.constraintlayout.widget.j.B6, 2);
            f5427a.append(androidx.constraintlayout.widget.j.f6185w6, 7);
            f5427a.append(androidx.constraintlayout.widget.j.C6, 6);
            f5427a.append(androidx.constraintlayout.widget.j.E6, 5);
            f5427a.append(androidx.constraintlayout.widget.j.f6207y6, 9);
            f5427a.append(androidx.constraintlayout.widget.j.f6196x6, 10);
            f5427a.append(androidx.constraintlayout.widget.j.D6, 11);
            f5427a.append(androidx.constraintlayout.widget.j.F6, 12);
            f5427a.append(androidx.constraintlayout.widget.j.G6, 13);
            f5427a.append(androidx.constraintlayout.widget.j.H6, 14);
        }

        public static void a(k kVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                switch (f5427a.get(index)) {
                    case 1:
                        kVar.f5417q = typedArray.getString(index);
                        break;
                    case 2:
                        kVar.f5418r = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5427a.get(index));
                        break;
                    case 4:
                        kVar.f5415o = typedArray.getString(index);
                        break;
                    case 5:
                        kVar.f5407g = typedArray.getFloat(index, kVar.f5407g);
                        break;
                    case 6:
                        kVar.f5419s = typedArray.getResourceId(index, kVar.f5419s);
                        break;
                    case 7:
                        if (p.O2) {
                            int resourceId = typedArray.getResourceId(index, kVar.f5329b);
                            kVar.f5329b = resourceId;
                            if (resourceId == -1) {
                                kVar.f5330c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            kVar.f5330c = typedArray.getString(index);
                        } else {
                            kVar.f5329b = typedArray.getResourceId(index, kVar.f5329b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, kVar.f5328a);
                        kVar.f5328a = integer;
                        kVar.f5425y = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        kVar.f5420t = typedArray.getResourceId(index, kVar.f5420t);
                        break;
                    case 10:
                        kVar.A = typedArray.getBoolean(index, kVar.A);
                        break;
                    case 11:
                        kVar.f5416p = typedArray.getResourceId(index, kVar.f5416p);
                        break;
                    case 12:
                        kVar.f5410j = typedArray.getResourceId(index, kVar.f5410j);
                        break;
                    case 13:
                        kVar.f5408h = typedArray.getResourceId(index, kVar.f5408h);
                        break;
                    case 14:
                        kVar.f5409i = typedArray.getResourceId(index, kVar.f5409i);
                        break;
                }
            }
        }
    }

    public k() {
        int i11 = d.f5327f;
        this.f5408h = i11;
        this.f5409i = i11;
        this.f5410j = i11;
        this.f5411k = new RectF();
        this.f5412l = new RectF();
        this.f5413m = new HashMap<>();
        this.f5414n = -1;
        this.f5415o = null;
        int i12 = d.f5327f;
        this.f5416p = i12;
        this.f5417q = null;
        this.f5418r = null;
        this.f5419s = i12;
        this.f5420t = i12;
        this.f5421u = null;
        this.f5422v = true;
        this.f5423w = true;
        this.f5424x = true;
        this.f5425y = Float.NaN;
        this.A = false;
        this.f5331d = 5;
        this.f5332e = new HashMap<>();
    }

    private void v(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            w(str, view);
            return;
        }
        if (this.f5413m.containsKey(str)) {
            method = this.f5413m.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.f5413m.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f5413m.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.d(view));
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.f5415o + "\"on class " + view.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.d(view));
        }
    }

    private void w(String str, View view) {
        boolean z11 = str.length() == 1;
        if (!z11) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f5332e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z11 || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.a aVar = this.f5332e.get(str2);
                if (aVar != null) {
                    aVar.a(view);
                }
            }
        }
    }

    private void x(RectF rectF, View view, boolean z11) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z11) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new k().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        k kVar = (k) dVar;
        this.f5414n = kVar.f5414n;
        this.f5415o = kVar.f5415o;
        this.f5416p = kVar.f5416p;
        this.f5417q = kVar.f5417q;
        this.f5418r = kVar.f5418r;
        this.f5419s = kVar.f5419s;
        this.f5420t = kVar.f5420t;
        this.f5421u = kVar.f5421u;
        this.f5407g = kVar.f5407g;
        this.f5422v = kVar.f5422v;
        this.f5423w = kVar.f5423w;
        this.f5424x = kVar.f5424x;
        this.f5425y = kVar.f5425y;
        this.f5426z = kVar.f5426z;
        this.A = kVar.A;
        this.f5411k = kVar.f5411k;
        this.f5412l = kVar.f5412l;
        this.f5413m = kVar.f5413m;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.f6163u6), context);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u(float r10, android.view.View r11) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.k.u(float, android.view.View):void");
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, y6.d> map) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
    }
}
