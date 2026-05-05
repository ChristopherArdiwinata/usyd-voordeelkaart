package ip;

import com.fasterxml.jackson.core.JsonProcessingException;

/* JADX INFO: compiled from: TokenBufferReadContext.java */
/* JADX INFO: loaded from: classes4.dex */
public class c0 extends com.fasterxml.jackson.core.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.h f39903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.f f39904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f39905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Object f39906g;

    protected c0(com.fasterxml.jackson.core.h hVar, ko.e eVar) {
        super(hVar);
        this.f39903d = hVar.f();
        this.f39905f = hVar.b();
        this.f39906g = hVar.c();
        if (hVar instanceof no.c) {
            this.f39904e = ((no.c) hVar).v(eVar);
        } else {
            this.f39904e = com.fasterxml.jackson.core.f.f14817g;
        }
    }

    public static c0 n(com.fasterxml.jackson.core.h hVar) {
        return hVar == null ? new c0() : new c0(hVar, ko.e.q());
    }

    @Override // com.fasterxml.jackson.core.h
    public String b() {
        return this.f39905f;
    }

    @Override // com.fasterxml.jackson.core.h
    public Object c() {
        return this.f39906g;
    }

    @Override // com.fasterxml.jackson.core.h
    public com.fasterxml.jackson.core.h f() {
        return this.f39903d;
    }

    @Override // com.fasterxml.jackson.core.h
    public void j(Object obj) {
        this.f39906g = obj;
    }

    public c0 l() {
        this.f14827b++;
        return new c0(this, 1, -1);
    }

    public c0 m() {
        this.f14827b++;
        return new c0(this, 2, -1);
    }

    public c0 o() {
        com.fasterxml.jackson.core.h hVar = this.f39903d;
        return hVar instanceof c0 ? (c0) hVar : hVar == null ? new c0() : new c0(hVar, this.f39904e);
    }

    public void p(String str) throws JsonProcessingException {
        this.f39905f = str;
    }

    public void q() {
        this.f14827b++;
    }

    protected c0(com.fasterxml.jackson.core.h hVar, com.fasterxml.jackson.core.f fVar) {
        super(hVar);
        this.f39903d = hVar.f();
        this.f39905f = hVar.b();
        this.f39906g = hVar.c();
        this.f39904e = fVar;
    }

    protected c0() {
        super(0, -1);
        this.f39903d = null;
        this.f39904e = com.fasterxml.jackson.core.f.f14817g;
    }

    protected c0(c0 c0Var, int i11, int i12) {
        super(i11, i12);
        this.f39903d = c0Var;
        this.f39904e = c0Var.f39904e;
    }
}
