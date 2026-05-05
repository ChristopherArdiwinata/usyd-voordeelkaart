package kt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import kt.a0;

/* JADX INFO: compiled from: ChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f45620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yt.b f45621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yt.a f45622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f45623d;

    private y(a0 a0Var, yt.b bVar, yt.a aVar, Integer num) {
        this.f45620a = a0Var;
        this.f45621b = bVar;
        this.f45622c = aVar;
        this.f45623d = num;
    }

    public static y a(a0.a aVar, yt.b bVar, Integer num) throws GeneralSecurityException {
        a0.a aVar2 = a0.a.f45510d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bVar.b() == 32) {
            a0 a0VarA = a0.a(aVar);
            return new y(a0VarA, bVar, b(a0VarA, num), num);
        }
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + bVar.b());
    }

    private static yt.a b(a0 a0Var, Integer num) {
        if (a0Var.b() == a0.a.f45510d) {
            return yt.a.a(new byte[0]);
        }
        if (a0Var.b() == a0.a.f45509c) {
            return yt.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (a0Var.b() == a0.a.f45508b) {
            return yt.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + a0Var.b());
    }
}
