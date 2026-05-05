package eh0;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f26584d = new c("dilithium2", 2, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f26585e = new c("dilithium3", 3, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f26586f = new c("dilithium5", 5, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26589c;

    private c(String str, int i11, boolean z11) {
        this.f26588b = str;
        this.f26587a = i11;
        this.f26589c = z11;
    }

    a a(SecureRandom secureRandom) {
        return new a(this.f26587a, secureRandom, this.f26589c);
    }

    public String b() {
        return this.f26588b;
    }
}
