package com.caverock.androidsvg;

import com.caverock.androidsvg.b;
import com.caverock.androidsvg.g;

/* JADX INFO: compiled from: RenderOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b.r f14439a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f14440b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f14441c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g.b f14442d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f14443e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g.b f14444f = null;

    public f a(String str) {
        this.f14439a = new b(b.u.RenderOptions).d(str);
        return this;
    }

    public boolean b() {
        b.r rVar = this.f14439a;
        return rVar != null && rVar.f() > 0;
    }

    public boolean c() {
        return this.f14440b != null;
    }

    public boolean d() {
        return this.f14441c != null;
    }

    public boolean e() {
        return this.f14443e != null;
    }

    public boolean f() {
        return this.f14442d != null;
    }

    public boolean g() {
        return this.f14444f != null;
    }

    public f h(float f11, float f12, float f13, float f14) {
        this.f14444f = new g.b(f11, f12, f13, f14);
        return this;
    }
}
