package x6;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: WidgetGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f86087g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f86089b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f86091d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<w6.e> f86088a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f86090c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<a> f86092e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f86093f = -1;

    /* JADX INFO: compiled from: WidgetGroup.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<w6.e> f86094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f86095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f86096c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f86097d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f86098e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f86099f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f86100g;

        a(w6.e eVar, p6.d dVar, int i11) {
            this.f86094a = new WeakReference<>(eVar);
            this.f86095b = dVar.y(eVar.Q);
            this.f86096c = dVar.y(eVar.R);
            this.f86097d = dVar.y(eVar.S);
            this.f86098e = dVar.y(eVar.T);
            this.f86099f = dVar.y(eVar.U);
            this.f86100g = i11;
        }
    }

    public o(int i11) {
        int i12 = f86087g;
        f86087g = i12 + 1;
        this.f86089b = i12;
        this.f86091d = i11;
    }

    private String e() {
        int i11 = this.f86091d;
        return i11 == 0 ? "Horizontal" : i11 == 1 ? "Vertical" : i11 == 2 ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.h.f21737j : "Unknown";
    }

    private int j(p6.d dVar, ArrayList<w6.e> arrayList, int i11) {
        int iY;
        int iY2;
        w6.f fVar = (w6.f) arrayList.get(0).N();
        dVar.E();
        fVar.g(dVar, false);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList.get(i12).g(dVar, false);
        }
        if (i11 == 0 && fVar.f83134g1 > 0) {
            w6.b.b(fVar, dVar, arrayList, 0);
        }
        if (i11 == 1 && fVar.f83135h1 > 0) {
            w6.b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.A();
        } catch (Exception e11) {
            System.err.println(e11.toString() + "\n" + Arrays.toString(e11.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f86092e = new ArrayList<>();
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            this.f86092e.add(new a(arrayList.get(i13), dVar, i11));
        }
        if (i11 == 0) {
            iY = dVar.y(fVar.Q);
            iY2 = dVar.y(fVar.S);
            dVar.E();
        } else {
            iY = dVar.y(fVar.R);
            iY2 = dVar.y(fVar.T);
            dVar.E();
        }
        return iY2 - iY;
    }

    public boolean a(w6.e eVar) {
        if (this.f86088a.contains(eVar)) {
            return false;
        }
        this.f86088a.add(eVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f86088a.size();
        if (this.f86093f != -1 && size > 0) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                o oVar = arrayList.get(i11);
                if (this.f86093f == oVar.f86089b) {
                    g(this.f86091d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f86089b;
    }

    public int d() {
        return this.f86091d;
    }

    public int f(p6.d dVar, int i11) {
        if (this.f86088a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f86088a, i11);
    }

    public void g(int i11, o oVar) {
        for (w6.e eVar : this.f86088a) {
            oVar.a(eVar);
            if (i11 == 0) {
                eVar.S0 = oVar.c();
            } else {
                eVar.T0 = oVar.c();
            }
        }
        this.f86093f = oVar.f86089b;
    }

    public void h(boolean z11) {
        this.f86090c = z11;
    }

    public void i(int i11) {
        this.f86091d = i11;
    }

    public String toString() {
        String str = e() + " [" + this.f86089b + "] <";
        Iterator<w6.e> it = this.f86088a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().v();
        }
        return str + " >";
    }
}
