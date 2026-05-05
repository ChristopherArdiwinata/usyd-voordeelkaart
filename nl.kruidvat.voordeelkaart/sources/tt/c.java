package tt;

import java.security.GeneralSecurityException;
import ot.b;
import st.g;
import st.i;

/* JADX INFO: compiled from: ChunkedHmacImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b.EnumC0911b f74188b = b.EnumC0911b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f74189a;

    public c(i iVar) throws GeneralSecurityException {
        if (!f74188b.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f74189a = iVar;
    }
}
