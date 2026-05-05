package com.google.firebase.firestore.local;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import pv.p;

/* JADX INFO: compiled from: MemoryIndexManager.java */
/* JADX INFO: loaded from: classes4.dex */
class m0 implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19229a = new a();

    /* JADX INFO: compiled from: MemoryIndexManager.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, HashSet<pv.t>> f19230a = new HashMap<>();

        a() {
        }

        boolean a(pv.t tVar) {
            vv.b.c(tVar.p() % 2 == 1, "Expected a collection path.", new Object[0]);
            String strL = tVar.l();
            pv.t tVarR = tVar.r();
            HashSet<pv.t> hashSet = this.f19230a.get(strL);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.f19230a.put(strL, hashSet);
            }
            return hashSet.add(tVarR);
        }

        List<pv.t> b(String str) {
            HashSet<pv.t> hashSet = this.f19230a.get(str);
            return hashSet != null ? new ArrayList(hashSet) : Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.firebase.firestore.local.m
    public String a() {
        return null;
    }

    @Override // com.google.firebase.firestore.local.m
    public p.a b(String str) {
        return p.a.f61962a;
    }

    @Override // com.google.firebase.firestore.local.m
    public void d(pv.t tVar) {
        this.f19229a.a(tVar);
    }

    @Override // com.google.firebase.firestore.local.m
    public List<pv.t> f(String str) {
        return this.f19229a.b(str);
    }

    @Override // com.google.firebase.firestore.local.m
    public void start() {
    }

    @Override // com.google.firebase.firestore.local.m
    public void c(cv.c<pv.k, pv.h> cVar) {
    }

    @Override // com.google.firebase.firestore.local.m
    public void e(String str, p.a aVar) {
    }
}
