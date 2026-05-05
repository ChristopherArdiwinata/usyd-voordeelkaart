package m20;

import g20.d;
import g20.h;
import g20.i;
import l20.c;
import q20.b;
import s20.e;

/* JADX INFO: compiled from: PDBoxStyle.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f49005b = "S";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f49006c = "D";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f49007a;

    public a() {
        this.f49007a = new d();
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d d0() {
        return this.f49007a;
    }

    public s20.a b() {
        d dVar = this.f49007a;
        i iVar = i.A2;
        g20.a aVar = (g20.a) dVar.U1(iVar);
        if (aVar == null) {
            aVar = new g20.a();
            h hVar = h.f30875g;
            aVar.A0(hVar);
            aVar.A0(hVar);
            aVar.A0(hVar);
            this.f49007a.x2(iVar, aVar);
        }
        return new s20.a(aVar.Y1(), e.f67038b);
    }

    public String c() {
        return this.f49007a.j2(i.f31097t9, f49005b);
    }

    public float d() {
        return this.f49007a.Y1(i.f31034nb, 1.0f);
    }

    public b e() {
        d dVar = this.f49007a;
        i iVar = i.G3;
        g20.a aVar = (g20.a) dVar.U1(iVar);
        if (aVar == null) {
            aVar = new g20.a();
            aVar.A0(h.f30878j);
            this.f49007a.x2(iVar, aVar);
        }
        g20.a aVar2 = new g20.a();
        aVar2.A0(aVar);
        return new b(aVar2, 0);
    }

    public void f(s20.a aVar) {
        this.f49007a.x2(i.A2, aVar != null ? aVar.b() : null);
    }

    public void g(String str) {
        this.f49007a.C2(i.f31097t9, str);
    }

    public void h(float f11) {
        this.f49007a.t2(i.f31034nb, f11);
    }

    public void i(g20.a aVar) {
        if (aVar == null) {
            aVar = null;
        }
        this.f49007a.x2(i.G3, aVar);
    }

    public a(d dVar) {
        this.f49007a = dVar;
    }
}
