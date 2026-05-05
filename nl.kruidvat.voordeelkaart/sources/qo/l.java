package qo;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: MinimalPrettyPrinter.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements com.fasterxml.jackson.core.k, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f63542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected o f63543b;

    public l() {
        this(com.fasterxml.jackson.core.k.f14831v.toString());
    }

    @Override // com.fasterxml.jackson.core.k
    public void a(com.fasterxml.jackson.core.e eVar) throws IOException {
        eVar.h2('{');
    }

    @Override // com.fasterxml.jackson.core.k
    public void b(com.fasterxml.jackson.core.e eVar) throws IOException {
        String str = this.f63542a;
        if (str != null) {
            eVar.j2(str);
        }
    }

    @Override // com.fasterxml.jackson.core.k
    public void c(com.fasterxml.jackson.core.e eVar) throws IOException {
        eVar.h2(this.f63543b.b());
    }

    @Override // com.fasterxml.jackson.core.k
    public void f(com.fasterxml.jackson.core.e eVar) throws IOException {
        eVar.h2(this.f63543b.c());
    }

    @Override // com.fasterxml.jackson.core.k
    public void g(com.fasterxml.jackson.core.e eVar, int i11) throws IOException {
        eVar.h2(']');
    }

    @Override // com.fasterxml.jackson.core.k
    public void h(com.fasterxml.jackson.core.e eVar) throws IOException {
        eVar.h2(this.f63543b.d());
    }

    @Override // com.fasterxml.jackson.core.k
    public void j(com.fasterxml.jackson.core.e eVar, int i11) throws IOException {
        eVar.h2('}');
    }

    @Override // com.fasterxml.jackson.core.k
    public void k(com.fasterxml.jackson.core.e eVar) throws IOException {
        eVar.h2('[');
    }

    public l(String str) {
        this.f63542a = str;
        this.f63543b = com.fasterxml.jackson.core.k.f14830u;
    }

    @Override // com.fasterxml.jackson.core.k
    public void d(com.fasterxml.jackson.core.e eVar) throws IOException {
    }

    @Override // com.fasterxml.jackson.core.k
    public void e(com.fasterxml.jackson.core.e eVar) throws IOException {
    }
}
