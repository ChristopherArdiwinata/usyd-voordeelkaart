package q20;

import g20.k;
import java.io.IOException;
import o20.q;
import o20.s;

/* JADX INFO: compiled from: PDFontSetting.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g20.a f62385a;

    public a(g20.a aVar) {
        this.f62385a = aVar;
    }

    public q a() throws IOException {
        g20.b bVarR1 = this.f62385a.R1(0);
        if (bVarR1 instanceof g20.d) {
            return s.b((g20.d) bVarR1);
        }
        return null;
    }

    public float b() {
        return ((k) this.f62385a.X0(1)).r0();
    }

    @Override // l20.c
    public g20.b d0() {
        return this.f62385a;
    }
}
