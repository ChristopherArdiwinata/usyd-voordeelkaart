package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: UUIDDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class n0 extends p<UUID> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f84463e;

    static {
        int[] iArr = new int[127];
        f84463e = iArr;
        Arrays.fill(iArr, -1);
        for (int i11 = 0; i11 < 10; i11++) {
            f84463e[i11 + 48] = i11;
        }
        for (int i12 = 0; i12 < 6; i12++) {
            int[] iArr2 = f84463e;
            int i13 = i12 + 10;
            iArr2[i12 + 97] = i13;
            iArr2[i12 + 65] = i13;
        }
    }

    public n0() {
        super(UUID.class);
    }

    private UUID c1(String str, ro.g gVar) throws IOException {
        return (UUID) gVar.p0(o(), str, "UUID has to be represented by standard 36-char representation", new Object[0]);
    }

    private UUID f1(byte[] bArr, ro.g gVar) throws JsonMappingException {
        if (bArr.length == 16) {
            return new UUID(h1(bArr, 0), h1(bArr, 8));
        }
        throw InvalidFormatException.y(gVar.Y(), "Can only construct UUIDs from byte[16]; got " + bArr.length + " bytes", bArr, o());
    }

    private static int g1(byte[] bArr, int i11) {
        return (bArr[i11 + 3] & 255) | (bArr[i11] << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    private static long h1(byte[] bArr, int i11) {
        return ((((long) g1(bArr, i11 + 4)) << 32) >>> 32) | (((long) g1(bArr, i11)) << 32);
    }

    int b1(String str, int i11, ro.g gVar, char c11) throws JsonMappingException {
        throw gVar.U0(str, o(), String.format("Non-hex character '%c' (value 0x%s), not valid for UUID String", Character.valueOf(c11), Integer.toHexString(c11)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // wo.p
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public UUID T0(String str, ro.g gVar) throws IOException {
        if (str.length() != 36) {
            return str.length() == 24 ? f1(com.fasterxml.jackson.core.b.a().f(str), gVar) : c1(str, gVar);
        }
        if (str.charAt(8) != '-' || str.charAt(13) != '-' || str.charAt(18) != '-' || str.charAt(23) != '-') {
            c1(str, gVar);
        }
        return new UUID((((long) j1(str, 0, gVar)) << 32) + ((((long) k1(str, 9, gVar)) << 16) | ((long) k1(str, 14, gVar))), ((((long) j1(str, 28, gVar)) << 32) >>> 32) | (((long) (k1(str, 24, gVar) | (k1(str, 19, gVar) << 16))) << 32));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // wo.p
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public UUID U0(Object obj, ro.g gVar) throws IOException {
        return obj instanceof byte[] ? f1((byte[]) obj, gVar) : (UUID) super.U0(obj, gVar);
    }

    int i1(String str, int i11, ro.g gVar) throws JsonMappingException {
        char cCharAt = str.charAt(i11);
        int i12 = i11 + 1;
        char cCharAt2 = str.charAt(i12);
        if (cCharAt <= 127 && cCharAt2 <= 127) {
            int[] iArr = f84463e;
            int i13 = iArr[cCharAt2] | (iArr[cCharAt] << 4);
            if (i13 >= 0) {
                return i13;
            }
        }
        return (cCharAt > 127 || f84463e[cCharAt] < 0) ? b1(str, i11, gVar, cCharAt) : b1(str, i12, gVar, cCharAt2);
    }

    int j1(String str, int i11, ro.g gVar) throws JsonMappingException {
        return (i1(str, i11, gVar) << 24) + (i1(str, i11 + 2, gVar) << 16) + (i1(str, i11 + 4, gVar) << 8) + i1(str, i11 + 6, gVar);
    }

    @Override // ro.l
    public Object k(ro.g gVar) {
        return new UUID(0L, 0L);
    }

    int k1(String str, int i11, ro.g gVar) throws JsonMappingException {
        return (i1(str, i11, gVar) << 8) + i1(str, i11 + 2, gVar);
    }
}
