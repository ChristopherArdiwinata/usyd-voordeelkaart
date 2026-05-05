package p50;

import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import l30.s;
import l30.z;
import o50.n;

/* JADX INFO: compiled from: readPackageFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final s<n, a> a(InputStream inputStream) {
        n nVarS;
        kotlin.jvm.internal.s.i(inputStream, "<this>");
        try {
            a aVarA = a.f60986g.a(inputStream);
            if (aVarA.h()) {
                f fVarD = f.d();
                b.a(fVarD);
                nVarS = n.S(inputStream, fVarD);
            } else {
                nVarS = null;
            }
            s<n, a> sVarA = z.a(nVarS, aVarA);
            v30.b.a(inputStream, null);
            return sVarA;
        } finally {
        }
    }
}
