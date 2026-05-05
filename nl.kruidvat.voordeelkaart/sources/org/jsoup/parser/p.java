package org.jsoup.parser;

import java.util.ArrayList;

/* JADX INFO: compiled from: ParseErrorList.java */
/* JADX INFO: loaded from: classes6.dex */
public class p extends ArrayList<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f58931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58932b;

    p(int i11, int i12) {
        super(i11);
        this.f58931a = i11;
        this.f58932b = i12;
    }

    public static p c() {
        return new p(0, 0);
    }

    boolean a() {
        return size() < this.f58932b;
    }

    int b() {
        return this.f58932b;
    }

    @Override // java.util.ArrayList
    public Object clone() {
        return super.clone();
    }

    p(p pVar) {
        this(pVar.f58931a, pVar.f58932b);
    }
}
