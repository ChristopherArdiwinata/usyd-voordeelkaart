package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

/* JADX INFO: compiled from: PDMarkInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f21640a;

    public c() {
        this.f21640a = new g20.d();
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f21640a;
    }

    public boolean b() {
        return this.f21640a.X0("Marked", false);
    }

    public boolean c() {
        return this.f21640a.X0("Suspects", false);
    }

    public void d(boolean z11) {
        this.f21640a.s2("Marked", z11);
    }

    public void e(boolean z11) {
        this.f21640a.s2("Suspects", false);
    }

    public void f(boolean z11) {
        this.f21640a.s2(j.f21649c, z11);
    }

    public boolean g() {
        return this.f21640a.X0(j.f21649c, false);
    }

    public c(g20.d dVar) {
        this.f21640a = dVar;
    }
}
