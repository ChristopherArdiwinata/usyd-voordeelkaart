package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.o;
import i1.z1;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class IncorrectJpegMetadataQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f4069a = new HashSet(Arrays.asList("A24", "BEYOND0", "BEYOND2"));

    private boolean d(byte[] bArr) {
        byte b11;
        int i11 = 2;
        while (i11 + 4 <= bArr.length && (b11 = bArr[i11]) == -1) {
            if (b11 == -1 && bArr[i11 + 1] == -38) {
                return true;
            }
            i11 += (((bArr[i11 + 2] & 255) << 8) | (bArr[i11 + 3] & 255)) + 2;
        }
        return false;
    }

    private int e(byte[] bArr) {
        int i11 = 2;
        while (true) {
            int i12 = i11 + 1;
            if (i12 > bArr.length) {
                return -1;
            }
            if (bArr[i11] == -1 && bArr[i12] == -40) {
                return i11;
            }
            i11 = i12;
        }
    }

    private static boolean f() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f4069a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    static boolean h() {
        return f();
    }

    public byte[] g(o oVar) {
        int iE = 0;
        ByteBuffer byteBufferJ = oVar.O0()[0].j();
        byte[] bArr = new byte[byteBufferJ.capacity()];
        byteBufferJ.rewind();
        byteBufferJ.get(bArr);
        return (d(bArr) || (iE = e(bArr)) != -1) ? Arrays.copyOfRange(bArr, iE, byteBufferJ.limit()) : bArr;
    }
}
