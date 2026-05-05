package jt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import wt.c0;
import wt.i0;

/* JADX INFO: compiled from: CryptoFormat.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f42678a = new byte[0];

    /* JADX INFO: compiled from: CryptoFormat.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42679a;

        static {
            int[] iArr = new int[i0.values().length];
            f42679a = iArr;
            try {
                iArr[i0.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42679a[i0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42679a[i0.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42679a[i0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static byte[] a(c0.c cVar) throws GeneralSecurityException {
        int i11 = a.f42679a[cVar.U().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return ByteBuffer.allocate(5).put((byte) 0).putInt(cVar.T()).array();
        }
        if (i11 == 3) {
            return ByteBuffer.allocate(5).put((byte) 1).putInt(cVar.T()).array();
        }
        if (i11 == 4) {
            return f42678a;
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }
}
