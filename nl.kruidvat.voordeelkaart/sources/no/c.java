package no;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.h;

/* JADX INFO: compiled from: JsonReadContext.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final c f54962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected a f54963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected c f54964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f54965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected Object f54966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f54967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f54968j;

    public c(c cVar, int i11, a aVar, int i12, int i13, int i14) {
        this.f54962d = cVar;
        this.f54963e = aVar;
        this.f14826a = i12;
        this.f54967i = i13;
        this.f54968j = i14;
        this.f14827b = -1;
        this.f14828c = i11;
    }

    private void l(a aVar, String str) throws JsonProcessingException {
        if (aVar.c(str)) {
            Object objB = aVar.b();
            throw new JsonParseException(objB instanceof com.fasterxml.jackson.core.g ? (com.fasterxml.jackson.core.g) objB : null, "Duplicate field '" + str + "'");
        }
    }

    public static c p(a aVar) {
        return new c(null, 0, aVar, 0, 1, 0);
    }

    @Override // com.fasterxml.jackson.core.h
    public String b() {
        return this.f54965g;
    }

    @Override // com.fasterxml.jackson.core.h
    public Object c() {
        return this.f54966h;
    }

    @Override // com.fasterxml.jackson.core.h
    public void j(Object obj) {
        this.f54966h = obj;
    }

    public c m() {
        this.f54966h = null;
        return this.f54962d;
    }

    public c n(int i11, int i12) {
        c cVar = this.f54964f;
        if (cVar != null) {
            cVar.t(1, i11, i12);
            return cVar;
        }
        int i13 = this.f14828c + 1;
        a aVar = this.f54963e;
        c cVar2 = new c(this, i13, aVar == null ? null : aVar.a(), 1, i11, i12);
        this.f54964f = cVar2;
        return cVar2;
    }

    public c o(int i11, int i12) {
        c cVar = this.f54964f;
        if (cVar != null) {
            cVar.t(2, i11, i12);
            return cVar;
        }
        int i13 = this.f14828c + 1;
        a aVar = this.f54963e;
        c cVar2 = new c(this, i13, aVar == null ? null : aVar.a(), 2, i11, i12);
        this.f54964f = cVar2;
        return cVar2;
    }

    public boolean q() {
        int i11 = this.f14827b + 1;
        this.f14827b = i11;
        return this.f14826a != 0 && i11 > 0;
    }

    public a r() {
        return this.f54963e;
    }

    @Override // com.fasterxml.jackson.core.h
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c f() {
        return this.f54962d;
    }

    public void t(int i11, int i12, int i13) {
        this.f14826a = i11;
        this.f14827b = -1;
        this.f54967i = i12;
        this.f54968j = i13;
        this.f54965g = null;
        this.f54966h = null;
        a aVar = this.f54963e;
        if (aVar != null) {
            aVar.d();
        }
    }

    public void u(String str) throws JsonProcessingException {
        this.f54965g = str;
        a aVar = this.f54963e;
        if (aVar != null) {
            l(aVar, str);
        }
    }

    public com.fasterxml.jackson.core.f v(ko.e eVar) {
        return new com.fasterxml.jackson.core.f(eVar, -1L, this.f54967i, this.f54968j);
    }

    public c w(a aVar) {
        this.f54963e = aVar;
        return this;
    }
}
