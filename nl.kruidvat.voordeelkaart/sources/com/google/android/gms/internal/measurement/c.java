package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f15242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f15243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f15244c;

    public c() {
        this.f15242a = new b("", 0L, null);
        this.f15243b = new b("", 0L, null);
        this.f15244c = new ArrayList();
    }

    public final b a() {
        return this.f15242a;
    }

    public final void b(b bVar) {
        this.f15242a = bVar;
        this.f15243b = bVar.clone();
        this.f15244c.clear();
    }

    public final b c() {
        return this.f15243b;
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        c cVar = new c(this.f15242a.clone());
        Iterator it = this.f15244c.iterator();
        while (it.hasNext()) {
            cVar.f15244c.add(((b) it.next()).clone());
        }
        return cVar;
    }

    public final void d(b bVar) {
        this.f15243b = bVar;
    }

    public final void e(String str, long j11, Map map) {
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, b.h(str2, this.f15242a.e(str2), map.get(str2)));
        }
        this.f15244c.add(new b(str, j11, map2));
    }

    public final List f() {
        return this.f15244c;
    }

    public c(b bVar) {
        this.f15242a = bVar;
        this.f15243b = bVar.clone();
        this.f15244c = new ArrayList();
    }
}
