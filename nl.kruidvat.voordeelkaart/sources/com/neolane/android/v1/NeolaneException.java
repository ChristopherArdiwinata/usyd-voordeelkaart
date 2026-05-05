package com.neolane.android.v1;

/* JADX INFO: loaded from: classes4.dex */
public class NeolaneException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21207b;

    public NeolaneException(int i11) {
        super(a.a(Integer.valueOf(i11)));
        this.f21206a = i11;
    }

    public NeolaneException(int i11, String str) {
        this.f21206a = i11;
        this.f21207b = str;
    }
}
