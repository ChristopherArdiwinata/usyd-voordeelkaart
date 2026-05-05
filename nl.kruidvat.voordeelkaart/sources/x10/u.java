package x10;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: OTFParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends d0 {
    public u(boolean z11) {
        this(z11, false);
    }

    @Override // x10.d0
    protected boolean a() {
        return true;
    }

    @Override // x10.d0
    protected e0 g(g0 g0Var, String str) {
        return (str.equals("BASE") || str.equals("GDEF") || str.equals("GPOS") || str.equals("GSUB") || str.equals("JSTF")) ? new v(g0Var) : str.equals("CFF ") ? new b(g0Var) : super.g(g0Var, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x10.d0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public w b(c0 c0Var) {
        return new w(c0Var);
    }

    @Override // x10.d0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public w c(File file) throws IOException {
        return (w) super.c(file);
    }

    @Override // x10.d0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public w d(InputStream inputStream) throws IOException {
        return (w) super.d(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x10.d0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public w e(c0 c0Var) throws IOException {
        return (w) super.e(c0Var);
    }

    public u(boolean z11, boolean z12) {
        super(z11, z12);
    }
}
