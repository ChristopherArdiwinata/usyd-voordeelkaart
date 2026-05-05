package x10;

import java.io.IOException;

/* JADX INFO: compiled from: OpenTypeFont.java */
/* JADX INFO: loaded from: classes5.dex */
public class w extends g0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f85286h;

    w(c0 c0Var) {
        super(c0Var);
    }

    @Override // x10.g0
    public i A() throws IOException {
        if (this.f85286h) {
            throw new UnsupportedOperationException("OTF fonts do not have a glyf table");
        }
        return super.A();
    }

    @Override // x10.g0
    void R1(float f11) {
        this.f85286h = Float.floatToIntBits(f11) == 1184802985;
        super.R1(f11);
    }

    public b S1() throws IOException {
        if (this.f85286h) {
            return (b) r0("CFF ");
        }
        throw new UnsupportedOperationException("TTF fonts do not have a CFF table");
    }

    public boolean T1() {
        return this.f85122d.containsKey("CFF ");
    }
}
