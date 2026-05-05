package com.neolane.android.v1;

import android.util.SparseArray;

/* JADX INFO: compiled from: NeolaneException.java */
/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<String> f21208a;

    public static String a(Integer num) {
        return b(num, "Unknow error ");
    }

    public static String b(Integer num, String str) {
        if (f21208a == null) {
            c();
        }
        return f21208a.get(num.intValue(), str);
    }

    private static void c() {
        SparseArray<String> sparseArray = new SparseArray<>();
        f21208a = sparseArray;
        sparseArray.put(1, "Neolane doesn't know this integration key (application uuid)");
        f21208a.put(2, "A parameter is missing");
        f21208a.put(3, "Internal error");
        f21208a.put(6, "Misformated request");
        f21208a.put(7, "The HTTP server returned an HTTP error code");
        f21208a.put(8, "The server returned a malformed response");
        f21208a.put(20, "Neolane marketing server host is missing");
        f21208a.put(21, "Neolane tracking server host is missing");
        f21208a.put(23, "Neolane integration key (application uuid) is missing");
        f21208a.put(30, "The request duration exceeded that of the timeout");
        f21208a.put(31, "The request was cancelled by the application");
        f21208a.put(32, "The request was interrupted by the application");
        f21208a.put(33, "Error during the request");
    }
}
