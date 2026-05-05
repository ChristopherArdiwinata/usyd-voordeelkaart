package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Revisions.java */
/* JADX INFO: loaded from: classes5.dex */
public class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<T> f21651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Integer> f21652b;

    private List<T> c() {
        if (this.f21651a == null) {
            this.f21651a = new ArrayList();
        }
        return this.f21651a;
    }

    private List<Integer> e() {
        if (this.f21652b == null) {
            this.f21652b = new ArrayList();
        }
        return this.f21652b;
    }

    public void a(T t11, int i11) {
        c().add(t11);
        e().add(Integer.valueOf(i11));
    }

    public T b(int i11) {
        return c().get(i11);
    }

    public int d(int i11) {
        return e().get(i11).intValue();
    }

    protected void f(T t11, int i11) {
        int iIndexOf = c().indexOf(t11);
        if (iIndexOf > -1) {
            e().set(iIndexOf, Integer.valueOf(i11));
        }
    }

    public int g() {
        return c().size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < c().size(); i11++) {
            if (i11 > 0) {
                sb2.append("; ");
            }
            sb2.append("object=");
            sb2.append(c().get(i11));
            sb2.append(", revisionNumber=");
            sb2.append(d(i11));
        }
        return sb2.toString();
    }
}
