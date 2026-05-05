package l20;

import g20.i;
import g20.n;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: PDStream.java */
/* JADX INFO: loaded from: classes5.dex */
public class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f45775a;

    public h(n nVar) {
        this.f45775a = nVar;
    }

    public g20.g a() throws IOException {
        return this.f45775a.J2();
    }

    @Override // l20.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n d0() {
        return this.f45775a;
    }

    public List<i> c() {
        g20.b bVarP2 = this.f45775a.P2();
        if (bVarP2 instanceof i) {
            i iVar = (i) bVarP2;
            return new a(iVar, iVar, this.f45775a, i.f30973i5);
        }
        if (bVarP2 instanceof g20.a) {
            return ((g20.a) bVarP2).toList();
        }
        return null;
    }

    public int d() {
        return this.f45775a.c2(i.L6, 0);
    }

    public byte[] e() throws Throwable {
        g20.g gVarA;
        try {
            gVarA = a();
        } catch (Throwable th2) {
            th = th2;
            gVarA = null;
        }
        try {
            byte[] bArrE = i20.a.e(gVarA);
            if (gVarA != null) {
                gVarA.close();
            }
            return bArrE;
        } catch (Throwable th3) {
            th = th3;
            if (gVarA != null) {
                gVarA.close();
            }
            throw th;
        }
    }
}
