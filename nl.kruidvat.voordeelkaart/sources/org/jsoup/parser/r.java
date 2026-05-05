package org.jsoup.parser;

import java.io.StringReader;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes6.dex */
public class r implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f58937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f58938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f58939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f58940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h0 f58941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ReentrantLock f58942f;

    public r(o0 o0Var) {
        this.f58940d = false;
        this.f58942f = new ReentrantLock();
        this.f58937a = o0Var;
        this.f58939c = o0Var.g();
        this.f58938b = p.c();
    }

    public static r e() {
        return new r(new m());
    }

    public static org.jsoup.nodes.f k(String str, String str2) {
        m mVar = new m();
        return mVar.o(new StringReader(str), str2, new r(mVar));
    }

    public static org.jsoup.nodes.f l(String str, String str2) {
        org.jsoup.nodes.f fVarE1 = org.jsoup.nodes.f.E1(str2);
        org.jsoup.nodes.m mVarC1 = fVarE1.C1();
        mVarC1.x0(m(str, mVarC1, str2));
        return fVarE1;
    }

    public static List<org.jsoup.nodes.t> m(String str, org.jsoup.nodes.m mVar, String str2) {
        m mVar2 = new m();
        return mVar2.p(new StringReader(str), mVar, str2, new r(mVar2));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r clone() {
        return new r(this);
    }

    public String b() {
        return d().f();
    }

    public p c() {
        return this.f58938b;
    }

    public o0 d() {
        return this.f58937a;
    }

    public boolean i() {
        return this.f58938b.b() > 0;
    }

    public boolean j() {
        return this.f58940d;
    }

    public q n() {
        return this.f58939c;
    }

    public h0 o() {
        if (this.f58941e == null) {
            this.f58941e = this.f58937a.h();
        }
        return this.f58941e;
    }

    private r(r rVar) {
        this.f58940d = false;
        this.f58942f = new ReentrantLock();
        this.f58937a = rVar.f58937a.l();
        this.f58938b = new p(rVar.f58938b);
        this.f58939c = new q(rVar.f58939c);
        this.f58940d = rVar.f58940d;
    }
}
