package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: GlideExperiments.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, Object> f14006a;

    /* JADX INFO: compiled from: GlideExperiments.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, Object> f14007a = new HashMap();

        a() {
        }

        e b() {
            return new e(this);
        }
    }

    e(a aVar) {
        this.f14006a = Collections.unmodifiableMap(new HashMap(aVar.f14007a));
    }

    public boolean a(Class<Object> cls) {
        return this.f14006a.containsKey(cls);
    }
}
