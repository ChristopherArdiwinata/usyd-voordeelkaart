package com.tom_roush.pdfbox.pdmodel.documentinterchange.markedcontent;

import g20.d;
import g20.i;
import l20.c;

/* JADX INFO: compiled from: PDPropertyList.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final d f21656a;

    protected b() {
        this.f21656a = new d();
    }

    public static b a(d dVar) {
        g20.b bVarF2 = dVar.f2(i.Oa);
        return i.M7.equals(bVarF2) ? new v20.a(dVar) : i.O7.equals(bVarF2) ? new v20.b(dVar) : new b(dVar);
    }

    @Override // l20.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d d0() {
        return this.f21656a;
    }

    protected b(d dVar) {
        this.f21656a = dVar;
    }
}
