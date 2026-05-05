package com.google.android.gms.internal.measurement;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class nb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f15560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f15561b;

    static {
        Charset.forName("US-ASCII");
        f15560a = Charset.forName(Constants.ENCODING);
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f15561b = bArr;
        ByteBuffer.wrap(bArr);
        int i11 = ha.f15414a;
        try {
            new ga(bArr, 0, 0, false, null).c(0);
        } catch (zzmr e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    static Object a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }

    public static int b(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    static int c(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    static boolean d(jc jcVar) {
        if (jcVar instanceof q9) {
            throw null;
        }
        return false;
    }
}
