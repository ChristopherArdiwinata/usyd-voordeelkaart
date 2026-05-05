package com.google.firebase.firestore.remote;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public final class BloomFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.protobuf.i f19425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MessageDigest f19427d;

    public static final class BloomFilterCreateException extends Exception {
        public BloomFilterCreateException(String str) {
            super(str);
        }
    }

    public BloomFilter(@NonNull com.google.protobuf.i iVar, int i11, int i12) {
        if (i11 < 0 || i11 >= 8) {
            throw new IllegalArgumentException("Invalid padding: " + i11);
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Invalid hash count: " + i12);
        }
        if (iVar.size() > 0 && i12 == 0) {
            throw new IllegalArgumentException("Invalid hash count: " + i12);
        }
        if (iVar.size() == 0 && i11 != 0) {
            throw new IllegalArgumentException("Expected padding of 0 when bitmap length is 0, but got " + i11);
        }
        this.f19425b = iVar;
        this.f19426c = i12;
        this.f19424a = (iVar.size() * 8) - i11;
        this.f19427d = b();
    }

    public static BloomFilter a(@NonNull com.google.protobuf.i iVar, int i11, int i12) throws BloomFilterCreateException {
        if (i11 < 0 || i11 >= 8) {
            throw new BloomFilterCreateException("Invalid padding: " + i11);
        }
        if (i12 < 0) {
            throw new BloomFilterCreateException("Invalid hash count: " + i12);
        }
        if (iVar.size() > 0 && i12 == 0) {
            throw new BloomFilterCreateException("Invalid hash count: " + i12);
        }
        if (iVar.size() != 0 || i11 == 0) {
            return new BloomFilter(iVar, i11, i12);
        }
        throw new BloomFilterCreateException("Expected padding of 0 when bitmap length is 0, but got " + i11);
    }

    @NonNull
    private static MessageDigest b() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException("Missing MD5 MessageDigest provider: ", e11);
        }
    }

    private int d(long j11, long j12, int i11) {
        return (int) i(j11 + (j12 * ((long) i11)), this.f19424a);
    }

    private static long e(@NonNull byte[] bArr, int i11) {
        long j11 = 0;
        for (int i12 = 0; i12 < 8; i12++) {
            j11 |= (((long) bArr[i11 + i12]) & 255) << (i12 * 8);
        }
        return j11;
    }

    private boolean f(int i11) {
        return ((1 << (i11 % 8)) & this.f19425b.d(i11 / 8)) != 0;
    }

    @NonNull
    private byte[] g(@NonNull String str) {
        return this.f19427d.digest(str.getBytes(StandardCharsets.UTF_8));
    }

    private static long i(long j11, long j12) {
        long j13 = j11 - ((((j11 >>> 1) / j12) << 1) * j12);
        if (j13 < j12) {
            j12 = 0;
        }
        return j13 - j12;
    }

    int c() {
        return this.f19424a;
    }

    public boolean h(@NonNull String str) {
        if (this.f19424a == 0) {
            return false;
        }
        byte[] bArrG = g(str);
        if (bArrG.length != 16) {
            throw new RuntimeException("Invalid md5 hash array length: " + bArrG.length + " (expected 16)");
        }
        long jE = e(bArrG, 0);
        long jE2 = e(bArrG, 8);
        for (int i11 = 0; i11 < this.f19426c; i11++) {
            if (!f(d(jE, jE2, i11))) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "BloomFilter{hashCount=" + this.f19426c + ", size=" + this.f19424a + ", bitmap=\"" + Base64.encodeToString(this.f19425b.G(), 2) + "\"}";
    }
}
