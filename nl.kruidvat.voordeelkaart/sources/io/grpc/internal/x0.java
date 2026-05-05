package io.grpc.internal;

import java.util.ArrayList;

/* JADX INFO: compiled from: InsightBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<String> f39582a = new ArrayList<>();

    public x0 a(Object obj) {
        this.f39582a.add(String.valueOf(obj));
        return this;
    }

    public x0 b(String str, Object obj) {
        this.f39582a.add(str + "=" + obj);
        return this;
    }

    public String toString() {
        return this.f39582a.toString();
    }
}
