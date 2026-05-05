package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.b;
import np.j;
import p30.h;
import ww.ApplicationInfo;
import ww.SessionData;
import ww.a0;
import ww.b0;
import ww.f0;
import ww.g0;
import ww.i;
import ww.l;
import ww.l0;
import ww.m0;
import ww.n0;
import ww.o0;
import ww.q0;
import ww.r0;
import ww.s;
import ww.s0;
import ww.t0;
import ww.u0;
import ww.w0;
import ww.y0;
import zw.SessionConfigs;
import zw.k;
import zw.m;
import zw.n;

/* JADX INFO: compiled from: DaggerFirebaseSessionsComponent.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: compiled from: DaggerFirebaseSessionsComponent.java */
    private static final class b implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f20204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h f20205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f20206c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.firebase.f f20207d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private zv.e f20208e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private yv.b<j> f20209f;

        private b() {
        }

        @Override // com.google.firebase.sessions.b.a
        public com.google.firebase.sessions.b build() {
            yw.d.a(this.f20204a, Context.class);
            yw.d.a(this.f20205b, h.class);
            yw.d.a(this.f20206c, h.class);
            yw.d.a(this.f20207d, com.google.firebase.f.class);
            yw.d.a(this.f20208e, zv.e.class);
            yw.d.a(this.f20209f, yv.b.class);
            return new c(this.f20204a, this.f20205b, this.f20206c, this.f20207d, this.f20208e, this.f20209f);
        }

        @Override // com.google.firebase.sessions.b.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b f(Context context) {
            this.f20204a = (Context) yw.d.b(context);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b c(h hVar) {
            this.f20205b = (h) yw.d.b(hVar);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b d(h hVar) {
            this.f20206c = (h) yw.d.b(hVar);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b e(com.google.firebase.f fVar) {
            this.f20207d = (com.google.firebase.f) yw.d.b(fVar);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public b b(zv.e eVar) {
            this.f20208e = (zv.e) yw.d.b(eVar);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b a(yv.b<j> bVar) {
            this.f20209f = (yv.b) yw.d.b(bVar);
            return this;
        }
    }

    /* JADX INFO: compiled from: DaggerFirebaseSessionsComponent.java */
    private static final class c implements com.google.firebase.sessions.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f20210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private yw.e<com.google.firebase.f> f20211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private yw.e<Context> f20212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private yw.e<zw.b> f20213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private yw.e<w0> f20214e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private yw.e<zv.e> f20215f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private yw.e<ApplicationInfo> f20216g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private yw.e<h> f20217h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private yw.e<zw.e> f20218i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private yw.e<h> f20219j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private yw.e<DataStore<SessionConfigs>> f20220k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private yw.e<m> f20221l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private yw.e<zw.d> f20222m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private yw.e<zw.j> f20223n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private yw.e<y0> f20224o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private yw.e<n0> f20225p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private yw.e<yv.b<j>> f20226q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private yw.e<ww.g> f20227r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private yw.e<l0> f20228s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private yw.e<f0> f20229t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private yw.e<DataStore<SessionData>> f20230u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private yw.e<a0> f20231v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private yw.e<t0> f20232w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private yw.e<q0> f20233x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private yw.e<l> f20234y;

        private void c(Context context, h hVar, h hVar2, com.google.firebase.f fVar, zv.e eVar, yv.b<j> bVar) {
            this.f20211b = yw.c.a(fVar);
            yw.b bVarA = yw.c.a(context);
            this.f20212c = bVarA;
            this.f20213d = yw.a.a(zw.c.a(bVarA));
            this.f20214e = yw.a.a(f.a());
            this.f20215f = yw.c.a(eVar);
            this.f20216g = yw.a.a(com.google.firebase.sessions.c.b(this.f20211b));
            yw.b bVarA2 = yw.c.a(hVar2);
            this.f20217h = bVarA2;
            this.f20218i = yw.a.a(zw.f.a(this.f20216g, bVarA2));
            this.f20219j = yw.c.a(hVar);
            yw.e<DataStore<SessionConfigs>> eVarA = yw.a.a(d.a(this.f20212c, this.f20217h));
            this.f20220k = eVarA;
            yw.e<m> eVarA2 = yw.a.a(n.a(this.f20219j, this.f20214e, eVarA));
            this.f20221l = eVarA2;
            yw.e<zw.d> eVarA3 = yw.a.a(zw.g.a(this.f20214e, this.f20215f, this.f20216g, this.f20218i, eVarA2));
            this.f20222m = eVarA3;
            this.f20223n = yw.a.a(k.a(this.f20213d, eVarA3));
            yw.e<y0> eVarA4 = yw.a.a(g.a());
            this.f20224o = eVarA4;
            this.f20225p = yw.a.a(o0.a(this.f20214e, eVarA4));
            yw.b bVarA3 = yw.c.a(bVar);
            this.f20226q = bVarA3;
            yw.e<ww.g> eVarA5 = yw.a.a(i.a(bVarA3));
            this.f20227r = eVarA5;
            this.f20228s = yw.a.a(m0.a(this.f20211b, this.f20215f, this.f20223n, eVarA5, this.f20219j));
            yw.e<f0> eVarA6 = yw.a.a(g0.a(this.f20225p));
            this.f20229t = eVarA6;
            this.f20230u = yw.a.a(e.a(this.f20212c, this.f20217h, eVarA6));
            yw.e<a0> eVarA7 = yw.a.a(b0.a(this.f20212c, this.f20224o));
            this.f20231v = eVarA7;
            yw.e<t0> eVarA8 = yw.a.a(u0.a(this.f20223n, this.f20225p, this.f20228s, this.f20214e, this.f20230u, eVarA7, this.f20219j));
            this.f20232w = eVarA8;
            yw.e<q0> eVarA9 = yw.a.a(r0.a(eVarA8));
            this.f20233x = eVarA9;
            this.f20234y = yw.a.a(s.a(this.f20211b, this.f20223n, this.f20219j, eVarA9));
        }

        @Override // com.google.firebase.sessions.b
        public s0 a() {
            return this.f20232w.get();
        }

        @Override // com.google.firebase.sessions.b
        public l b() {
            return this.f20234y.get();
        }

        private c(Context context, h hVar, h hVar2, com.google.firebase.f fVar, zv.e eVar, yv.b<j> bVar) {
            this.f20210a = this;
            c(context, hVar, hVar2, fVar, eVar, bVar);
        }
    }

    public static b.a a() {
        return new b();
    }
}
