package com.bumptech.glide.integration.okhttp3;

import androidx.annotation.NonNull;
import java.io.InputStream;
import jn.g;
import pn.h;
import pn.o;
import pn.p;
import pn.s;
import ve0.e;
import ve0.z;

/* JADX INFO: compiled from: OkHttpUrlLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements o<h, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f14013a;

    /* JADX INFO: compiled from: OkHttpUrlLoader.java */
    public static class a implements p<h, InputStream> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static volatile e.a f14014b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e.a f14015a;

        public a() {
            this(a());
        }

        private static e.a a() {
            if (f14014b == null) {
                synchronized (a.class) {
                    try {
                        if (f14014b == null) {
                            f14014b = new z();
                        }
                    } finally {
                    }
                }
            }
            return f14014b;
        }

        @Override // pn.p
        @NonNull
        public o<h, InputStream> c(s sVar) {
            return new b(this.f14015a);
        }

        public a(@NonNull e.a aVar) {
            this.f14015a = aVar;
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    public b(@NonNull e.a aVar) {
        this.f14013a = aVar;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> b(@NonNull h hVar, int i11, int i12, @NonNull g gVar) {
        return new o.a<>(hVar, new in.a(this.f14013a, hVar));
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull h hVar) {
        return true;
    }
}
