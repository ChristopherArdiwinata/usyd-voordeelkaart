package io.grpc.okhttp.internal;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: Credentials.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static String a(String str, String str2) {
        try {
            return "Basic " + jf0.h.x((str + ":" + str2).getBytes("ISO-8859-1")).a();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}
