package tt;

import java.security.GeneralSecurityException;
import ot.b;
import st.g;

/* JADX INFO: compiled from: ChunkedAesCmacImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b.EnumC0911b f74186b = b.EnumC0911b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final st.a f74187a;

    public b(st.a aVar) throws GeneralSecurityException {
        if (!f74186b.a()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        this.f74187a = aVar;
    }
}
