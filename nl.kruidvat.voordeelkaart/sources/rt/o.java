package rt;

import java.security.GeneralSecurityException;
import wt.i0;
import wt.y;

/* JADX INFO: compiled from: ProtoKeySerialization.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f66283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yt.a f66284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.crypto.tink.shaded.protobuf.h f66285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y.c f66286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i0 f66287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f66288f;

    private o(String str, com.google.crypto.tink.shaded.protobuf.h hVar, y.c cVar, i0 i0Var, Integer num) {
        this.f66283a = str;
        this.f66284b = s.e(str);
        this.f66285c = hVar;
        this.f66286d = cVar;
        this.f66287e = i0Var;
        this.f66288f = num;
    }

    public static o b(String str, com.google.crypto.tink.shaded.protobuf.h hVar, y.c cVar, i0 i0Var, Integer num) throws GeneralSecurityException {
        if (i0Var == i0.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new o(str, hVar, cVar, i0Var, num);
    }

    @Override // rt.q
    public yt.a a() {
        return this.f66284b;
    }

    public Integer c() {
        return this.f66288f;
    }

    public y.c d() {
        return this.f66286d;
    }

    public i0 e() {
        return this.f66287e;
    }

    public String f() {
        return this.f66283a;
    }

    public com.google.crypto.tink.shaded.protobuf.h g() {
        return this.f66285c;
    }
}
