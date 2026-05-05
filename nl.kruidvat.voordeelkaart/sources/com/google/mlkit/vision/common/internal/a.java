package com.google.mlkit.vision.common.internal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kq.q;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f20262a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public static class C0272a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f20263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final yv.b f20264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f20265c;

        final int a() {
            return this.f20265c;
        }

        final yv.b b() {
            return this.f20264b;
        }

        final Class c() {
            return this.f20263a;
        }
    }

    a(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0272a c0272a = (C0272a) it.next();
            Class clsC = c0272a.c();
            if (!this.f20262a.containsKey(clsC) || c0272a.a() >= ((Integer) q.l((Integer) map.get(clsC))).intValue()) {
                this.f20262a.put(clsC, c0272a.b());
                map.put(clsC, Integer.valueOf(c0272a.a()));
            }
        }
    }
}
