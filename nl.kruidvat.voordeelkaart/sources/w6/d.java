package w6;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p6.i;
import x6.o;

/* JADX INFO: compiled from: ConstraintAnchor.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f83068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f83069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f83070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f83071f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    p6.i f83074i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f83066a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f83072g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f83073h = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    public enum a {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, a aVar) {
        this.f83069d = eVar;
        this.f83070e = aVar;
    }

    public boolean a(d dVar, int i11) {
        return b(dVar, i11, Integer.MIN_VALUE, false);
    }

    public boolean b(d dVar, int i11, int i12, boolean z11) {
        if (dVar == null) {
            q();
            return true;
        }
        if (!z11 && !p(dVar)) {
            return false;
        }
        this.f83071f = dVar;
        if (dVar.f83066a == null) {
            dVar.f83066a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f83071f.f83066a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f83072g = i11;
        this.f83073h = i12;
        return true;
    }

    public void c(int i11, ArrayList<o> arrayList, o oVar) {
        HashSet<d> hashSet = this.f83066a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                x6.i.a(it.next().f83069d, i11, arrayList, oVar);
            }
        }
    }

    public HashSet<d> d() {
        return this.f83066a;
    }

    public int e() {
        if (this.f83068c) {
            return this.f83067b;
        }
        return 0;
    }

    public int f() {
        d dVar;
        if (this.f83069d.Z() == 8) {
            return 0;
        }
        return (this.f83073h == Integer.MIN_VALUE || (dVar = this.f83071f) == null || dVar.f83069d.Z() != 8) ? this.f83072g : this.f83073h;
    }

    public final d g() {
        switch (this.f83070e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f83069d.S;
            case TOP:
                return this.f83069d.T;
            case RIGHT:
                return this.f83069d.Q;
            case BOTTOM:
                return this.f83069d.R;
            default:
                throw new AssertionError(this.f83070e.name());
        }
    }

    public e h() {
        return this.f83069d;
    }

    public p6.i i() {
        return this.f83074i;
    }

    public d j() {
        return this.f83071f;
    }

    public a k() {
        return this.f83070e;
    }

    public boolean l() {
        HashSet<d> hashSet = this.f83066a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().g().o()) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        HashSet<d> hashSet = this.f83066a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.f83068c;
    }

    public boolean o() {
        return this.f83071f != null;
    }

    public boolean p(d dVar) {
        if (dVar == null) {
            return false;
        }
        a aVarK = dVar.k();
        a aVar = this.f83070e;
        if (aVarK == aVar) {
            return aVar != a.BASELINE || (dVar.h().d0() && h().d0());
        }
        switch (aVar) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z11 = aVarK == a.LEFT || aVarK == a.RIGHT;
                return dVar.h() instanceof h ? z11 || aVarK == a.CENTER_X : z11;
            case TOP:
            case BOTTOM:
                boolean z12 = aVarK == a.TOP || aVarK == a.BOTTOM;
                return dVar.h() instanceof h ? z12 || aVarK == a.CENTER_Y : z12;
            case BASELINE:
                return (aVarK == a.LEFT || aVarK == a.RIGHT) ? false : true;
            case CENTER:
                return (aVarK == a.BASELINE || aVarK == a.CENTER_X || aVarK == a.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(this.f83070e.name());
        }
    }

    public void q() {
        HashSet<d> hashSet;
        d dVar = this.f83071f;
        if (dVar != null && (hashSet = dVar.f83066a) != null) {
            hashSet.remove(this);
            if (this.f83071f.f83066a.size() == 0) {
                this.f83071f.f83066a = null;
            }
        }
        this.f83066a = null;
        this.f83071f = null;
        this.f83072g = 0;
        this.f83073h = Integer.MIN_VALUE;
        this.f83068c = false;
        this.f83067b = 0;
    }

    public void r() {
        this.f83068c = false;
        this.f83067b = 0;
    }

    public void s(p6.c cVar) {
        p6.i iVar = this.f83074i;
        if (iVar == null) {
            this.f83074i = new p6.i(i.a.UNRESTRICTED, null);
        } else {
            iVar.h();
        }
    }

    public void t(int i11) {
        this.f83067b = i11;
        this.f83068c = true;
    }

    public String toString() {
        return this.f83069d.v() + ":" + this.f83070e.toString();
    }

    public void u(int i11) {
        if (o()) {
            this.f83073h = i11;
        }
    }
}
