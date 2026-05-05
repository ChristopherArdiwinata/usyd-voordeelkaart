package w20;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import l20.g;

/* JADX INFO: compiled from: PDGraphicsState.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements Cloneable {
    private boolean A;
    private boolean B;
    private boolean C;
    private double D;
    private g20.b E;
    private double F;
    private double H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f82451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Path> f82452b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Path, Region> f82453c = new IdentityHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a30.c f82454d = new a30.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s20.a f82455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s20.a f82456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s20.b f82457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private s20.b f82458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f82459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f82460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint.Cap f82461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Paint.Join f82462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f82463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private q20.b f82464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e f82465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f82466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private r20.a f82467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c f82468r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private double f82469x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private double f82470y;

    public b(g gVar) {
        s20.d dVar = s20.d.f67036b;
        this.f82455e = dVar.c();
        this.f82456f = dVar.c();
        this.f82457g = dVar;
        this.f82458h = dVar;
        this.f82459i = new d();
        this.f82460j = 1.0f;
        this.f82461k = Paint.Cap.BUTT;
        this.f82462l = Paint.Join.MITER;
        this.f82463m = 10.0f;
        this.f82464n = new q20.b();
        this.f82466p = false;
        this.f82467q = r20.a.f64450a;
        this.f82469x = 1.0d;
        this.f82470y = 1.0d;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = 0.0d;
        this.E = null;
        this.F = 1.0d;
        this.H = 0.0d;
        this.f82452b.add(gVar.m());
    }

    private void e(Path path, boolean z11) {
        if (!this.f82451a) {
            this.f82452b = new ArrayList(this.f82452b);
            this.f82451a = true;
        }
        List<Path> list = this.f82452b;
        if (z11) {
            path = new Path(path);
        }
        list.add(path);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.f82459i = this.f82459i.clone();
            bVar.f82454d = this.f82454d.clone();
            bVar.f82455e = this.f82455e;
            bVar.f82456f = this.f82456f;
            bVar.f82464n = this.f82464n;
            bVar.f82452b = this.f82452b;
            bVar.f82453c = this.f82453c;
            bVar.f82451a = false;
            return bVar;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    public a30.c b() {
        return this.f82454d;
    }

    public d c() {
        return this.f82459i;
    }

    public void d(Path path) {
        e(path, true);
    }

    public void i(double d11) {
        this.f82469x = d11;
    }

    public void j(boolean z11) {
        this.A = z11;
    }

    public void k(r20.a aVar) {
        this.f82467q = aVar;
    }

    public void l(double d11) {
        this.F = d11;
    }

    public void m(Paint.Cap cap) {
        this.f82461k = cap;
    }

    public void n(q20.b bVar) {
        this.f82464n = bVar;
    }

    public void o(Paint.Join join) {
        this.f82462l = join;
    }

    public void p(float f11) {
        this.f82460j = f11;
    }

    public void q(float f11) {
        this.f82463m = f11;
    }

    public void r(double d11) {
        this.f82470y = d11;
    }

    public void s(boolean z11) {
        this.C = z11;
    }

    public void t(boolean z11) {
        this.B = z11;
    }

    public void u(double d11) {
        this.D = d11;
    }

    public void v(e eVar) {
        this.f82465o = eVar;
    }

    public void w(double d11) {
        this.H = d11;
    }

    public void x(c cVar) {
        this.f82468r = cVar;
    }

    public void y(boolean z11) {
        this.f82466p = z11;
    }

    public void z(g20.b bVar) {
        this.E = bVar;
    }
}
