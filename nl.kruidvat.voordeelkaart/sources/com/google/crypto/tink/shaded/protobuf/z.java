package com.google.crypto.tink.shaded.protobuf;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f18937a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f18938b = Charset.forName(Constants.ENCODING);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f18939c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f18940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f18941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.i f18942f;

    /* JADX INFO: compiled from: Internal.java */
    public interface a extends i<Boolean> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface b extends i<Double> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface d<T extends c> {
        T findValueByNumber(int i11);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface e {
        boolean isInRange(int i11);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface f extends i<Float> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface g extends i<Integer> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface h extends i<Long> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface i<E> extends List<E>, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        i<E> mutableCopyWithCapacity(int i11);
    }

    static {
        byte[] bArr = new byte[0];
        f18940d = bArr;
        f18941e = ByteBuffer.wrap(bArr);
        f18942f = com.google.crypto.tink.shaded.protobuf.i.h(bArr);
    }

    static <T> T a(T t11) {
        t11.getClass();
        return t11;
    }

    static <T> T b(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i11, int i12) {
        int i13 = i(i12, bArr, i11, i12);
        if (i13 == 0) {
            return 1;
        }
        return i13;
    }

    public static int f(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    public static boolean g(byte[] bArr) {
        return p1.m(bArr);
    }

    static Object h(Object obj, Object obj2) {
        return ((p0) obj).toBuilder().A0((p0) obj2).buildPartial();
    }

    static int i(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    public static String j(byte[] bArr) {
        return new String(bArr, f18938b);
    }
}
