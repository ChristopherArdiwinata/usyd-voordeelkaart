package k20;

import android.util.Log;
import g20.i;
import g20.k;
import g20.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PDPage.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements l20.c, d20.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f43016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f43017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f43018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l20.g f43019d;

    public d() {
        this(l20.g.f45765b);
    }

    private l20.g e(l20.g gVar) {
        l20.g gVarH = h();
        l20.g gVar2 = new l20.g();
        gVar2.i(Math.max(gVarH.d(), gVar.d()));
        gVar2.j(Math.max(gVarH.e(), gVar.e()));
        gVar2.k(Math.min(gVarH.f(), gVar.f()));
        gVar2.l(Math.min(gVarH.g(), gVar.g()));
        return gVar2;
    }

    @Override // d20.a
    public a30.c a() {
        return new a30.c();
    }

    @Override // d20.a
    public l20.g b() {
        return g();
    }

    @Override // d20.a
    public InputStream c() throws IOException {
        g20.b bVarU1 = this.f43016a.U1(i.f31133x3);
        if (bVarU1 instanceof n) {
            return ((n) bVarU1).J2();
        }
        if (bVarU1 instanceof g20.a) {
            g20.a aVar = (g20.a) bVarU1;
            if (aVar.size() > 0) {
                byte[] bArr = {10};
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < aVar.size(); i11++) {
                    g20.b bVarR1 = aVar.R1(i11);
                    if (bVarR1 instanceof n) {
                        arrayList.add(((n) bVarR1).J2());
                        arrayList.add(new ByteArrayInputStream(bArr));
                    }
                }
                return new SequenceInputStream(Collections.enumeration(arrayList));
            }
        }
        return new ByteArrayInputStream(new byte[0]);
    }

    @Override // d20.a
    public f d() {
        if (this.f43017b == null) {
            g20.b bVarH = e.h(this.f43016a, i.f30988j9);
            if (bVarH instanceof g20.d) {
                this.f43017b = new f((g20.d) bVarH, this.f43018c);
            }
        }
        return this.f43017b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).d0() == d0();
    }

    @Override // l20.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f43016a;
    }

    public l20.g g() {
        g20.b bVarH = e.h(this.f43016a, i.D3);
        return bVarH instanceof g20.a ? e(new l20.g((g20.a) bVarH)) : h();
    }

    public l20.g h() {
        if (this.f43019d == null) {
            g20.b bVarH = e.h(this.f43016a, i.f31008l7);
            if (bVarH instanceof g20.a) {
                this.f43019d = new l20.g((g20.a) bVarH);
            } else {
                Log.d("PdfBox-Android", "Can't find MediaBox, will use U.S. Letter");
                this.f43019d = l20.g.f45765b;
            }
        }
        return this.f43019d;
    }

    public int hashCode() {
        return this.f43016a.hashCode();
    }

    public int i() {
        g20.b bVarH = e.h(this.f43016a, i.f31043o9);
        if (!(bVarH instanceof k)) {
            return 0;
        }
        int iD0 = ((k) bVarH).D0();
        if (iD0 % 90 == 0) {
            return ((iD0 % 360) + 360) % 360;
        }
        return 0;
    }

    public List<y20.a> j() {
        g20.a aVar = (g20.a) this.f43016a.U1(i.f30903c2);
        if (aVar == null) {
            aVar = new g20.a();
        }
        ArrayList arrayList = new ArrayList(aVar.size());
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            g20.b bVarR1 = aVar.R1(i11);
            arrayList.add(bVarR1 instanceof g20.d ? new y20.a((g20.d) bVarR1) : null);
        }
        return new l20.a(arrayList, aVar);
    }

    public boolean k() {
        g20.b bVarU1 = this.f43016a.U1(i.f31133x3);
        return bVarU1 instanceof n ? ((n) bVarU1).size() > 0 : (bVarU1 instanceof g20.a) && ((g20.a) bVarU1).size() > 0;
    }

    public d(l20.g gVar) {
        g20.d dVar = new g20.d();
        this.f43016a = dVar;
        dVar.x2(i.Oa, i.f31009l8);
        dVar.y2(i.f31008l7, gVar);
    }

    public d(g20.d dVar) {
        this.f43016a = dVar;
    }

    d(g20.d dVar, h hVar) {
        this.f43016a = dVar;
        this.f43018c = hVar;
    }
}
