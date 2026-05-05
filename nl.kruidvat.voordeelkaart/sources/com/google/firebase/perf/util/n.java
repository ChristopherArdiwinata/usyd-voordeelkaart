package com.google.firebase.perf.util;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: URLWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f20017a;

    public n(URL url) {
        this.f20017a = url;
    }

    public URLConnection a() throws IOException {
        return this.f20017a.openConnection();
    }

    public String toString() {
        return this.f20017a.toString();
    }
}
