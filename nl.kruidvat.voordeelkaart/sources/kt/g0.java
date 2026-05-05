package kt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import kt.i0;

/* JADX INFO: compiled from: XChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f45537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yt.b f45538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yt.a f45539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f45540d;

    private g0(i0 i0Var, yt.b bVar, yt.a aVar, Integer num) {
        this.f45537a = i0Var;
        this.f45538b = bVar;
        this.f45539c = aVar;
        this.f45540d = num;
    }

    public static g0 a(i0.a aVar, yt.b bVar, Integer num) throws GeneralSecurityException {
        i0.a aVar2 = i0.a.f45558d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bVar.b() == 32) {
            i0 i0VarA = i0.a(aVar);
            return new g0(i0VarA, bVar, b(i0VarA, num), num);
        }
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + bVar.b());
    }

    private static yt.a b(i0 i0Var, Integer num) {
        if (i0Var.b() == i0.a.f45558d) {
            return yt.a.a(new byte[0]);
        }
        if (i0Var.b() == i0.a.f45557c) {
            return yt.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (i0Var.b() == i0.a.f45556b) {
            return yt.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + i0Var.b());
    }
}
