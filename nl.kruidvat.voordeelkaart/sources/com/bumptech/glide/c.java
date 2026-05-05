package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.b;
import com.bumptech.glide.e;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import nn.a;
import nn.i;
import xn.o;

/* JADX INFO: compiled from: GlideBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.j f13979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private mn.d f13980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private mn.b f13981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nn.h f13982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private on.a f13983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private on.a f13984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a.InterfaceC0862a f13985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private nn.i f13986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private xn.c f13987k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private o.b f13990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private on.a f13991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13992p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<ao.h<Object>> f13993q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, l<?, ?>> f13977a = new f2.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f13978b = new e.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f13988l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b.a f13989m = new a();

    /* JADX INFO: compiled from: GlideBuilder.java */
    class a implements b.a {
        a() {
        }

        @Override // com.bumptech.glide.b.a
        @NonNull
        public ao.i build() {
            return new ao.i();
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    static final class b {
        b() {
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class C0228c {
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class d {
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class e {
    }

    @NonNull
    com.bumptech.glide.b a(@NonNull Context context, List<yn.b> list, yn.a aVar) {
        if (this.f13983g == null) {
            this.f13983g = on.a.E();
        }
        if (this.f13984h == null) {
            this.f13984h = on.a.u();
        }
        if (this.f13991o == null) {
            this.f13991o = on.a.k();
        }
        if (this.f13986j == null) {
            this.f13986j = new i.a(context).a();
        }
        if (this.f13987k == null) {
            this.f13987k = new xn.e();
        }
        if (this.f13980d == null) {
            int iB = this.f13986j.b();
            if (iB > 0) {
                this.f13980d = new mn.j(iB);
            } else {
                this.f13980d = new mn.e();
            }
        }
        if (this.f13981e == null) {
            this.f13981e = new mn.i(this.f13986j.a());
        }
        if (this.f13982f == null) {
            this.f13982f = new nn.g(this.f13986j.d());
        }
        if (this.f13985i == null) {
            this.f13985i = new nn.f(context);
        }
        if (this.f13979c == null) {
            this.f13979c = new com.bumptech.glide.load.engine.j(this.f13982f, this.f13985i, this.f13984h, this.f13983g, on.a.I(), this.f13991o, this.f13992p);
        }
        List<ao.h<Object>> list2 = this.f13993q;
        if (list2 == null) {
            this.f13993q = Collections.EMPTY_LIST;
        } else {
            this.f13993q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.b(context, this.f13979c, this.f13982f, this.f13980d, this.f13981e, new o(this.f13990n), this.f13987k, this.f13988l, this.f13989m, this.f13977a, this.f13993q, list, aVar, this.f13978b.b());
    }

    void b(o.b bVar) {
        this.f13990n = bVar;
    }
}
